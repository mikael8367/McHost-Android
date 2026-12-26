package com.glisco.numismaticoverhaul.client;

import com.glisco.numismaticoverhaul.block.ShopBlockEntity;
import net.minecraft.class_1747;
import net.minecraft.class_1799;
import net.minecraft.class_1937;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_4608;
import net.minecraft.class_5614;
import net.minecraft.class_761;
import net.minecraft.class_7833;
import net.minecraft.class_811;
import net.minecraft.class_827;

/* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/client/ShopBlockEntityRender.class */
public class ShopBlockEntityRender implements class_827<ShopBlockEntity> {
    public ShopBlockEntityRender(class_5614.class_5615 context) {
    }

    /* JADX INFO: renamed from: render, reason: merged with bridge method [inline-methods] */
    public void method_3569(ShopBlockEntity entity, float tickDelta, class_4587 matrices, class_4597 vertexConsumers, int light, int overlay) {
        class_310 client = class_310.method_1551();
        class_1937 world = entity.method_10997();
        if (entity.getOffers().isEmpty() || world == null) {
            return;
        }
        class_1799 toRender = entity.getItemToRender();
        boolean isBlockItem = toRender.method_7909() instanceof class_1747;
        int lightAbove = class_761.method_23794(world, entity.method_11016().method_10084());
        matrices.method_22903();
        matrices.method_22904(0.5d, isBlockItem ? 0.85d : 0.95d, 0.5d);
        float scale = isBlockItem ? 0.95f : 0.85f;
        matrices.method_22905(scale, scale, scale);
        matrices.method_22907(class_7833.field_40716.rotationDegrees((float) ((System.currentTimeMillis() / 20.0d) % 360.0d)));
        client.method_1480().method_23178(toRender, class_811.field_4318, lightAbove, class_4608.field_21444, matrices, vertexConsumers, world, 0);
        matrices.method_22909();
    }
}
