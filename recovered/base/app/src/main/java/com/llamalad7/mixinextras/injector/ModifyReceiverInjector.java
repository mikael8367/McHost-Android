package com.llamalad7.mixinextras.injector;

import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.llamalad7.mixinextras.utils.CompatibilityHelper;
import com.llamalad7.mixinextras.utils.InjectorUtils;
import org.apache.commons.lang3.ArrayUtils;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.VarInsnNode;
import org.spongepowered.asm.mixin.injection.code.Injector;
import org.spongepowered.asm.mixin.injection.struct.InjectionInfo;
import org.spongepowered.asm.mixin.injection.struct.InjectionNodes;
import org.spongepowered.asm.mixin.injection.struct.Target;

/* JADX WARN: Classes with same name are omitted, all sources:
  base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/MixinExtras-0.1.1.jar:com/llamalad7/mixinextras/injector/ModifyReceiverInjector.class
  base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/terraform-wood-api-v1-7.0.1.jar:META-INF/jars/mixinextras-fabric-0.2.0-beta.5.jar:com/llamalad7/mixinextras/injector/ModifyReceiverInjector.class
 */
/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/MixinExtras-0.1.1.jar:com/llamalad7/mixinextras/injector/ModifyReceiverInjector.class */
public class ModifyReceiverInjector extends Injector {
    public ModifyReceiverInjector(InjectionInfo info) {
        super(info, "@ModifyReceiver");
    }

    protected void inject(Target target, InjectionNodes.InjectionNode node) {
        checkTargetIsValid(target, node);
        checkTargetModifiers(target, false);
        modifyReceiverOfTarget(target, node);
    }

    private void checkTargetIsValid(Target target, InjectionNodes.InjectionNode node) {
        AbstractInsnNode insn = node.getOriginalTarget();
        switch (insn.getOpcode()) {
            case 180:
            case 181:
            case 182:
            case 183:
            case ModuleDescriptor.MODULE_VERSION /* 185 */:
                return;
            case 184:
            default:
                throw CompatibilityHelper.makeInvalidInjectionException(this.info, String.format("%s annotation is targeting an invalid insn in %s in %s", this.annotationType, target, this));
        }
    }

    private void modifyReceiverOfTarget(Target target, InjectionNodes.InjectionNode node) {
        AbstractInsnNode currentTarget = node.getCurrentTarget();
        Type[] originalArgTypes = getEffectiveArgTypes(node.getOriginalTarget());
        Type[] currentArgTypes = getEffectiveArgTypes(currentTarget);
        InsnList insns = new InsnList();
        boolean isVirtualRedirect = InjectorUtils.isVirtualRedirect(node);
        injectReceiverModifier(target, originalArgTypes, currentArgTypes, isVirtualRedirect, insns);
        target.insertBefore(node, insns);
    }

    private void injectReceiverModifier(Target target, Type[] originalArgTypes, Type[] currentArgTypes, boolean isVirtualRedirect, InsnList insns) {
        Injector.InjectorData handler = new Injector.InjectorData(target, "receiver modifier");
        validateParams(handler, originalArgTypes[0], originalArgTypes);
        int[] argMap = storeArgs(target, currentArgTypes, insns, 0);
        int[] handlerArgMap = ArrayUtils.addAll(argMap, target.getArgIndices());
        if (isVirtualRedirect) {
            handlerArgMap = ArrayUtils.remove(handlerArgMap, 0);
            insns.add(new VarInsnNode(25, 0));
        }
        invokeHandlerWithArgs(this.methodArgs, insns, handlerArgMap);
        pushArgs(currentArgTypes, insns, argMap, isVirtualRedirect ? 2 : 1, argMap.length);
    }

    private Type[] getEffectiveArgTypes(AbstractInsnNode node) {
        switch (node.getOpcode()) {
            case 180:
                return new Type[]{Type.getObjectType(((FieldInsnNode) node).owner)};
            case 181:
                FieldInsnNode fieldInsnNode = (FieldInsnNode) node;
                return new Type[]{Type.getObjectType(fieldInsnNode.owner), Type.getType(fieldInsnNode.desc)};
            case 182:
            case 183:
            case ModuleDescriptor.MODULE_VERSION /* 185 */:
                MethodInsnNode methodInsnNode = (MethodInsnNode) node;
                return (Type[]) ArrayUtils.addAll(new Type[]{Type.getObjectType(methodInsnNode.owner)}, Type.getArgumentTypes(methodInsnNode.desc));
            case 184:
            default:
                throw new UnsupportedOperationException();
        }
    }
}
