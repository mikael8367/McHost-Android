package com.llamalad7.mixinextras.sugar.impl;

import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.impl.handlers.HandlerInfo;
import com.llamalad7.mixinextras.sugar.impl.handlers.HandlerTransformer;
import com.llamalad7.mixinextras.utils.ASMUtils;
import com.llamalad7.mixinextras.utils.Decorations;
import com.llamalad7.mixinextras.utils.MixinInternals;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.stream.Collectors;
import org.apache.commons.lang3.tuple.Pair;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AnnotationNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;
import org.spongepowered.asm.mixin.injection.struct.InjectionInfo;
import org.spongepowered.asm.mixin.injection.struct.InjectionNodes;
import org.spongepowered.asm.mixin.injection.struct.Target;
import org.spongepowered.asm.mixin.throwables.MixinException;
import org.spongepowered.asm.util.Bytecode;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/terraform-wood-api-v1-7.0.1.jar:META-INF/jars/mixinextras-fabric-0.2.0-beta.5.jar:com/llamalad7/mixinextras/sugar/impl/SugarInjector.class */
class SugarInjector {
    private static final String SUGAR_PACKAGE = Type.getDescriptor(Local.class).substring(0, Type.getDescriptor(Local.class).lastIndexOf(47) + 1);
    private static final Set<ClassNode> PREPARED_MIXINS = Collections.newSetFromMap(new WeakHashMap());
    private final InjectionInfo injectionInfo;
    private final IMixinInfo mixin;
    private final MethodNode handler;
    private final List<Type> parameterGenerics;
    private Map<Target, List<InjectionNodes.InjectionNode>> targets;
    private final List<SugarParameter> strippedSugars = new ArrayList();
    private final List<SugarApplicator> applicators = new ArrayList();
    private final List<SugarApplicationException> exceptions = new ArrayList();

    SugarInjector(InjectionInfo injectionInfo, IMixinInfo mixin, MethodNode handler, List<Type> parameterGenerics) {
        this.injectionInfo = injectionInfo;
        this.mixin = mixin;
        this.handler = handler;
        this.parameterGenerics = parameterGenerics;
    }

    void setTargets(Map<Target, List<InjectionNodes.InjectionNode>> targets) {
        this.targets = targets;
    }

    static void prepareMixin(IMixinInfo mixinInfo, ClassNode mixinNode) {
        if (PREPARED_MIXINS.contains(mixinNode)) {
            return;
        }
        for (MethodNode method : mixinNode.methods) {
            if (hasSugar(method)) {
                wrapInjectorAnnotation(mixinInfo, method);
            }
        }
        PREPARED_MIXINS.add(mixinNode);
    }

    static HandlerInfo getHandlerInfo(IMixinInfo mixin, MethodNode handler, List<Type> generics) {
        List<HandlerTransformer> transformers = new ArrayList<>();
        for (SugarParameter sugar : findSugars(handler, generics)) {
            HandlerTransformer transformer = HandlerTransformer.create(mixin, sugar);
            if (transformer != null && transformer.isRequired(handler)) {
                transformers.add(transformer);
            }
        }
        if (transformers.isEmpty()) {
            return null;
        }
        HandlerInfo handlerInfo = new HandlerInfo();
        Iterator<HandlerTransformer> it = transformers.iterator();
        while (it.hasNext()) {
            it.next().transform(handlerInfo);
        }
        return handlerInfo;
    }

    private static boolean hasSugar(MethodNode method) {
        List<AnnotationNode>[] annotations = method.invisibleParameterAnnotations;
        if (annotations == null) {
            return false;
        }
        for (List<AnnotationNode> paramAnnotations : annotations) {
            if (isSugar(paramAnnotations)) {
                return true;
            }
        }
        return false;
    }

    private static boolean isSugar(List<AnnotationNode> paramAnnotations) {
        if (paramAnnotations == null) {
            return false;
        }
        for (AnnotationNode annotation : paramAnnotations) {
            if (annotation.desc.startsWith(SUGAR_PACKAGE)) {
                return true;
            }
        }
        return false;
    }

    private static void wrapInjectorAnnotation(IMixinInfo mixin, MethodNode method) {
        AnnotationNode injectorAnnotation = InjectionInfo.getInjectorAnnotation(mixin, method);
        if (injectorAnnotation == null) {
            return;
        }
        AnnotationNode wrapped = new AnnotationNode(Type.getDescriptor(SugarWrapper.class));
        wrapped.visit("original", injectorAnnotation);
        wrapped.visit(InAppPurchaseMetaData.KEY_SIGNATURE, method.signature == null ? "" : method.signature);
        method.visibleAnnotations.remove(injectorAnnotation);
        method.visibleAnnotations.add(wrapped);
    }

    void stripSugar() {
        this.strippedSugars.addAll(findSugars(this.handler, this.parameterGenerics));
        List<Type> params = new ArrayList<>();
        boolean foundSugar = false;
        int i4 = 0;
        for (Type type : Type.getArgumentTypes(this.handler.desc)) {
            List<AnnotationNode> annotations = getParamAnnotations(this.handler, i4);
            if (!isSugar(annotations)) {
                if (foundSugar) {
                    throw new IllegalStateException(String.format("Found non-trailing sugared parameters on %s", this.handler.name + this.handler.desc));
                }
                params.add(type);
            } else {
                foundSugar = true;
            }
            i4++;
        }
        this.handler.desc = Type.getMethodDescriptor(Type.getReturnType(this.handler.desc), (Type[]) params.toArray(new Type[0]));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.spongepowered.asm.mixin.throwables.MixinException */
    void prepareSugar() throws MixinException {
        makeApplicators();
        validateApplicators();
        prepareApplicators();
    }

    private void makeApplicators() {
        for (SugarParameter sugar : this.strippedSugars) {
            SugarApplicator applicator = SugarApplicator.create(this.injectionInfo, sugar);
            this.applicators.add(applicator);
        }
    }

    private void validateApplicators() {
        for (SugarApplicator applicator : this.applicators) {
            for (Map.Entry<Target, List<InjectionNodes.InjectionNode>> entry : this.targets.entrySet()) {
                Target target = entry.getKey();
                ListIterator<InjectionNodes.InjectionNode> it = entry.getValue().listIterator();
                while (it.hasNext()) {
                    InjectionNodes.InjectionNode node = it.next();
                    try {
                        applicator.validate(target, node);
                    } catch (SugarApplicationException e10) {
                        this.exceptions.add(new SugarApplicationException(String.format("Failed to validate sugar %s %s on method %s from mixin %s in target method %s at instruction %s", ASMUtils.annotationToString(applicator.sugar), ASMUtils.typeToString(applicator.paramType), this.handler, this.mixin, target, node), e10));
                        it.remove();
                    }
                }
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.spongepowered.asm.mixin.throwables.MixinException */
    private void prepareApplicators() throws MixinException {
        for (Map.Entry<Target, List<InjectionNodes.InjectionNode>> entry : this.targets.entrySet()) {
            Target target = entry.getKey();
            for (InjectionNodes.InjectionNode node : entry.getValue()) {
                try {
                    for (SugarApplicator applicator : this.applicators) {
                        applicator.prepare(target, node);
                    }
                } catch (Exception e10) {
                    throw new SugarApplicationException(String.format("Failed to prepare sugar for method %s from mixin %s in target method %s at instruction %s", this.handler, this.mixin, target, node), e10);
                }
            }
        }
    }

    List<SugarApplicationException> getExceptions() {
        return this.exceptions;
    }

    void reSugarHandler() {
        List<Type> paramTypes = new ArrayList<>(Arrays.asList(Type.getArgumentTypes(this.handler.desc)));
        for (SugarParameter parameter : this.strippedSugars) {
            paramTypes.add(parameter.type);
        }
        this.handler.desc = Type.getMethodDescriptor(Type.getReturnType(this.handler.desc), (Type[]) paramTypes.toArray(new Type[0]));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.spongepowered.asm.mixin.throwables.MixinException */
    void transformHandlerCalls(Map<Target, List<Pair<InjectionNodes.InjectionNode, MethodInsnNode>>> calls) throws MixinException {
        for (Map.Entry<Target, List<Pair<InjectionNodes.InjectionNode, MethodInsnNode>>> entry : calls.entrySet()) {
            Target target = entry.getKey();
            for (Pair<InjectionNodes.InjectionNode, MethodInsnNode> pair : entry.getValue()) {
                InjectionNodes.InjectionNode sourceNode = (InjectionNodes.InjectionNode) pair.getLeft();
                MethodInsnNode handlerCall = (MethodInsnNode) pair.getRight();
                InjectionNodes.InjectionNode node = target.addInjectionNode(handlerCall);
                Map<String, Object> decorations = MixinInternals.getDecorations(sourceNode);
                if (decorations != null) {
                    for (Map.Entry<String, Object> decoration : decorations.entrySet()) {
                        node.decorate(decoration.getKey(), decoration.getValue());
                    }
                }
                try {
                    node.decorate(Decorations.INSN_END, node.getCurrentTarget().getNext());
                    for (SugarApplicator applicator : this.applicators) {
                        applicator.inject(target, node);
                    }
                    handlerCall.desc = this.handler.desc;
                } catch (Exception e10) {
                    throw new SugarApplicationException(String.format("Failed to apply sugar to method %s from mixin %s in target method %s at instruction %s", this.handler, this.mixin, target, node), e10);
                }
            }
        }
    }

    private static List<SugarParameter> findSugars(MethodNode handler, List<Type> generics) {
        if (handler.invisibleParameterAnnotations == null) {
            return Collections.emptyList();
        }
        List<SugarParameter> result = new ArrayList<>();
        Type[] paramTypes = Type.getArgumentTypes(handler.desc);
        int i4 = 0;
        int index = Bytecode.isStatic(handler) ? 0 : 1;
        for (Type paramType : paramTypes) {
            List<AnnotationNode> annotationNodes = getParamAnnotations(handler, i4);
            AnnotationNode sugar = findSugar(annotationNodes);
            if (sugar != null) {
                result.add(new SugarParameter(sugar, paramType, generics.get(i4), index, i4));
            }
            i4++;
            index += paramType.getSize();
        }
        return result;
    }

    private static AnnotationNode findSugar(List<AnnotationNode> annotations) {
        if (annotations == null) {
            return null;
        }
        AnnotationNode result = null;
        for (AnnotationNode annotation : annotations) {
            if (annotation.desc.startsWith(SUGAR_PACKAGE)) {
                if (result != null) {
                    throw new IllegalStateException("Found multiple sugars on the same parameter! Got " + ((String) annotations.stream().map(ASMUtils::annotationToString).collect(Collectors.joining(" "))));
                }
                result = annotation;
            }
        }
        return result;
    }

    private static List<AnnotationNode> getParamAnnotations(MethodNode handler, int paramIndex) {
        List<AnnotationNode>[] invisible = handler.invisibleParameterAnnotations;
        if (invisible != null && invisible.length >= paramIndex) {
            return invisible[paramIndex];
        }
        return null;
    }
}
