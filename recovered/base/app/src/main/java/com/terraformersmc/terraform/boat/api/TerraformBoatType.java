package com.terraformersmc.terraform.boat.api;

import com.terraformersmc.terraform.boat.impl.TerraformBoatTypeImpl;
import net.minecraft.class_1792;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/terraform-wood-api-v1-7.0.1.jar:com/terraformersmc/terraform/boat/api/TerraformBoatType.class */
public interface TerraformBoatType {
    boolean isRaft();

    class_1792 getItem();

    class_1792 getChestItem();

    class_1792 getPlanks();

    /* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/terraform-wood-api-v1-7.0.1.jar:com/terraformersmc/terraform/boat/api/TerraformBoatType$Builder.class */
    public static class Builder {
        private boolean raft;
        private class_1792 item;
        private class_1792 chestItem;
        private class_1792 planks;

        public TerraformBoatType build() {
            return new TerraformBoatTypeImpl(this.raft, this.item, this.chestItem, this.planks);
        }

        public Builder raft() {
            this.raft = true;
            return this;
        }

        public Builder item(class_1792 item) {
            this.item = item;
            return this;
        }

        public Builder chestItem(class_1792 chestItem) {
            this.chestItem = chestItem;
            return this;
        }

        public Builder planks(class_1792 planks) {
            this.planks = planks;
            return this;
        }
    }
}
