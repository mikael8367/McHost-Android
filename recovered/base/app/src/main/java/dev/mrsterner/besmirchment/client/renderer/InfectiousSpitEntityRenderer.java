package dev.mrsterner.besmirchment.client.renderer;

import com.unity3d.services.UnityAdsConstants;
import dev.mrsterner.besmirchment.common.entity.InfectiousSpitEntity;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_243;
import net.minecraft.class_2960;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_4608;
import net.minecraft.class_5602;
import net.minecraft.class_5617;
import net.minecraft.class_581;
import net.minecraft.class_7833;
import net.minecraft.class_897;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:dev/mrsterner/besmirchment/client/renderer/InfectiousSpitEntityRenderer.class */
@Environment(EnvType.CLIENT)
public class InfectiousSpitEntityRenderer extends class_897<InfectiousSpitEntity> {
    private static final class_2960 TEXTURE = new class_2960("textures/entity/llama/spit.png");
    private final class_581<InfectiousSpitEntity> model;

    public InfectiousSpitEntityRenderer(class_5617.class_5618 ctx) {
        super(ctx);
        this.model = new class_581<>(ctx.method_32167(class_5602.field_27612));
    }

    /* JADX INFO: renamed from: render, reason: merged with bridge method [inline-methods] */
    public void method_3936(InfectiousSpitEntity llamaSpitEntity, float f10, float g3, class_4587 matrixStack, class_4597 vertexConsumerProvider, int i4) {
        matrixStack.method_22903();
        matrixStack.method_22904(0.0d, 0.15d, 0.0d);
        matrixStack.method_22907(class_7833.field_40716.rotationDegrees(class_3532.method_16439(g3, llamaSpitEntity.field_5982, llamaSpitEntity.method_36454()) - 90.0f));
        matrixStack.method_22907(class_7833.field_40718.rotationDegrees(class_3532.method_16439(g3, llamaSpitEntity.field_6004, llamaSpitEntity.method_36455())));
        this.model.method_2819(llamaSpitEntity, g3, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.1f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        class_4588 vertexConsumer = vertexConsumerProvider.getBuffer(this.model.method_23500(TEXTURE));
        class_243 rgb = class_243.method_24457(llamaSpitEntity.getColor());
        this.model.method_2828(matrixStack, vertexConsumer, i4, class_4608.field_21444, (float) rgb.field_1352, (float) rgb.field_1351, (float) rgb.field_1350, 1.0f);
        matrixStack.method_22909();
        super.method_3936(llamaSpitEntity, f10, g3, matrixStack, vertexConsumerProvider, i4);
    }

    /* JADX INFO: renamed from: getTexture, reason: merged with bridge method [inline-methods] */
    public class_2960 method_3931(InfectiousSpitEntity llamaSpitEntity) {
        return TEXTURE;
    }
}
