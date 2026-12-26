package com.glisco.numismaticoverhaul.mixin;

import com.glisco.numismaticoverhaul.item.CurrencyItem;
import net.minecraft.class_1799;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_437;
import net.minecraft.class_492;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/mixin/MerchantScreenMixin.class */
@Mixin({class_492.class})
public abstract class MerchantScreenMixin extends class_437 {
    private class_1799 numismatic$adjustedFirstBuyItem;
    private class_1799 numismatic$originalFirstBuyItem;

    private MerchantScreenMixin(class_2561 title) {
        super(title);
    }

    @Inject(method = {"renderFirstBuyItem"}, at = {@At("HEAD")})
    private void captureFirstBuyItem(class_332 context, class_1799 adjustedFirstBuyItem, class_1799 originalFirstBuyItem, int x3, int y2, CallbackInfo ci2) {
        this.numismatic$originalFirstBuyItem = originalFirstBuyItem;
        this.numismatic$adjustedFirstBuyItem = adjustedFirstBuyItem;
    }

    @ModifyVariable(method = {"renderFirstBuyItem"}, at = @At("HEAD"), argsOnly = true, ordinal = 1)
    private class_1799 dontShowBagDiscount(class_1799 original) {
        CurrencyItem currencyItemMethod_7909 = this.numismatic$adjustedFirstBuyItem.method_7909();
        if (currencyItemMethod_7909 instanceof CurrencyItem) {
            CurrencyItem adjustable = currencyItemMethod_7909;
            if (adjustable.wasAdjusted(this.numismatic$originalFirstBuyItem)) {
                class_1799 copy = this.numismatic$adjustedFirstBuyItem;
                this.numismatic$adjustedFirstBuyItem = null;
                return copy;
            }
        }
        this.numismatic$adjustedFirstBuyItem = null;
        return original;
    }
}
