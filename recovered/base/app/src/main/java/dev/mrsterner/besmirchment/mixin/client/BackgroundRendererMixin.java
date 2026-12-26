package dev.mrsterner.besmirchment.mixin.client;

import com.mojang.blaze3d.systems.RenderSystem;
import com.unity3d.services.UnityAdsConstants;
import dev.mrsterner.besmirchment.client.BesmirchmentClient;
import net.minecraft.class_4184;
import net.minecraft.class_758;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:dev/mrsterner/besmirchment/mixin/client/BackgroundRendererMixin.class */
@Mixin({class_758.class})
public abstract class BackgroundRendererMixin {
    @Inject(method = {"applyFog"}, at = {@At("HEAD")}, cancellable = true)
    private static void renderFog(class_4184 camera, class_758.class_4596 fogType, float viewDistance, boolean thickFog, float tickDelta, CallbackInfo ci2) {
        if (BesmirchmentClient.getFogTicks() > 0) {
            RenderSystem.setShaderFogStart(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            RenderSystem.setShaderFogEnd(4.0f);
            ci2.cancel();
            BesmirchmentClient.fogTicks--;
        }
    }
}
