package net.devtech.stacc.mixin;

import com.unity3d.services.UnityAdsConstants;
import net.devtech.stacc.ItemCountRenderHandler;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1799;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_4587;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

/* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:META-INF/jars/stacc-1.5.3-pre.1.jar:net/devtech/stacc/mixin/RenderItemCountFixin.class */
@Mixin({class_332.class})
@Environment(EnvType.CLIENT)
public class RenderItemCountFixin {

    @Shadow
    @Final
    private class_4587 field_44657;

    @Redirect(method = {"drawItemInSlot(Lnet/minecraft/client/font/TextRenderer;Lnet/minecraft/item/ItemStack;IILjava/lang/String;)V"}, at = @At(value = "INVOKE", target = "Ljava/lang/String;valueOf(I)Ljava/lang/String;"))
    private String render(int i4) {
        return ItemCountRenderHandler.getInstance().toConsiseString(i4);
    }

    @Redirect(method = {"drawItemInSlot(Lnet/minecraft/client/font/TextRenderer;Lnet/minecraft/item/ItemStack;IILjava/lang/String;)V"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/font/TextRenderer;getWidth(Ljava/lang/String;)I"))
    private int width(class_327 renderer, String text) {
        return (int) (renderer.method_1727(text) * ItemCountRenderHandler.getInstance().scale(text));
    }

    @Inject(method = {"drawItemInSlot(Lnet/minecraft/client/font/TextRenderer;Lnet/minecraft/item/ItemStack;IILjava/lang/String;)V"}, at = {@At(value = "INVOKE", target = "Lnet/minecraft/client/util/math/MatrixStack;translate(FFF)V", shift = At.Shift.AFTER)}, locals = LocalCapture.CAPTURE_FAILHARD)
    private void rescaleText(class_327 textRenderer, class_1799 stack, int x3, int y2, String countOverride, CallbackInfo ci2, String string) {
        float f10 = ItemCountRenderHandler.getInstance().scale(string);
        if (f10 != 1.0f) {
            this.field_44657.method_46416(x3 * (1.0f - f10), (y2 * (1.0f - f10)) + ((1.0f - f10) * 16.0f), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            this.field_44657.method_22905(f10, f10, f10);
        }
    }
}
