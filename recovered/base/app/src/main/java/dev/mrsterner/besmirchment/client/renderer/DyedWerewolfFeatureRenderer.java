package dev.mrsterner.besmirchment.client.renderer;

import dev.mrsterner.besmirchment.common.Besmirchment;
import dev.mrsterner.besmirchment.common.entity.interfaces.DyeableEntity;
import dev.mrsterner.besmirchment.common.registry.BSMUtil;
import moriyashiine.bewitchment.client.model.entity.living.WerewolfEntityModel;
import moriyashiine.bewitchment.common.entity.living.WerewolfEntity;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_243;
import net.minecraft.class_2960;
import net.minecraft.class_3883;
import net.minecraft.class_3887;
import net.minecraft.class_4587;
import net.minecraft.class_4597;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:dev/mrsterner/besmirchment/client/renderer/DyedWerewolfFeatureRenderer.class */
@Environment(EnvType.CLIENT)
public class DyedWerewolfFeatureRenderer extends class_3887<WerewolfEntity, WerewolfEntityModel<WerewolfEntity>> {
    private static final class_2960 TINTED_TEXTURE = Besmirchment.id("textures/entity/werewolf/tinted.png");

    public DyedWerewolfFeatureRenderer(class_3883<WerewolfEntity, WerewolfEntityModel<WerewolfEntity>> featureRendererContext) {
        super(featureRendererContext);
    }

    /* JADX INFO: renamed from: render, reason: merged with bridge method [inline-methods] */
    public void method_4199(class_4587 matrices, class_4597 vertexConsumers, int light, WerewolfEntity entity, float limbAngle, float limbDistance, float tickDelta, float animationProgress, float headYaw, float headPitch) {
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
