package dev.mrsterner.besmirchment.client.renderer;

import dev.mrsterner.besmirchment.client.BesmirchmentClient;
import dev.mrsterner.besmirchment.client.model.BeelzebubEntityModel;
import dev.mrsterner.besmirchment.common.Besmirchment;
import dev.mrsterner.besmirchment.common.entity.BeelzebubEntity;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1297;
import net.minecraft.class_1308;
import net.minecraft.class_1309;
import net.minecraft.class_2960;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_5617;
import net.minecraft.class_927;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:dev/mrsterner/besmirchment/client/renderer/BeelzebubEntityRenderer.class */
@Environment(EnvType.CLIENT)
public class BeelzebubEntityRenderer extends class_927<BeelzebubEntity, BeelzebubEntityModel<BeelzebubEntity>> {
    private static final class_2960 TEXTURE = Besmirchment.id("textures/entity/beelzebub.png");

    protected /* bridge */ /* synthetic */ boolean method_4055(class_1309 class_1309Var) {
        return super.method_4071((class_1308) class_1309Var);
    }

    protected /* bridge */ /* synthetic */ boolean method_3921(class_1297 class_1297Var) {
        return super.method_4071((class_1308) class_1297Var);
    }

    public BeelzebubEntityRenderer(class_5617.class_5618 context) {
        super(context, new BeelzebubEntityModel(context.method_32167(BesmirchmentClient.BEELZEBUB_MODEL_LAYER)), 0.5f);
    }

    /* JADX INFO: renamed from: render, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void method_3936(BeelzebubEntity mobEntity, float f10, float g3, class_4587 matrixStack, class_4597 vertexConsumerProvider, int i4) {
        if (mobEntity.method_5715()) {
            matrixStack.method_22904(0.0d, 0.1d, 0.0d);
        }
        super.method_4072(mobEntity, f10, g3, matrixStack, vertexConsumerProvider, i4);
    }

    /* JADX INFO: renamed from: getTexture, reason: merged with bridge method [inline-methods] */
    public class_2960 method_3931(BeelzebubEntity entity) {
        return TEXTURE;
    }
}
