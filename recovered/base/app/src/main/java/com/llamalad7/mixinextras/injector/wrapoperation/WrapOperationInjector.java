package com.llamalad7.mixinextras.injector.wrapoperation;

import com.llamalad7.mixinextras.utils.CompatibilityHelper;
import com.llamalad7.mixinextras.utils.InjectorUtils;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.util.Collections;
import java.util.UUID;
import java.util.function.Predicate;
import org.apache.commons.lang3.ArrayUtils;
import org.objectweb.asm.Handle;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.FrameNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.IntInsnNode;
import org.objectweb.asm.tree.InvokeDynamicInsnNode;
import org.objectweb.asm.tree.LabelNode;
import org.objectweb.asm.tree.LdcInsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.TypeInsnNode;
import org.objectweb.asm.tree.VarInsnNode;
import org.spongepowered.asm.mixin.injection.code.Injector;
import org.spongepowered.asm.mixin.injection.struct.InjectionInfo;
import org.spongepowered.asm.mixin.injection.struct.InjectionNodes;
import org.spongepowered.asm.mixin.injection.struct.Target;
import org.spongepowered.asm.util.Bytecode;
import org.spongepowered.asm.util.asm.ASM;

/* JADX WARN: Classes with same name are omitted, all sources:
  base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/MixinExtras-0.1.1.jar:com/llamalad7/mixinextras/injector/wrapoperation/WrapOperationInjector.class
  base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/terraform-wood-api-v1-7.0.1.jar:META-INF/jars/mixinextras-fabric-0.2.0-beta.5.jar:com/llamalad7/mixinextras/injector/wrapoperation/WrapOperationInjector.class
 */
/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/MixinExtras-0.1.1.jar:com/llamalad7/mixinextras/injector/wrapoperation/WrapOperationInjector.class */
class WrapOperationInjector extends Injector {
    private static final Handle LMF_HANDLE = new Handle(6, "java/lang/invoke/LambdaMetafactory", "metafactory", Bytecode.generateDescriptor(CallSite.class, new Object[]{MethodHandles.Lookup.class, String.class, MethodType.class, MethodType.class, MethodHandle.class, MethodType.class}), false);
    private static final String NPE = Type.getInternalName(NullPointerException.class);

    public WrapOperationInjector(InjectionInfo info) {
        super(info, "@WrapOperation");
    }

    protected void inject(Target target, InjectionNodes.InjectionNode node) {
        checkTargetModifiers(target, false);
        checkNode(target, node);
        wrapOperation(target, node);
    }

    private void checkNode(Target target, InjectionNodes.InjectionNode node) {
        AbstractInsnNode originalTarget = node.getOriginalTarget();
        AbstractInsnNode currentTarget = node.getCurrentTarget();
        if (!(currentTarget instanceof MethodInsnNode) && !(currentTarget instanceof FieldInsnNode) && originalTarget.getOpcode() != 193) {
            throw CompatibilityHelper.makeInvalidInjectionException(this.info, String.format("%s annotation is targeting an invalid insn in %s in %s", this.annotationType, target, this));
        }
    }

    private void wrapOperation(Target target, InjectionNodes.InjectionNode node) {
        AbstractInsnNode currentTarget = node.getCurrentTarget();
        Type[] argTypes = getEffectiveArgTypes(currentTarget);
        Type returnType = getReturnType(node);
        InsnList insns = new InsnList();
        AbstractInsnNode champion = invokeHandler(target, node, argTypes, returnType, insns);
        target.wrapNode(currentTarget, champion, insns, new InsnList());
        target.insns.remove(currentTarget);
    }

    private AbstractInsnNode invokeHandler(Target target, InjectionNodes.InjectionNode node, Type[] argTypes, Type returnType, InsnList insns) {
        Injector.InjectorData handler = new Injector.InjectorData(target, "operation wrapper");
        boolean hasExtraThis = node.isReplaced() && node.getCurrentTarget().getOpcode() != 184;
        if (hasExtraThis) {
            argTypes = (Type[]) ArrayUtils.remove(argTypes, 0);
        }
        Type[] originalArgs = getEffectiveArgTypes(node.getOriginalTarget());
        validateParams(handler, returnType, (Type[]) ArrayUtils.add(originalArgs, Type.getType(Operation.class)));
        int[] argMap = storeArgs(target, argTypes, insns, 0);
        if (hasExtraThis) {
            insns.add(new InsnNode(87));
        }
        if (!this.isStatic) {
            insns.add(new VarInsnNode(25, 0));
        }
        pushArgs(this.methodArgs, insns, argMap, 0, originalArgs.length);
        if (hasExtraThis) {
            insns.add(new VarInsnNode(25, 0));
        }
        pushArgs(argTypes, insns, argMap, originalArgs.length, argMap.length);
        makeSupplier(target, originalArgs, returnType, node, insns, hasExtraThis, (Type[]) ArrayUtils.subarray(argTypes, originalArgs.length, argTypes.length));
        if (handler.captureTargetArgs > 0) {
            pushArgs(target.arguments, insns, target.getArgIndices(), 0, handler.captureTargetArgs);
        }
        AbstractInsnNode champion = super.invokeHandler(insns);
        if (InjectorUtils.isDynamicInstanceofRedirect(node)) {
            insns.add(new InsnNode(95));
            insns.add(new InsnNode(87));
        }
        return champion;
    }

    private void makeSupplier(Target target, Type[] argTypes, Type returnType, InjectionNodes.InjectionNode node, InsnList insns, boolean hasExtraThis, Type[] trailingParams) {
        Type objectType;
        Type[] descriptorArgs = trailingParams;
        if (hasExtraThis) {
            descriptorArgs = (Type[]) ArrayUtils.add(descriptorArgs, 0, Type.getObjectType(this.classNode.name));
        }
        String strGenerateDescriptor = Bytecode.generateDescriptor(Operation.class, descriptorArgs);
        Handle handle = LMF_HANDLE;
        Object[] objArr = new Object[3];
        objArr[0] = Type.getMethodType(Type.getType(Object.class), new Type[]{Type.getType(Object[].class)});
        objArr[1] = generateSyntheticBridge(target, node, argTypes, hasExtraThis, trailingParams);
        if (returnType.getDescriptor().length() == 1) {
            objectType = Type.getObjectType(returnType == Type.VOID_TYPE ? "java/lang/Void" : Bytecode.getBoxingType(returnType));
        } else {
            objectType = returnType;
        }
        objArr[2] = Type.getMethodType(objectType, new Type[]{Type.getType(Object[].class)});
        insns.add(new InvokeDynamicInsnNode("call", strGenerateDescriptor, handle, objArr));
    }

    private Handle generateSyntheticBridge(final Target target, final InjectionNodes.InjectionNode node, final Type[] argTypes, final boolean virtual, final Type[] boundParams) {
        Type objectType;
        final Type returnType = getReturnType(node);
        int i4 = ASM.API_VERSION;
        int i10 = 4098 | (virtual ? 0 : 8);
        String str = "mixinextras$bridge$" + UUID.randomUUID() + '$' + getName(node.getCurrentTarget());
        if (returnType.getDescriptor().length() == 1) {
            objectType = Type.getObjectType(returnType == Type.VOID_TYPE ? "java/lang/Void" : Bytecode.getBoxingType(returnType));
        } else {
            objectType = returnType;
        }
        MethodNode method = new MethodNode(i4, i10, str, Bytecode.generateDescriptor(objectType, (Type[]) ArrayUtils.add(boundParams, Type.getType(Object[].class))), (String) null, (String[]) null);
        method.instructions = new InsnList() { // from class: com.llamalad7.mixinextras.injector.wrapoperation.WrapOperationInjector.1
            {
                if (virtual) {
                    add(new VarInsnNode(25, 0));
                }
                int paramArrayIndex = virtual ? 1 : 0;
                for (Type type : boundParams) {
                    paramArrayIndex += type.getSize();
                }
                add(new VarInsnNode(25, paramArrayIndex));
                for (int i11 = 0; i11 < argTypes.length; i11++) {
                    Type argType = argTypes[i11];
                    add(new InsnNode(89));
                    add(new IntInsnNode(16, i11));
                    add(new InsnNode(50));
                    if (argType.getDescriptor().length() == 1) {
                        add(new TypeInsnNode(192, Bytecode.getBoxingType(argType)));
                        add(new MethodInsnNode(182, Bytecode.getBoxingType(argType), Bytecode.getUnboxingMethod(argType), Type.getMethodDescriptor(argType, new Type[0]), false));
                    } else {
                        add(new TypeInsnNode(192, argType.getInternalName()));
                    }
                    if (argType.getSize() == 2) {
                        add(new InsnNode(93));
                        add(new InsnNode(88));
                    } else {
                        add(new InsnNode(95));
                    }
                }
                add(new InsnNode(87));
                int boundParamIndex = virtual ? 1 : 0;
                for (Type boundParamType : boundParams) {
                    add(new VarInsnNode(boundParamType.getOpcode(21), boundParamIndex));
                    boundParamIndex += boundParamType.getSize();
                }
                add(WrapOperationInjector.this.copyNode(node, paramArrayIndex, target));
                if (returnType == Type.VOID_TYPE) {
                    add(new InsnNode(1));
                    add(new TypeInsnNode(192, "java/lang/Void"));
                } else if (returnType.getDescriptor().length() == 1) {
                    add(new MethodInsnNode(184, Bytecode.getBoxingType(returnType), "valueOf", Bytecode.generateDescriptor(Type.getObjectType(Bytecode.getBoxingType(returnType)), new Type[]{returnType}), false));
                }
                add(new InsnNode(176));
            }
        };
        this.classNode.methods.add(method);
        return new Handle(virtual ? 7 : 6, this.classNode.name, method.name, method.desc, (this.classNode.access & 512) != 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public InsnList copyNode(InjectionNodes.InjectionNode node, int paramArrayIndex, Target target) {
        InsnList insns = new InsnList();
        insns.add(node.getCurrentTarget().clone(Collections.emptyMap()));
        if (InjectorUtils.isDynamicInstanceofRedirect(node)) {
            insns.add(new VarInsnNode(25, paramArrayIndex));
            insns.add(new InsnNode(3));
            insns.add(new InsnNode(50));
            insns.add(new InsnNode(95));
            checkAndMoveNodes(target.insns, insns, node.getCurrentTarget().getNext(), it -> {
                return it.getOpcode() == 89;
            }, it2 -> {
                return it2.getOpcode() == 199;
            }, it3 -> {
                return it3.getOpcode() == 187 && ((TypeInsnNode) it3).desc.equals(NPE);
            }, it4 -> {
                return it4.getOpcode() == 89;
            }, it5 -> {
                return (it5 instanceof LdcInsnNode) && (((LdcInsnNode) it5).cst instanceof String);
            }, it6 -> {
                return it6.getOpcode() == 183 && ((MethodInsnNode) it6).owner.equals(NPE);
            }, it7 -> {
                return it7.getOpcode() == 191;
            }, it8 -> {
                return it8 instanceof LabelNode;
            }, it9 -> {
                return it9.getOpcode() == 95;
            }, it10 -> {
                return it10.getOpcode() == 89;
            }, it11 -> {
                return it11.getOpcode() == 198;
            }, it12 -> {
                return it12.getOpcode() == 182 && ((MethodInsnNode) it12).name.equals("getClass");
            }, it13 -> {
                return it13.getOpcode() == 182 && ((MethodInsnNode) it13).name.equals("isAssignableFrom");
            }, it14 -> {
                return it14.getOpcode() == 167;
            }, it15 -> {
                return it15 instanceof LabelNode;
            }, it16 -> {
                return it16.getOpcode() == 87;
            }, it17 -> {
                return it17.getOpcode() == 87;
            }, it18 -> {
                return it18.getOpcode() == 3;
            }, it19 -> {
                return it19 instanceof LabelNode;
            });
        }
        return insns;
    }

    @SafeVarargs
    private final void checkAndMoveNodes(InsnList from, InsnList to, AbstractInsnNode current, Predicate<AbstractInsnNode>... predicates) {
        for (Predicate<AbstractInsnNode> predicate : predicates) {
            if (!predicate.test(current)) {
                throw new AssertionError("Failed assertion when wrapping instructions. Please inform LlamaLad7!");
            }
            AbstractInsnNode old = current;
            do {
                current = current.getNext();
            } while (current instanceof FrameNode);
            from.remove(old);
            to.add(old);
        }
    }

    private Type getReturnType(InjectionNodes.InjectionNode node) {
        AbstractInsnNode originalTarget = node.getOriginalTarget();
        MethodInsnNode currentTarget = node.getCurrentTarget();
        if (originalTarget.getOpcode() == 193) {
            return Type.BOOLEAN_TYPE;
        }
        if (currentTarget instanceof MethodInsnNode) {
            MethodInsnNode methodInsnNode = currentTarget;
            return Type.getReturnType(methodInsnNode.desc);
        }
        if (currentTarget instanceof FieldInsnNode) {
            FieldInsnNode fieldInsnNode = (FieldInsnNode) currentTarget;
            if (fieldInsnNode.getOpcode() == 180 || fieldInsnNode.getOpcode() == 178) {
                return Type.getType(fieldInsnNode.desc);
            }
            return Type.VOID_TYPE;
        }
        throw new UnsupportedOperationException();
    }

    private Type[] getEffectiveArgTypes(AbstractInsnNode node) {
        if (node instanceof MethodInsnNode) {
            MethodInsnNode methodInsnNode = (MethodInsnNode) node;
            return node.getOpcode() == 184 ? Type.getArgumentTypes(methodInsnNode.desc) : (Type[]) ArrayUtils.addAll(new Type[]{Type.getObjectType(methodInsnNode.owner)}, Type.getArgumentTypes(methodInsnNode.desc));
        }
        if (node instanceof FieldInsnNode) {
            FieldInsnNode fieldInsnNode = (FieldInsnNode) node;
            switch (fieldInsnNode.getOpcode()) {
                case 178:
                    return new Type[0];
                case 179:
                    return new Type[]{Type.getType(fieldInsnNode.desc)};
                case 180:
                    return new Type[]{Type.getObjectType(fieldInsnNode.owner)};
                case 181:
                    return new Type[]{Type.getObjectType(fieldInsnNode.owner), Type.getType(fieldInsnNode.desc)};
            }
        }
        if (node.getOpcode() == 193) {
            return new Type[]{Type.getType(Object.class)};
        }
        throw new UnsupportedOperationException();
    }

    private String getName(AbstractInsnNode node) {
        if (node instanceof MethodInsnNode) {
            return ((MethodInsnNode) node).name;
        }
        if (node instanceof FieldInsnNode) {
            return ((FieldInsnNode) node).name;
        }
        if (node.getOpcode() == 193) {
            String desc = ((TypeInsnNode) node).desc;
            return "instanceof" + desc.substring(desc.lastIndexOf(47) + 1);
        }
        throw new UnsupportedOperationException();
    }
}
