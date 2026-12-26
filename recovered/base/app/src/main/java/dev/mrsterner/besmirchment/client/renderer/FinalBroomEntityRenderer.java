package dev.mrsterner.besmirchment.client.renderer;

import com.unity3d.services.UnityAdsConstants;
import dev.mrsterner.besmirchment.common.Besmirchment;
import dev.mrsterner.besmirchment.common.entity.FinalBroomEntity;
import dev.mrsterner.besmirchment.common.registry.BSMUtil;
import moriyashiine.bewitchment.api.client.model.BroomEntityModel;
import moriyashiine.bewitchment.api.client.renderer.BroomEntityRenderer;
import moriyashiine.bewitchment.client.BewitchmentClient;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_243;
import net.minecraft.class_2960;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_4608;
import net.minecraft.class_5617;
import net.minecraft.class_7833;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:dev/mrsterner/besmirchment/client/renderer/FinalBroomEntityRenderer.class */
@Environment(EnvType.CLIENT)
public class FinalBroomEntityRenderer extends BroomEntityRenderer<FinalBroomEntity> {
    private final BroomEntityModel bristleModel;
    private static final class_2960 TEXTURE = Besmirchment.id("textures/entity/broom/final_broom_base.png");
    private static final class_2960 TEXTURE_BRISTLES = Besmirchment.id("textures/entity/broom/final_broom_tintable.png");

    public FinalBroomEntityRenderer(class_5617.class_5618 ctx) {
        super(ctx);
        this.bristleModel = new BroomEntityModel(ctx.method_32167(BewitchmentClient.BROOM_MODEL_LAYER));
    }

    /* JADX INFO: renamed from: render, reason: merged with bridge method [inline-methods] */
    public void method_3936(FinalBroomEntity entity, float yaw, float tickDelta, class_4587 matrices, class_4597 vertexConsumers, int light) {
        super.render(entity, yaw, tickDelta, matrices, vertexConsumers, light);
        class_243 rgb = class_243.method_24457(BSMUtil.HSBtoRGB(((entity.field_6012 + tickDelta) % 100.0f) / 100.0f, 1.0f, 1.0f));
        matrices.method_22903();
        matrices.method_22904(0.0d, -1.0d, 0.0d);
        matrices.method_22907(class_7833.field_40716.rotationDegrees((90.0f - yaw) + 90.0f));
        matrices.method_22904(0.0d, 0.0d, -0.35d);
        this.bristleModel.setAngles(entity, yaw, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, entity.field_6012 + entity.method_5628(), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        this.bristleModel.method_2828(matrices, vertexConsumers.getBuffer(this.bristleModel.method_23500(TEXTURE_BRISTLES)), 15728640, class_4608.field_21444, (float) rgb.method_10216(), (float) rgb.method_10214(), (float) rgb.method_10215(), 1.0f);
        matrices.method_22909();
    }

    /* JADX INFO: renamed from: getTexture, reason: merged with bridge method [inline-methods] */
    public class_2960 method_3931(FinalBroomEntity entity) {
        return TEXTURE;
    }
}
