package com.terraformersmc.terraform.boat.impl.item;

import com.terraformersmc.terraform.boat.api.TerraformBoatType;
import com.terraformersmc.terraform.boat.api.TerraformBoatTypeRegistry;
import com.terraformersmc.terraform.boat.impl.entity.TerraformBoatEntity;
import com.terraformersmc.terraform.boat.impl.entity.TerraformChestBoatEntity;
import net.minecraft.class_1297;
import net.minecraft.class_1799;
import net.minecraft.class_2315;
import net.minecraft.class_2338;
import net.minecraft.class_2342;
import net.minecraft.class_2347;
import net.minecraft.class_2350;
import net.minecraft.class_2357;
import net.minecraft.class_3218;
import net.minecraft.class_3486;
import net.minecraft.class_5321;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/terraform-wood-api-v1-7.0.1.jar:com/terraformersmc/terraform/boat/impl/item/TerraformBoatDispenserBehavior.class */
public class TerraformBoatDispenserBehavior extends class_2347 {
    private static final class_2357 FALLBACK_BEHAVIOR = new class_2347();
    private static final float OFFSET_MULTIPLIER = 1.125f;
    private final class_5321<TerraformBoatType> boatKey;
    private final boolean chest;

    public TerraformBoatDispenserBehavior(class_5321<TerraformBoatType> boatKey, boolean chest) {
        this.boatKey = boatKey;
        this.chest = chest;
    }

    public class_1799 method_10135(class_2342 pointer, class_1799 stack) {
        class_1297 class_1297Var;
        class_2350 facing = pointer.method_10120().method_11654(class_2315.field_10918);
        double x3 = pointer.method_10216() + ((double) (facing.method_10148() * OFFSET_MULTIPLIER));
        double y2 = pointer.method_10214() + ((double) (facing.method_10164() * OFFSET_MULTIPLIER));
        double z2 = pointer.method_10215() + ((double) (facing.method_10165() * OFFSET_MULTIPLIER));
        class_3218 class_3218VarMethod_10207 = pointer.method_10207();
        class_2338 pos = pointer.method_10122().method_10093(facing);
        if (class_3218VarMethod_10207.method_8316(pos).method_15767(class_3486.field_15517)) {
            y2 += 1.0d;
        } else if (!class_3218VarMethod_10207.method_8320(pos).method_26215() || !class_3218VarMethod_10207.method_8316(pos.method_10074()).method_15767(class_3486.field_15517)) {
            return FALLBACK_BEHAVIOR.dispense(pointer, stack);
        }
        TerraformBoatType boatType = (TerraformBoatType) TerraformBoatTypeRegistry.INSTANCE.method_31140(this.boatKey);
        if (this.chest) {
            class_1297 terraformChestBoatEntity = new TerraformChestBoatEntity(class_3218VarMethod_10207, x3, y2, z2);
            terraformChestBoatEntity.setTerraformBoat(boatType);
            class_1297Var = terraformChestBoatEntity;
        } else {
            class_1297 terraformBoatEntity = new TerraformBoatEntity(class_3218VarMethod_10207, x3, y2, z2);
            terraformBoatEntity.setTerraformBoat(boatType);
            class_1297Var = terraformBoatEntity;
        }
        class_1297Var.method_36456(facing.method_10144());
        class_3218VarMethod_10207.method_8649(class_1297Var);
        stack.method_7934(1);
        return stack;
    }
}
