package com.terraformersmc.terraform.sign.mixin;

import com.terraformersmc.terraform.sign.BlockSettingsLock;
import net.minecraft.class_4970;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/terraform-wood-api-v1-7.0.1.jar:com/terraformersmc/terraform/sign/mixin/MixinAbstractBlockSettings.class */
@Mixin({class_4970.class_2251.class})
public class MixinAbstractBlockSettings implements BlockSettingsLock {

    @Unique
    private boolean terraform$locked = false;

    @Inject(method = {"sounds"}, at = {@At("HEAD")}, cancellable = true)
    private void terraform$preventSoundsOverride(CallbackInfoReturnable<class_4970.class_2251> ci2) {
        if (this.terraform$locked) {
            ci2.setReturnValue((class_4970.class_2251) this);
            this.terraform$locked = false;
        }
    }

    @Override // com.terraformersmc.terraform.sign.BlockSettingsLock
    public void lock() {
        this.terraform$locked = true;
    }
}
