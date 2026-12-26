package dev.mrsterner.besmirchment.client.renderer;

import dev.mrsterner.besmirchment.client.BesmirchmentClient;
import dev.mrsterner.besmirchment.client.model.WerepyreEntityModel;
import dev.mrsterner.besmirchment.common.Besmirchment;
import dev.mrsterner.besmirchment.common.entity.WerepyreEntity;
import dev.mrsterner.besmirchment.common.entity.interfaces.DyeableEntity;
import moriyashiine.bewitchment.common.entity.living.util.BWHostileEntity;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1297;
import net.minecraft.class_1308;
import net.minecraft.class_1309;
import net.minecraft.class_2960;
import net.minecraft.class_5617;
import net.minecraft.class_927;
import net.minecraft.class_989;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:dev/mrsterner/besmirchment/client/renderer/WerepyreEntityRenderer.class */
@Environment(EnvType.CLIENT)
public class WerepyreEntityRenderer extends class_927<WerepyreEntity, WerepyreEntityModel<WerepyreEntity>> {
    private static class_2960[] TEXTURES;
    private static final class_2960 UNTINTED_TEXTURE = Besmirchment.id("textures/entity/werepyre/untinted.png");

    protected /* bridge */ /* synthetic */ boolean method_4055(class_1309 class_1309Var) {
        return super.method_4071((class_1308) class_1309Var);
    }

    protected /* bridge */ /* synthetic */ boolean method_3921(class_1297 class_1297Var) {
        return super.method_4071((class_1308) class_1297Var);
    }

    public WerepyreEntityRenderer(class_5617.class_5618 context) {
        super(context, new WerepyreEntityModel(context.method_32167(BesmirchmentClient.WEREPYRE_MODEL_LAYER)), 1.0f);
        method_4046(new class_989(this, context.method_43338()));
        method_4046(new DyedWerepyreFeatureRenderer(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: getTexture, reason: merged with bridge method [inline-methods] */
    public class_2960 method_3931(WerepyreEntity entity) {
        if (((DyeableEntity) entity).getColor() >= 0 || ((DyeableEntity) entity).getColor() == -69) {
            return UNTINTED_TEXTURE;
        }
        if (TEXTURES == null) {
            int variants = entity.getVariants();
            TEXTURES = new class_2960[variants];
            for (int i4 = 0; i4 < variants; i4++) {
                TEXTURES[i4] = Besmirchment.id("textures/entity/werepyre/" + i4 + ".png");
            }
        }
        return TEXTURES[((Integer) entity.method_5841().method_12789(BWHostileEntity.VARIANT)).intValue()];
    }
}
