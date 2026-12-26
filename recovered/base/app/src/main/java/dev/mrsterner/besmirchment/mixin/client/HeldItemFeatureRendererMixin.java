package dev.mrsterner.besmirchment.mixin.client;

import dev.mrsterner.besmirchment.common.entity.WerepyreEntity;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1306;
import net.minecraft.class_1309;
import net.minecraft.class_1799;
import net.minecraft.class_3881;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_583;
import net.minecraft.class_7833;
import net.minecraft.class_811;
import net.minecraft.class_989;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:dev/mrsterner/besmirchment/mixin/client/HeldItemFeatureRendererMixin.class */
@Mixin({class_989.class})
@Environment(EnvType.CLIENT)
public abstract class HeldItemFeatureRendererMixin<T extends class_1309, M extends class_583<T> & class_3881> {
    @Inject(method = {"renderItem"}, at = {@At(value = "INVOKE", shift = At.Shift.AFTER, target = "Lnet/minecraft/client/util/math/MatrixStack;translate(FFF)V")})
    private void renderItem(class_1309 entity, class_1799 stack, class_811 transformationMode, class_1306 arm, class_4587 matrices, class_4597 vertexConsumers, int light, CallbackInfo callbackInfo) {
        if (entity instanceof WerepyreEntity) {
            matrices.method_46416((arm == class_1306.field_6182 ? 0.75f : -0.75f) / 3.5f, 0.33333334f, -0.875f);
            matrices.method_22907(class_7833.field_40714.rotationDegrees(45.0f));
        }
    }
}
