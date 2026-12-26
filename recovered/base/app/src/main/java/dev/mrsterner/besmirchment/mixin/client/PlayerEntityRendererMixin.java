package dev.mrsterner.besmirchment.mixin.client;

import dev.mrsterner.besmirchment.client.renderer.LichRollAccessor;
import dev.mrsterner.besmirchment.common.registry.BSMTransformations;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1007;
import net.minecraft.class_4587;
import net.minecraft.class_742;
import net.minecraft.class_7833;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:dev/mrsterner/besmirchment/mixin/client/PlayerEntityRendererMixin.class */
@Mixin(value = {class_1007.class}, priority = 999)
@Environment(EnvType.CLIENT)
public class PlayerEntityRendererMixin {
    @ModifyArgs(method = {"setupTransforms"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/util/math/MathHelper;lerp(FFF)F"))
    private void setupGhostSwimg(Args args, class_742 abstractClientPlayerEntity, class_4587 matrixStack, float f10, float g3, float h7) {
        if (BSMTransformations.isLich(abstractClientPlayerEntity, true)) {
            args.set(2, Float.valueOf((-90.0f) - abstractClientPlayerEntity.method_36455()));
        }
    }

    @Inject(method = {"setupTransforms"}, at = {@At(value = "INVOKE", target = "Lnet/minecraft/client/util/math/MatrixStack;multiply(Lorg/joml/Quaternionf;)V", ordinal = 2, shift = At.Shift.AFTER)})
    private void ghostRollLetsGoooo(class_742 abstractClientPlayerEntity, class_4587 matrixStack, float f10, float g3, float h7, CallbackInfo ci2) {
        if (BSMTransformations.isLich(abstractClientPlayerEntity, true) && ((LichRollAccessor) abstractClientPlayerEntity).getLastRollTicks() < 20) {
            matrixStack.method_22907(class_7833.field_40716.rotation((float) (((double) ((((LichRollAccessor) abstractClientPlayerEntity).getLastRollTicks() + h7) / 20.0f)) * 3.141592653589793d * 2.0d)));
        }
    }
}
