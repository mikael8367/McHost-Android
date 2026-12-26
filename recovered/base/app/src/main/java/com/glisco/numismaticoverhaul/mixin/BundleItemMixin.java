package com.glisco.numismaticoverhaul.mixin;

import com.glisco.numismaticoverhaul.item.CoinItem;
import net.minecraft.class_1657;
import net.minecraft.class_1735;
import net.minecraft.class_1799;
import net.minecraft.class_5536;
import net.minecraft.class_5537;
import net.minecraft.class_5630;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/mixin/BundleItemMixin.class */
@Mixin({class_5537.class})
public class BundleItemMixin {
    @Inject(method = {"onClicked"}, at = {@At("HEAD")}, cancellable = true)
    private void noCoinsInBundle(class_1799 stack, class_1799 otherStack, class_1735 slot, class_5536 clickType, class_1657 player, class_5630 cursorStackReference, CallbackInfoReturnable<Boolean> cir) {
        if (otherStack.method_7909() instanceof CoinItem) {
            cir.setReturnValue(false);
        }
    }

    @Inject(method = {"onStackClicked"}, at = {@At("HEAD")}, cancellable = true)
    private void noCoinsInBundle(class_1799 stack, class_1735 slot, class_5536 clickType, class_1657 player, CallbackInfoReturnable<Boolean> cir) {
        if (slot.method_7677().method_7909() instanceof CoinItem) {
            cir.setReturnValue(false);
        }
    }
}
