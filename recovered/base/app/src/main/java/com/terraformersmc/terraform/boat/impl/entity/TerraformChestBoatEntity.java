package com.terraformersmc.terraform.boat.impl.entity;

import com.terraformersmc.terraform.boat.api.TerraformBoatType;
import com.terraformersmc.terraform.boat.impl.TerraformBoatInitializer;
import com.terraformersmc.terraform.boat.impl.TerraformBoatTrackedData;
import java.util.Optional;
import net.minecraft.class_1299;
import net.minecraft.class_1690;
import net.minecraft.class_1792;
import net.minecraft.class_1937;
import net.minecraft.class_2487;
import net.minecraft.class_2561;
import net.minecraft.class_2940;
import net.minecraft.class_2945;
import net.minecraft.class_7264;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/terraform-wood-api-v1-7.0.1.jar:com/terraformersmc/terraform/boat/impl/entity/TerraformChestBoatEntity.class */
public class TerraformChestBoatEntity extends class_7264 implements TerraformBoatHolder {
    private static final class_2940<Optional<TerraformBoatType>> TERRAFORM_BOAT = class_2945.method_12791(TerraformChestBoatEntity.class, TerraformBoatTrackedData.HANDLER);

    public TerraformChestBoatEntity(class_1299<? extends TerraformChestBoatEntity> type, class_1937 world) {
        super(type, world);
    }

    public TerraformChestBoatEntity(class_1937 world) {
        this(TerraformBoatInitializer.CHEST_BOAT, world);
    }

    public TerraformChestBoatEntity(class_1937 world, double x3, double y2, double z2) {
        this(TerraformBoatInitializer.CHEST_BOAT, world);
        method_5814(x3, y2, z2);
        this.field_6014 = x3;
        this.field_6036 = y2;
        this.field_5969 = z2;
    }

    @Override // com.terraformersmc.terraform.boat.impl.entity.TerraformBoatHolder
    public TerraformBoatType getTerraformBoat() {
        return (TerraformBoatType) ((Optional) this.field_6011.method_12789(TERRAFORM_BOAT)).orElse(null);
    }

    @Override // com.terraformersmc.terraform.boat.impl.entity.TerraformBoatHolder
    public void setTerraformBoat(TerraformBoatType boat) {
        this.field_6011.method_12778(TERRAFORM_BOAT, Optional.of(boat));
    }

    protected class_2561 method_23315() {
        return class_1299.field_38096.method_5897();
    }

    public class_1792 method_7557() {
        return getTerraformBoat().getChestItem();
    }

    public boolean method_5727(double cameraX, double cameraY, double cameraZ) {
        return hasValidTerraformBoat() && super.method_5727(cameraX, cameraY, cameraZ);
    }

    public void method_5773() {
        if (hasValidTerraformBoat()) {
            super.method_5773();
        } else {
            method_31472();
        }
    }

    /* JADX INFO: renamed from: method_47884, reason: merged with bridge method [inline-methods] */
    public void method_47826(class_1690.class_1692 type) {
    }

    /* JADX INFO: renamed from: method_47885, reason: merged with bridge method [inline-methods] */
    public class_1690.class_1692 method_47827() {
        return getImpersonatedBoatType();
    }

    protected void method_5693() {
        super.method_5693();
        this.field_6011.method_12784(TERRAFORM_BOAT, Optional.empty());
    }

    protected void method_5749(class_2487 nbt) {
        super.method_5749(nbt);
        readTerraformBoatFromNbt(nbt);
        if (!hasValidTerraformBoat()) {
            method_31472();
        }
    }

    protected void method_5652(class_2487 nbt) {
        super.method_5652(nbt);
        writeTerraformBoatToNbt(nbt);
    }
}
