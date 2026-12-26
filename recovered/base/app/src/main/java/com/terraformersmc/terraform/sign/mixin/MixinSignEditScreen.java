package com.terraformersmc.terraform.sign.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.terraformersmc.terraform.sign.TerraformSign;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_2680;
import net.minecraft.class_332;
import net.minecraft.class_4719;
import net.minecraft.class_4722;
import net.minecraft.class_4730;
import net.minecraft.class_498;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/terraform-wood-api-v1-7.0.1.jar:com/terraformersmc/terraform/sign/mixin/MixinSignEditScreen.class */
@Mixin({class_498.class})
@Environment(EnvType.CLIENT)
public class MixinSignEditScreen {
    @WrapOperation(method = {"renderSignBackground"}, at = {@At(value = "INVOKE", target = "Lnet/minecraft/client/render/TexturedRenderLayers;getSignTextureId(Lnet/minecraft/block/WoodType;)Lnet/minecraft/client/util/SpriteIdentifier;")})
    private class_4730 getTerraformSignTextureId(class_4719 type, Operation<class_4730> original, class_332 drawContext, class_2680 state) {
        TerraformSign terraformSignMethod_26204 = state.method_26204();
        if (terraformSignMethod_26204 instanceof TerraformSign) {
            TerraformSign signBlock = terraformSignMethod_26204;
            return new class_4730(class_4722.field_21708, signBlock.getTexture());
        }
        return original.call(type);
    }
}
