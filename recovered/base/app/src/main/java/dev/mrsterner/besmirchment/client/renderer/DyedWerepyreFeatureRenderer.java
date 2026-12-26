package dev.mrsterner.besmirchment.client.renderer;

import dev.mrsterner.besmirchment.client.model.WerepyreEntityModel;
import dev.mrsterner.besmirchment.common.Besmirchment;
import dev.mrsterner.besmirchment.common.entity.WerepyreEntity;
import dev.mrsterner.besmirchment.common.entity.interfaces.DyeableEntity;
import dev.mrsterner.besmirchment.common.registry.BSMUtil;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_243;
import net.minecraft.class_2960;
import net.minecraft.class_3883;
import net.minecraft.class_3887;
import net.minecraft.class_4587;
import net.minecraft.class_4597;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:dev/mrsterner/besmirchment/client/renderer/DyedWerepyreFeatureRenderer.class */
@Environment(EnvType.CLIENT)
public class DyedWerepyreFeatureRenderer extends class_3887<WerepyreEntity, WerepyreEntityModel<WerepyreEntity>> {
    private static final class_2960 TINTED_TEXTURE = Besmirchment.id("textures/entity/werepyre/tinted.png");

    public DyedWerepyreFeatureRenderer(class_3883<WerepyreEntity, WerepyreEntityModel<WerepyreEntity>> context) {
        super(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: render, reason: merged with bridge method [inline-methods] */
    public void method_4199(class_4587 matrices, class_4597 vertexConsumers, int light, WerepyreEntity entity, float limbAngle, float limbDistance, float tickDelta, float animationProgress, float headYaw, float headPitch) {
        int color = ((DyeableEntity) entity).getColor();
        if (color > -1) {
            class_243 rgb = class_243.method_24457(color);
            method_23196(method_17165(), method_17165(), TINTED_TEXTURE, matrices, vertexConsumers, light, entity, limbAngle, limbDistance, animationProgress, headYaw, headPitch, tickDelta, (float) rgb.method_10216(), (float) rgb.method_10214(), (float) rgb.method_10215());
        } else if (color == -69) {
            class_243 rgb2 = class_243.method_24457(BSMUtil.HSBtoRGB((animationProgress % 100.0f) / 100.0f, 1.0f, 1.0f));
            method_23196(method_17165(), method_17165(), TINTED_TEXTURE, matrices, vertexConsumers, light, entity, limbAngle, limbDistance, animationProgress, headYaw, headPitch, tickDelta, (float) rgb2.method_10216(), (float) rgb2.method_10214(), (float) rgb2.method_10215());
        }
    }
}
