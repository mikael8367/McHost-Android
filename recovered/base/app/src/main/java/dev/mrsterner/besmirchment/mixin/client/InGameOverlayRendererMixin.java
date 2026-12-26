package dev.mrsterner.besmirchment.mixin.client;

import dev.mrsterner.besmirchment.common.registry.BSMTransformations;
import net.minecraft.class_1657;
import net.minecraft.class_2680;
import net.minecraft.class_4603;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:dev/mrsterner/besmirchment/mixin/client/InGameOverlayRendererMixin.class */
@Mixin({class_4603.class})
public class InGameOverlayRendererMixin {
    @Inject(method = {"getInWallBlockState"}, at = {@At("HEAD")}, cancellable = true)
    private static void getInWallBlockState(class_1657 playerEntity, CallbackInfoReturnable<class_2680> cir) {
        if (BSMTransformations.isLich(playerEntity, true)) {
            cir.setReturnValue((Object) null);
        }
    }
}
