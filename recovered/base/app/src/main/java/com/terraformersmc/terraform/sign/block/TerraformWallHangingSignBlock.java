package com.terraformersmc.terraform.sign.block;

import com.terraformersmc.terraform.sign.BlockSettingsLock;
import com.terraformersmc.terraform.sign.TerraformHangingSign;
import net.minecraft.class_2960;
import net.minecraft.class_4719;
import net.minecraft.class_4970;
import net.minecraft.class_7715;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/terraform-wood-api-v1-7.0.1.jar:com/terraformersmc/terraform/sign/block/TerraformWallHangingSignBlock.class */
public class TerraformWallHangingSignBlock extends class_7715 implements TerraformHangingSign {
    private final class_2960 texture;
    private final class_2960 guiTexture;

    public TerraformWallHangingSignBlock(class_2960 texture, class_2960 guiTexture, class_4970.class_2251 settings) {
        super(BlockSettingsLock.lock(settings), class_4719.field_21676);
        this.texture = texture;
        this.guiTexture = guiTexture;
    }

    @Override // com.terraformersmc.terraform.sign.TerraformSign
    public class_2960 getTexture() {
        return this.texture;
    }

    @Override // com.terraformersmc.terraform.sign.TerraformHangingSign
    public class_2960 getGuiTexture() {
        return this.guiTexture;
    }
}
