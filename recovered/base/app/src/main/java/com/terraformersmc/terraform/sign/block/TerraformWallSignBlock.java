package com.terraformersmc.terraform.sign.block;

import com.terraformersmc.terraform.sign.BlockSettingsLock;
import com.terraformersmc.terraform.sign.TerraformSign;
import net.minecraft.class_2551;
import net.minecraft.class_2960;
import net.minecraft.class_4719;
import net.minecraft.class_4970;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/terraform-wood-api-v1-7.0.1.jar:com/terraformersmc/terraform/sign/block/TerraformWallSignBlock.class */
public class TerraformWallSignBlock extends class_2551 implements TerraformSign {
    private final class_2960 texture;

    public TerraformWallSignBlock(class_2960 texture, class_4970.class_2251 settings) {
        super(BlockSettingsLock.lock(settings), class_4719.field_21676);
        this.texture = texture;
    }

    @Override // com.terraformersmc.terraform.sign.TerraformSign
    public class_2960 getTexture() {
        return this.texture;
    }
}
