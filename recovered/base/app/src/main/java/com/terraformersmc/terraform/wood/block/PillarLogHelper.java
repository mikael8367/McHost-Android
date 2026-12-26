package com.terraformersmc.terraform.wood.block;

import net.minecraft.class_2350;
import net.minecraft.class_2465;
import net.minecraft.class_2498;
import net.minecraft.class_2766;
import net.minecraft.class_3620;
import net.minecraft.class_4970;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/terraform-wood-api-v1-7.0.1.jar:com/terraformersmc/terraform/wood/block/PillarLogHelper.class */
public class PillarLogHelper {
    public static class_2465 of(class_3620 color) {
        return new class_2465(class_4970.class_2251.method_9637().method_31710(color).method_51368(class_2766.field_12651).method_9632(2.0f).method_9626(class_2498.field_11547).method_50013());
    }

    public static class_2465 of(class_3620 wood, class_3620 bark) {
        return new class_2465(class_4970.class_2251.method_9637().method_51520(state -> {
            return class_2350.class_2351.field_11052.equals(state.method_11654(class_2465.field_11459)) ? wood : bark;
        }).method_51368(class_2766.field_12651).method_9632(2.0f).method_9626(class_2498.field_11547).method_50013());
    }

    public static class_2465 ofNether(class_3620 color) {
        return new class_2465(class_4970.class_2251.method_9637().method_31710(color).method_51368(class_2766.field_12651).method_9632(2.0f).method_9626(class_2498.field_22152));
    }

    public static class_2465 ofNether(class_3620 wood, class_3620 bark) {
        return new class_2465(class_4970.class_2251.method_9637().method_51520(state -> {
            return class_2350.class_2351.field_11052.equals(state.method_11654(class_2465.field_11459)) ? wood : bark;
        }).method_51368(class_2766.field_12651).method_9632(2.0f).method_9626(class_2498.field_22152));
    }
}
