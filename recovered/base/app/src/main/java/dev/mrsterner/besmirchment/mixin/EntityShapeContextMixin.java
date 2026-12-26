package dev.mrsterner.besmirchment.mixin;

import dev.mrsterner.besmirchment.common.block.NoClipContext;
import dev.mrsterner.besmirchment.common.registry.BSMTransformations;
import net.minecraft.class_1297;
import net.minecraft.class_3727;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:dev/mrsterner/besmirchment/mixin/EntityShapeContextMixin.class */
@Mixin({class_3727.class})
public class EntityShapeContextMixin implements NoClipContext {

    @Unique
    private boolean noClipping;

    @Inject(at = {@At("RETURN")}, method = {"<init>(Lnet/minecraft/entity/Entity;)V"})
    private void setEntityField(class_1297 entity, CallbackInfo ci2) {
        this.noClipping = BSMTransformations.isLich(entity, true);
    }

    @Override // dev.mrsterner.besmirchment.common.block.NoClipContext
    public boolean bsm_isNoClipping() {
        return this.noClipping;
    }
}
