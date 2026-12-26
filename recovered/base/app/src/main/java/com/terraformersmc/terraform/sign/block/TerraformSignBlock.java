package com.terraformersmc.terraform.sign.block;

import com.terraformersmc.terraform.sign.BlockSettingsLock;
import com.terraformersmc.terraform.sign.TerraformSign;
import net.minecraft.class_2508;
import net.minecraft.class_2960;
import net.minecraft.class_4719;
import net.minecraft.class_4970;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/terraform-wood-api-v1-7.0.1.jar:com/terraformersmc/terraform/sign/block/TerraformSignBlock.class */
public class TerraformSignBlock extends class_2508 implements TerraformSign {
    private final class_2960 texture;

    public TerraformSignBlock(class_2960 texture, class_4970.class_2251 settings) {
        super(BlockSettingsLock.lock(settings), class_4719.field_21676);
        this.texture = texture;
    }

    @Override // com.terraformersmc.terraform.sign.TerraformSign
    public class_2960 getTexture() {
        return this.texture;
    }
}
