package com.glisco.numismaticoverhaul.mixin;

import com.glisco.numismaticoverhaul.ModComponents;
import com.glisco.numismaticoverhaul.currency.CurrencyComponent;
import com.glisco.numismaticoverhaul.currency.CurrencyHelper;
import com.glisco.numismaticoverhaul.item.CoinItem;
import com.glisco.numismaticoverhaul.item.NumismaticOverhaulItems;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_1728;
import net.minecraft.class_1735;
import net.minecraft.class_1799;
import net.minecraft.class_1915;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/mixin/MerchantScreenHandlerMixin.class */
@Mixin({class_1728.class})
public class MerchantScreenHandlerMixin {

    @Shadow
    @Final
    private class_1915 field_7863;

    @Inject(method = {"autofill"}, at = {@At("TAIL")})
    public void autofillOverride(int slot, class_1799 stack, CallbackInfo ci2) {
        class_1728 handler = (class_1728) this;
        CurrencyComponent playerBalance = (CurrencyComponent) ModComponents.CURRENCY.get(handler.method_7611(3).field_7871.field_7546);
        if (stack.method_7909() instanceof CoinItem) {
            numismatic$autofillWithCoins(slot, stack, handler, playerBalance);
        } else if (stack.method_7909() == NumismaticOverhaulItems.MONEY_BAG) {
            autofillWithMoneyBag(slot, stack, handler, playerBalance);
        }
        if (slot == 1) {
            playerBalance.commitTransactions();
        }
    }

    private static void numismatic$autofillWithCoins(int slot, class_1799 stack, class_1728 handler, CurrencyComponent playerBalance) {
        long requiredCurrency = ((CoinItem) stack.method_7909()).currency.getRawValue(stack.method_7947());
        long presentCurrency = ((CoinItem) stack.method_7909()).currency.getRawValue(handler.method_7611(slot).method_7677().method_7947());
        if (requiredCurrency <= presentCurrency) {
            return;
        }
        long neededCurrency = requiredCurrency - presentCurrency;
        if (neededCurrency > playerBalance.getValue()) {
            return;
        }
        playerBalance.pushTransaction(-neededCurrency);
        ((class_1735) handler.field_7761.get(slot)).method_48931(stack.method_7972());
    }

    private static void autofillWithMoneyBag(int slot, class_1799 stack, class_1728 handler, CurrencyComponent playerBalance) {
        if (class_1799.method_31577(stack, handler.method_7611(slot).method_7677())) {
            return;
        }
        class_1657 player = handler.method_7611(3).field_7871.field_7546;
        long requiredCurrency = NumismaticOverhaulItems.MONEY_BAG.getValue(stack);
        long availableCurrencyInPlayerInventory = CurrencyHelper.getMoneyInInventory(player, false);
        long neededCurrency = requiredCurrency - availableCurrencyInPlayerInventory;
        if (neededCurrency > playerBalance.getValue()) {
            return;
        }
        if (neededCurrency <= 0) {
            CurrencyHelper.deductFromInventory(player, requiredCurrency);
        } else {
            CurrencyHelper.deductFromInventory(player, availableCurrencyInPlayerInventory);
            playerBalance.pushTransaction(-neededCurrency);
        }
        ((class_1735) handler.field_7761.get(slot)).method_48931(stack.method_7972());
    }

    @Inject(method = {"playYesSound"}, at = {@At("HEAD")}, cancellable = true)
    public void checkForEntityOnYes(CallbackInfo ci2) {
        if (!(this.field_7863 instanceof class_1297)) {
            ci2.cancel();
        }
    }
}
