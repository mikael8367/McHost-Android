package dev.mrsterner.besmirchment.mixin.client;

import dev.mrsterner.besmirchment.common.entity.interfaces.DyeableEntity;
import dev.mrsterner.besmirchment.common.registry.BSMTransformations;
import dev.mrsterner.besmirchment.common.registry.BSMUtil;
import net.minecraft.class_1309;
import net.minecraft.class_1921;
import net.minecraft.class_243;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_5617;
import net.minecraft.class_765;
import net.minecraft.class_897;
import net.minecraft.class_922;
import org.joml.Vector3f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:dev/mrsterner/besmirchment/mixin/client/LivingEntityRendererMixin.class */
@Mixin({class_922.class})
public abstract class LivingEntityRendererMixin extends class_897 {
    protected LivingEntityRendererMixin(class_5617.class_5618 ctx) {
        super(ctx);
    }

    @Inject(method = {"getRenderLayer"}, at = {@At("HEAD")}, cancellable = true)
    private void getRenderLayer(class_1309 entity, boolean showBody, boolean translucent, boolean showOutline, CallbackInfoReturnable<class_1921> cir) {
        if (BSMTransformations.isLich(entity, true)) {
            cir.setReturnValue(class_1921.method_23580(method_3931(entity)));
        }
    }

    @ModifyArgs(method = {"render"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/entity/model/EntityModel;render(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumer;IIFFFF)V"))
    private void ghostify(Args args, class_1309 entity, float f10, float g3, class_4587 matrixStack, class_4597 vertexConsumerProvider, int i4) {
        if (BSMTransformations.isLich(entity, true)) {
            args.set(2, Integer.valueOf(class_765.method_23687(15, 15)));
            if ((entity instanceof DyeableEntity) && (((DyeableEntity) entity).getColor() >= 0 || ((DyeableEntity) entity).getColor() == -69)) {
                class_243 v2 = class_243.method_24457(((DyeableEntity) entity).getColor() == -69 ? BSMUtil.HSBtoRGB(((entity.field_6012 + g3) % 100.0f) / 100.0f, 1.0f, 1.0f) : ((DyeableEntity) entity).getColor());
                Vector3f rgb = new Vector3f((float) v2.field_1352, (float) v2.field_1351, (float) v2.field_1350);
                args.set(4, Float.valueOf(rgb.x));
                args.set(5, Float.valueOf(rgb.y));
                args.set(6, Float.valueOf(rgb.z));
            } else {
                args.set(4, Float.valueOf(0.5f));
                args.set(5, Float.valueOf(1.0f));
                args.set(6, Float.valueOf(0.5f));
            }
            args.set(7, Float.valueOf(0.6f));
        }
    }
}
