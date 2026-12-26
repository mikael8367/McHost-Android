package dev.mrsterner.besmirchment.client.renderer;

import dev.mrsterner.besmirchment.common.Besmirchment;
import dev.mrsterner.besmirchment.common.entity.interfaces.TameableDemon;
import moriyashiine.bewitchment.client.model.entity.living.DemonEntityModel;
import moriyashiine.bewitchment.common.entity.living.DemonEntity;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_2960;
import net.minecraft.class_3883;
import net.minecraft.class_3887;
import net.minecraft.class_4587;
import net.minecraft.class_4597;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:dev/mrsterner/besmirchment/client/renderer/TamedDemonEntityRenderer.class */
@Environment(EnvType.CLIENT)
public class TamedDemonEntityRenderer extends class_3887<DemonEntity, DemonEntityModel<DemonEntity>> {
    private static final class_2960 COLLAR_TEXTURE = Besmirchment.id("textures/entity/demon_collar.png");

    public TamedDemonEntityRenderer(class_3883<DemonEntity, DemonEntityModel<DemonEntity>> featureRendererContext) {
        super(featureRendererContext);
    }

    /* JADX INFO: renamed from: render, reason: merged with bridge method [inline-methods] */
    public void method_4199(class_4587 matrices, class_4597 vertexConsumers, int light, DemonEntity entity, float limbAngle, float limbDistance, float tickDelta, float animationProgress, float headYaw, float headPitch) {
        if (((TameableDemon) entity).isTamed()) {
            method_23196(method_17165(), method_17165(), COLLAR_TEXTURE, matrices, vertexConsumers, light, entity, limbAngle, limbDistance, animationProgress, headYaw, headPitch, tickDelta, 1.0f, 1.0f, 1.0f);
        }
    }
}
