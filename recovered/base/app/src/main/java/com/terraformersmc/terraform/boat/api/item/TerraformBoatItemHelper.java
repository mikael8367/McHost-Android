package com.terraformersmc.terraform.boat.api.item;

import com.terraformersmc.terraform.boat.api.TerraformBoatType;
import com.terraformersmc.terraform.boat.impl.item.TerraformBoatDispenserBehavior;
import com.terraformersmc.terraform.boat.impl.item.TerraformBoatItem;
import net.minecraft.class_1792;
import net.minecraft.class_1935;
import net.minecraft.class_2315;
import net.minecraft.class_2378;
import net.minecraft.class_2960;
import net.minecraft.class_5321;
import net.minecraft.class_7923;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/terraform-wood-api-v1-7.0.1.jar:com/terraformersmc/terraform/boat/api/item/TerraformBoatItemHelper.class */
public final class TerraformBoatItemHelper {
    private TerraformBoatItemHelper() {
    }

    public static class_1792 registerBoatItem(class_2960 id2, class_5321<TerraformBoatType> boatKey, boolean chest) {
        return registerBoatItem(id2, boatKey, chest, new class_1792.class_1793().method_7889(1));
    }

    public static class_1792 registerBoatItem(class_2960 id2, class_5321<TerraformBoatType> boatKey, boolean chest, class_1792.class_1793 settings) {
        class_1792 item = new TerraformBoatItem(boatKey, chest, settings);
        class_2378.method_10230(class_7923.field_41178, id2, item);
        registerBoatDispenserBehavior(item, boatKey, chest);
        return item;
    }

    public static void registerBoatDispenserBehavior(class_1935 item, class_5321<TerraformBoatType> boatKey, boolean chest) {
        class_2315.method_10009(item, new TerraformBoatDispenserBehavior(boatKey, chest));
    }
}
