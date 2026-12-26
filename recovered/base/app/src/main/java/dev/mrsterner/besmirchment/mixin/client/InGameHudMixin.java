package dev.mrsterner.besmirchment.mixin.client;

import com.unity3d.services.UnityAdsConstants;
import dev.mrsterner.besmirchment.common.registry.BSMTransformations;
import moriyashiine.bewitchment.common.registry.BWComponents;
import moriyashiine.bewitchment.common.registry.BWTags;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1294;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_329;
import net.minecraft.class_332;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:dev/mrsterner/besmirchment/mixin/client/InGameHudMixin.class */
@Mixin(value = {class_329.class}, priority = 1001)
@Environment(EnvType.CLIENT)
public abstract class InGameHudMixin {

    @Shadow
    private int field_2029;

    @Shadow
    private int field_2011;

    @Shadow
    @Final
    private class_310 field_2035;
    private static final class_2960 BEWITCHMENT_GUI_ICONS_TEXTURE = new class_2960("bewitchment", "textures/gui/icons.png");
    private static final class_2960 EMPTY_TEXTURE = new class_2960("bewitchment", "textures/gui/empty.png");

    @Unique
    private static boolean hidden = false;

    @Shadow
    protected abstract class_1657 method_1737();

    @Inject(method = {"renderStatusBars"}, at = {@At(value = "INVOKE", shift = At.Shift.AFTER, ordinal = 2, target = "Lnet/minecraft/client/MinecraftClient;getProfiler()Lnet/minecraft/util/profiler/Profiler;")})
    private void bsm$renderPre(class_332 context, CallbackInfo ci2) {
        class_1657 player = method_1737();
        if (BSMTransformations.isWerepyre(player, true)) {
            hidden = true;
            drawBlood(context, this.field_2035.field_1724, (int) ((context.method_51421() / 2.0f) + 82.0f), context.method_51443() - 39, 10);
            if (this.field_2035.field_1724.method_5715() && this.field_2035.field_1724.method_36608()) {
                class_1309 class_1309Var = this.field_2035.field_1692;
                if (class_1309Var instanceof class_1309) {
                    class_1309 living = class_1309Var;
                    if (living.method_5864().method_20210(BWTags.HAS_BLOOD)) {
                        drawBlood(context, living, (int) ((context.method_51421() / 2.0f) + 12.0f), (int) ((context.method_51443() / 2.0f) + 9.0f), 5);
                    }
                }
            }
        }
    }

    @ModifyArg(method = {"renderStatusBars"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/DrawContext;drawTexture(Lnet/minecraft/util/Identifier;IIIIII)V", ordinal = 3))
    private class_2960 bsm$vampireHideFood0(class_2960 value) {
        if (hidden) {
            return EMPTY_TEXTURE;
        }
        return value;
    }

    @ModifyArg(method = {"renderStatusBars"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/DrawContext;drawTexture(Lnet/minecraft/util/Identifier;IIIIII)V", ordinal = 4))
    private class_2960 bsm$vampireHideFood1(class_2960 value) {
        if (hidden) {
            return EMPTY_TEXTURE;
        }
        return value;
    }

    @ModifyArg(method = {"renderStatusBars"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/DrawContext;drawTexture(Lnet/minecraft/util/Identifier;IIIIII)V", ordinal = 5))
    private class_2960 bsm$vampireHideFood2(class_2960 value) {
        if (hidden) {
            return EMPTY_TEXTURE;
        }
        return value;
    }

    @Inject(method = {"renderStatusBars"}, at = {@At(value = "INVOKE", target = "Lnet/minecraft/client/MinecraftClient;getProfiler()Lnet/minecraft/util/profiler/Profiler;", ordinal = 3, shift = At.Shift.BEFORE)})
    private void bsm$vampireShowHunger(class_332 context, CallbackInfo ci2) {
        hidden = false;
    }

    @Unique
    private static void drawBlood(class_332 context, class_1309 living, int xPos, int yPos, int droplets) {
        int i4;
        int v2 = living.method_6059(class_1294.field_5903) ? 9 : 0;
        float blood = (BWComponents.BLOOD_COMPONENT.get(living).getBlood() / 100.0f) * droplets;
        int full = (int) blood;
        for (int i10 = 0; i10 < full; i10++) {
            context.method_25302(BEWITCHMENT_GUI_ICONS_TEXTURE, xPos - (i10 * 8), yPos, 39, v2, 9, 9);
        }
        if (full < droplets) {
            float remaining = blood - full;
            class_2960 class_2960Var = BEWITCHMENT_GUI_ICONS_TEXTURE;
            int i11 = xPos - (full * 8);
            if (remaining > 0.8333333f) {
                i4 = 48;
            } else if (remaining > 0.6666667f) {
                i4 = 57;
            } else if (remaining > 0.5f) {
                i4 = 66;
            } else if (remaining > 0.33333334f) {
                i4 = 75;
            } else if (remaining > 0.16666667f) {
                i4 = 84;
            } else {
                i4 = remaining > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? 93 : 102;
            }
            context.method_25302(class_2960Var, i11, yPos, i4, v2, 9, 9);
        }
        for (int i12 = full + 1; i12 < droplets; i12++) {
            context.method_25302(BEWITCHMENT_GUI_ICONS_TEXTURE, xPos - (i12 * 8), yPos, 102, v2, 9, 9);
        }
    }
}
