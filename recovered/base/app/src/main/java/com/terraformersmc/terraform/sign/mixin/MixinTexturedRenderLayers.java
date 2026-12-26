package com.terraformersmc.terraform.sign.mixin;

import com.terraformersmc.terraform.sign.SpriteIdentifierRegistry;
import java.util.function.Consumer;
import net.minecraft.class_4722;
import net.minecraft.class_4730;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/terraform-wood-api-v1-7.0.1.jar:com/terraformersmc/terraform/sign/mixin/MixinTexturedRenderLayers.class */
@Mixin({class_4722.class})
public class MixinTexturedRenderLayers {
    @Inject(method = {"addDefaultTextures"}, at = {@At("RETURN")})
    private static void injectTerrestriaSigns(Consumer<class_4730> consumer, CallbackInfo info) {
        for (class_4730 identifier : SpriteIdentifierRegistry.INSTANCE.getIdentifiers()) {
            consumer.accept(identifier);
        }
    }
}
