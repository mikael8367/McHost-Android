package com.terraformersmc.terraform.sign.mixin;

import com.terraformersmc.terraform.sign.TerraformSign;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_4722;
import net.minecraft.class_4730;
import net.minecraft.class_7761;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/terraform-wood-api-v1-7.0.1.jar:com/terraformersmc/terraform/sign/mixin/MixinHangingSignBlockEntityRenderer.class */
@Mixin({class_7761.class})
@Environment(EnvType.CLIENT)
public abstract class MixinHangingSignBlockEntityRenderer extends MixinSignBlockEntityRenderer {
    @Inject(method = {"getTextureId"}, at = {@At("HEAD")}, cancellable = true)
    private void getHangingSignTextureId(CallbackInfoReturnable<class_4730> ci2) {
        if (this.terraform$renderedBlockEntity != null) {
            TerraformSign terraformSignMethod_26204 = this.terraform$renderedBlockEntity.method_11010().method_26204();
            if (terraformSignMethod_26204 instanceof TerraformSign) {
                TerraformSign signBlock = terraformSignMethod_26204;
                ci2.setReturnValue(new class_4730(class_4722.field_21708, signBlock.getTexture()));
            }
        }
    }
}
