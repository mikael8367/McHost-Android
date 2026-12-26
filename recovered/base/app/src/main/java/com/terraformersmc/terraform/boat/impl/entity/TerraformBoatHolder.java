package com.terraformersmc.terraform.boat.impl.entity;

import com.terraformersmc.terraform.boat.api.TerraformBoatType;
import com.terraformersmc.terraform.boat.api.TerraformBoatTypeRegistry;
import net.minecraft.class_1690;
import net.minecraft.class_2487;
import net.minecraft.class_2960;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/terraform-wood-api-v1-7.0.1.jar:com/terraformersmc/terraform/boat/impl/entity/TerraformBoatHolder.class */
public interface TerraformBoatHolder {
    public static final String BOAT_KEY = "TerraformBoat";

    TerraformBoatType getTerraformBoat();

    void setTerraformBoat(TerraformBoatType terraformBoatType);

    default boolean hasValidTerraformBoat() {
        return getTerraformBoat() != null;
    }

    default void readTerraformBoatFromNbt(class_2487 nbt) {
        TerraformBoatType boat;
        class_2960 id2 = class_2960.method_12829(nbt.method_10558(BOAT_KEY));
        if (id2 != null && (boat = (TerraformBoatType) TerraformBoatTypeRegistry.INSTANCE.method_10223(id2)) != null) {
            setTerraformBoat(boat);
        }
    }

    default void writeTerraformBoatToNbt(class_2487 nbt) {
        class_2960 boatId = TerraformBoatTypeRegistry.INSTANCE.method_10221(getTerraformBoat());
        if (boatId != null) {
            nbt.method_10582(BOAT_KEY, boatId.toString());
        }
    }

    default class_1690.class_1692 getImpersonatedBoatType() {
        return getTerraformBoat().isRaft() ? class_1690.class_1692.field_40161 : class_1690.class_1692.field_7727;
    }
}
