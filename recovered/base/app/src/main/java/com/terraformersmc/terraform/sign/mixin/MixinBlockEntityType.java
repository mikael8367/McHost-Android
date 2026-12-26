package com.terraformersmc.terraform.sign.mixin;

import com.terraformersmc.terraform.sign.TerraformSign;
import net.minecraft.class_2248;
import net.minecraft.class_2591;
import net.minecraft.class_2680;
import net.minecraft.class_7713;
import net.minecraft.class_7715;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/terraform-wood-api-v1-7.0.1.jar:com/terraformersmc/terraform/sign/mixin/MixinBlockEntityType.class */
@Mixin({class_2591.class})
public class MixinBlockEntityType {
    @Inject(method = {"supports"}, at = {@At("HEAD")}, cancellable = true)
    private void supports(class_2680 state, CallbackInfoReturnable<Boolean> info) {
        class_2248 block = state.method_26204();
        if (block instanceof TerraformSign) {
            if (class_2591.field_40330.equals(this)) {
                if (!(block instanceof class_7713) && !(block instanceof class_7715)) {
                    return;
                }
            } else if (!class_2591.field_11911.equals(this)) {
                return;
            }
            info.setReturnValue(true);
        }
    }
}
