package com.terraformersmc.terraform.boat.impl;

import com.terraformersmc.terraform.boat.api.TerraformBoatType;
import com.terraformersmc.terraform.boat.api.TerraformBoatTypeRegistry;
import com.terraformersmc.terraform.boat.impl.entity.TerraformBoatEntity;
import com.terraformersmc.terraform.boat.impl.entity.TerraformChestBoatEntity;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricEntityTypeBuilder;
import net.minecraft.class_1299;
import net.minecraft.class_1311;
import net.minecraft.class_2378;
import net.minecraft.class_2960;
import net.minecraft.class_4048;
import net.minecraft.class_7923;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/terraform-wood-api-v1-7.0.1.jar:com/terraformersmc/terraform/boat/impl/TerraformBoatInitializer.class */
public final class TerraformBoatInitializer implements ModInitializer {
    private static final class_4048 DIMENSIONS = class_4048.method_18385(1.375f, 0.5625f);
    private static final class_2378<TerraformBoatType> registryInstance = TerraformBoatTypeRegistry.INSTANCE;
    private static final class_2960 BOAT_ID = new class_2960("terraform", "boat");
    public static final class_1299<TerraformBoatEntity> BOAT = FabricEntityTypeBuilder.create(class_1311.field_17715, TerraformBoatEntity::new).dimensions(DIMENSIONS).build();
    private static final class_2960 CHEST_BOAT_ID = new class_2960("terraform", "chest_boat");
    public static final class_1299<TerraformChestBoatEntity> CHEST_BOAT = FabricEntityTypeBuilder.create(class_1311.field_17715, TerraformChestBoatEntity::new).dimensions(DIMENSIONS).build();

    public void onInitialize() {
        TerraformBoatTrackedData.register();
        class_2378.method_10230(class_7923.field_41177, BOAT_ID, BOAT);
        class_2378.method_10230(class_7923.field_41177, CHEST_BOAT_ID, CHEST_BOAT);
    }
}
