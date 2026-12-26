package com.llamalad7.mixinextras.sugar.impl;

import com.llamalad7.mixinextras.sugar.impl.ref.LocalRefUtils;
import com.llamalad7.mixinextras.utils.ASMUtils;
import java.util.HashMap;
import java.util.Map;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.VarInsnNode;
import org.spongepowered.asm.mixin.injection.struct.InjectionInfo;
import org.spongepowered.asm.mixin.injection.struct.InjectionNodes;
import org.spongepowered.asm.mixin.injection.struct.Target;
import org.spongepowered.asm.mixin.throwables.MixinException;
import org.spongepowered.asm.util.Annotations;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/terraform-wood-api-v1-7.0.1.jar:META-INF/jars/mixinextras-fabric-0.2.0-beta.5.jar:com/llamalad7/mixinextras/sugar/impl/ShareSugarApplicator.class */
class ShareSugarApplicator extends SugarApplicator {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private final String f18710id;
    private Type innerType;
    private int localRefIndex;
    private boolean needsSetup;

    ShareSugarApplicator(InjectionInfo info, SugarParameter parameter) {
        super(info, parameter);
        this.f18710id = this.mixin.getClassRef() + ':' + Annotations.getValue(this.sugar);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.spongepowered.asm.mixin.throwables.MixinException */
    @Override // com.llamalad7.mixinextras.sugar.impl.SugarApplicator
    void validate(Target target, InjectionNodes.InjectionNode node) throws MixinException {
        this.innerType = LocalRefUtils.getTargetType(this.paramType, Type.getType(Object.class));
        if (this.innerType == this.paramType) {
            throw new SugarApplicationException("@Share parameter must be some variation of LocalRef.");
        }
    }

    @Override // com.llamalad7.mixinextras.sugar.impl.SugarApplicator
    void prepare(Target target, InjectionNodes.InjectionNode node) {
        Map<String, Integer> refIndices = (Map) TargetDecorations.getOrPut(target, "ShareSugar_LocalRefIndices", HashMap::new);
        this.needsSetup = !refIndices.containsKey(this.f18710id);
        if (this.needsSetup) {
            this.localRefIndex = target.allocateLocal();
            refIndices.put(this.f18710id, Integer.valueOf(this.localRefIndex));
            target.addLocalVariable(this.localRefIndex, "sharedRef" + this.localRefIndex, this.paramType.getDescriptor());
            return;
        }
        this.localRefIndex = refIndices.get(this.f18710id).intValue();
    }

    @Override // com.llamalad7.mixinextras.sugar.impl.SugarApplicator
    void inject(Target target, InjectionNodes.InjectionNode node) {
        if (this.needsSetup) {
            InsnList init = new InsnList();
            LocalRefUtils.generateWrapping(this.mixin, init, this.innerType, () -> {
                init.add(new InsnNode(ASMUtils.getDummyOpcodeForType(this.innerType)));
            });
            init.add(new VarInsnNode(58, this.localRefIndex));
            target.insertBefore(target.insns.getFirst(), init);
        }
        target.insns.insertBefore(node.getCurrentTarget(), new VarInsnNode(25, this.localRefIndex));
    }
}
