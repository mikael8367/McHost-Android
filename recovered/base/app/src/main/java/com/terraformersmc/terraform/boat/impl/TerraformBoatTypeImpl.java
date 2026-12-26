package com.terraformersmc.terraform.boat.impl;

import com.terraformersmc.terraform.boat.api.TerraformBoatType;
import net.minecraft.class_1792;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/terraform-wood-api-v1-7.0.1.jar:com/terraformersmc/terraform/boat/impl/TerraformBoatTypeImpl.class */
public class TerraformBoatTypeImpl implements TerraformBoatType {
    private final boolean raft;
    private final class_1792 item;
    private final class_1792 chestItem;
    private final class_1792 planks;

    public TerraformBoatTypeImpl(boolean raft, class_1792 item, class_1792 chestItem, class_1792 planks) {
        this.raft = raft;
        this.item = item;
        this.chestItem = chestItem;
        this.planks = planks;
    }

    @Override // com.terraformersmc.terraform.boat.api.TerraformBoatType
    public boolean isRaft() {
        return this.raft;
    }

    @Override // com.terraformersmc.terraform.boat.api.TerraformBoatType
    public class_1792 getItem() {
        return this.item;
    }

    @Override // com.terraformersmc.terraform.boat.api.TerraformBoatType
    public class_1792 getChestItem() {
        return this.chestItem;
    }

    @Override // com.terraformersmc.terraform.boat.api.TerraformBoatType
    public class_1792 getPlanks() {
        return this.planks;
    }
}
