package com.llamalad7.mixinextras.sugar.impl;

import com.llamalad7.mixinextras.injector.LateApplyingInjectorInfo;
import com.llamalad7.mixinextras.sugar.SugarBridge;
import com.llamalad7.mixinextras.sugar.impl.handlers.HandlerInfo;
import com.llamalad7.mixinextras.utils.CompatibilityHelper;
import com.llamalad7.mixinextras.utils.GenericParamParser;
import com.llamalad7.mixinextras.utils.MixinInternals;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import org.apache.commons.lang3.tuple.Pair;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.AnnotationNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;
import org.spongepowered.asm.mixin.injection.code.Injector;
import org.spongepowered.asm.mixin.injection.struct.InjectionInfo;
import org.spongepowered.asm.mixin.injection.struct.InjectionNodes;
import org.spongepowered.asm.mixin.injection.struct.Target;
import org.spongepowered.asm.mixin.injection.throwables.InjectionError;
import org.spongepowered.asm.mixin.injection.throwables.InvalidInjectionException;
import org.spongepowered.asm.mixin.throwables.MixinException;
import org.spongepowered.asm.mixin.transformer.MixinTargetContext;
import org.spongepowered.asm.util.Annotations;
import org.spongepowered.asm.util.asm.MethodNodeEx;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/terraform-wood-api-v1-7.0.1.jar:META-INF/jars/mixinextras-fabric-0.2.0-beta.5.jar:com/llamalad7/mixinextras/sugar/impl/SugarWrapperInjectionInfo.class */
@InjectionInfo.AnnotationType(SugarWrapper.class)
@InjectionInfo.HandlerPrefix("sugarWrapper")
public class SugarWrapperInjectionInfo extends InjectionInfo implements LateApplyingInjectorInfo {
    private final AnnotationNode originalAnnotation;
    private final ArrayList<Type> generics;
    private final MethodNode handler;
    private final InjectionInfo delegate;
    private final SugarInjector sugarInjector;
    private final boolean lateApply;

    public SugarWrapperInjectionInfo(MixinTargetContext mixin, MethodNode method, AnnotationNode annotation) {
        super(mixin, method, annotation);
        method.visibleAnnotations.remove(annotation);
        List list = method.visibleAnnotations;
        AnnotationNode annotationNode = (AnnotationNode) Annotations.getValue(annotation, "original");
        this.originalAnnotation = annotationNode;
        list.add(annotationNode);
        this.generics = new ArrayList<>(GenericParamParser.getParameterGenerics(method.desc, (String) Annotations.getValue(annotation, InAppPurchaseMetaData.KEY_SIGNATURE)));
        this.handler = prepareHandler(method);
        this.sugarInjector = new SugarInjector(this, mixin.getMixin(), this.handler, this.generics);
        this.sugarInjector.stripSugar();
        this.delegate = InjectionInfo.parse(mixin, this.handler);
        this.sugarInjector.setTargets(MixinInternals.getTargets(this.delegate));
        this.lateApply = this.delegate instanceof LateApplyingInjectorInfo;
        if (this.lateApply) {
            this.delegate.wrap(this);
        } else {
            checkDelegate();
        }
    }

    protected void readAnnotation() {
    }

    protected Injector parseInjector(AnnotationNode injectAnnotation) {
        return null;
    }

    public boolean isValid() {
        return this.delegate.isValid();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.spongepowered.asm.mixin.throwables.MixinException */
    public void prepare() throws MixinException {
        this.delegate.prepare();
        this.handler.visibleAnnotations.remove(InjectionInfo.getInjectorAnnotation(CompatibilityHelper.getMixin(this).getMixin(), this.handler));
        this.sugarInjector.prepareSugar();
    }

    public void preInject() {
        CompatibilityHelper.preInject(this.delegate);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.spongepowered.asm.mixin.throwables.MixinException */
    public void inject() throws MixinException {
        if (this.lateApply) {
            this.delegate.inject();
        } else {
            doInject();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.spongepowered.asm.mixin.throwables.MixinException */
    private void doInject() throws MixinException {
        Map<Target, List<InjectionNodes.InjectionNode>> targets = MixinInternals.getTargets(this.delegate);
        Injector injector = MixinInternals.getInjector(this.delegate);
        Map<Target, List<Pair<InjectionNodes.InjectionNode, MethodInsnNode>>> handlerCallMap = new HashMap<>();
        for (Map.Entry<Target, List<InjectionNodes.InjectionNode>> entry : targets.entrySet()) {
            Target target = entry.getKey();
            List<Pair<InjectionNodes.InjectionNode, MethodInsnNode>> handlerCalls = new ArrayList<>();
            handlerCallMap.put(target, handlerCalls);
            Set<MethodInsnNode> discoveredHandlerCalls = new HashSet<>(findHandlerCalls(target));
            for (InjectionNodes.InjectionNode node : entry.getValue()) {
                inject(injector, target, node);
                for (MethodInsnNode handlerCall : findHandlerCalls(target)) {
                    if (discoveredHandlerCalls.add(handlerCall)) {
                        handlerCalls.add(Pair.of(node, handlerCall));
                    }
                }
            }
            postInject(injector, target, entry.getValue());
        }
        targets.clear();
        this.sugarInjector.reSugarHandler();
        this.sugarInjector.transformHandlerCalls(handlerCallMap);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.spongepowered.asm.mixin.injection.throwables.InvalidInjectionException */
    public void postInject() throws InvalidInjectionException {
        if (!this.lateApply) {
            InjectionInfo injectionInfo = this.delegate;
            Objects.requireNonNull(injectionInfo);
            doPostInject(injectionInfo::postInject);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.spongepowered.asm.mixin.injection.throwables.InvalidInjectionException */
    private void doPostInject(Runnable postInject) throws InvalidInjectionException {
        try {
            postInject.run();
        } catch (InvalidInjectionException | InjectionError e10) {
            Iterator<SugarApplicationException> it = this.sugarInjector.getExceptions().iterator();
            while (it.hasNext()) {
                e10.addSuppressed((SugarApplicationException) it.next());
            }
            throw e10;
        }
    }

    public void addCallbackInvocation(MethodNode handler) {
        this.delegate.addCallbackInvocation(handler);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.spongepowered.asm.mixin.throwables.MixinException */
    @Override // com.llamalad7.mixinextras.injector.LateApplyingInjectorInfo
    public void lateInject() throws MixinException {
        doInject();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.spongepowered.asm.mixin.injection.throwables.InvalidInjectionException */
    @Override // com.llamalad7.mixinextras.injector.LateApplyingInjectorInfo
    public void latePostInject() throws InvalidInjectionException {
        LateApplyingInjectorInfo lateApplyingInjectorInfo = this.delegate;
        Objects.requireNonNull(lateApplyingInjectorInfo);
        doPostInject(lateApplyingInjectorInfo::latePostInject);
    }

    @Override // com.llamalad7.mixinextras.injector.LateApplyingInjectorInfo
    public void wrap(LateApplyingInjectorInfo outer) {
        throw new UnsupportedOperationException("Cannot wrap a sugar wrapper!");
    }

    private MethodNode prepareHandler(MethodNode original) {
        IMixinInfo mixin = CompatibilityHelper.getMixin(this).getMixin();
        HandlerInfo handlerInfo = SugarInjector.getHandlerInfo(mixin, original, this.generics);
        if (handlerInfo == null) {
            return original;
        }
        MethodNodeEx newMethod = new MethodNodeEx(original.access, MethodNodeEx.getName(original), original.desc, original.signature, (String[]) original.exceptions.toArray(new String[0]), mixin);
        original.accept(newMethod);
        original.visibleAnnotations.remove(this.originalAnnotation);
        newMethod.name = original.name;
        newMethod.visitAnnotation(Type.getDescriptor(SugarBridge.class), false);
        handlerInfo.transformHandler(this.classNode, newMethod);
        handlerInfo.transformGenerics(this.generics);
        this.classNode.methods.add(newMethod);
        return newMethod;
    }

    private void checkDelegate() {
        try {
            if (this.delegate.getClass().getMethod("inject", new Class[0]).getDeclaringClass() != InjectionInfo.class) {
                throw new UnsupportedOperationException(this.delegate.getClass() + "overrides 'inject' and so is not automatically compatible with Sugar.Please report to LlamaLad7 in case manual compatibility can be added.");
            }
        } catch (NoSuchMethodException e10) {
            throw new RuntimeException(e10);
        }
    }

    private List<MethodInsnNode> findHandlerCalls(Target target) {
        List<MethodInsnNode> result = new ArrayList<>();
        Iterator it = target.iterator();
        while (it.hasNext()) {
            MethodInsnNode methodInsnNode = (AbstractInsnNode) it.next();
            if (methodInsnNode instanceof MethodInsnNode) {
                MethodInsnNode call = methodInsnNode;
                if (call.owner.equals(this.classNode.name) && call.name.equals(this.handler.name) && call.desc.equals(this.handler.desc)) {
                    result.add(call);
                }
            }
        }
        return result;
    }

    private static void inject(Injector injector, Target target, InjectionNodes.InjectionNode node) {
        injector.inject(target, new SingleIterationList(Collections.singletonList(node), 0));
    }

    private static void postInject(Injector injector, Target target, List<InjectionNodes.InjectionNode> nodes) {
        injector.inject(target, new SingleIterationList(nodes, 1));
    }
}
