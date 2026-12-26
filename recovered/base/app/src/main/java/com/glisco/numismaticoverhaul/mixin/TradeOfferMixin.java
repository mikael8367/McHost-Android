package com.glisco.numismaticoverhaul.mixin;

import com.glisco.numismaticoverhaul.currency.CurrencyHelper;
import com.glisco.numismaticoverhaul.item.CurrencyItem;
import com.glisco.numismaticoverhaul.villagers.data.NumismaticTradeOfferExtensions;
import java.util.Collections;
import net.minecraft.class_1799;
import net.minecraft.class_1914;
import net.minecraft.class_2487;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

/* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/mixin/TradeOfferMixin.class */
@Mixin({class_1914.class})
public class TradeOfferMixin implements NumismaticTradeOfferExtensions {

    @Shadow
    @Final
    private class_1799 field_9146;
    private int numismatic$reputation = 0;

    @Override // com.glisco.numismaticoverhaul.villagers.data.NumismaticTradeOfferExtensions
    public void numismatic$setReputation(int reputation) {
        this.numismatic$reputation = reputation;
    }

    @Override // com.glisco.numismaticoverhaul.villagers.data.NumismaticTradeOfferExtensions
    public int numismatic$getReputation() {
        return this.numismatic$reputation;
    }

    @Inject(method = {"toNbt"}, at = {@At("RETURN")}, locals = LocalCapture.CAPTURE_FAILHARD)
    private void saveReputation(CallbackInfoReturnable<class_2487> cir, class_2487 nbt) {
        nbt.method_10569("Reputation", this.numismatic$reputation);
    }

    @Inject(method = {"<init>(Lnet/minecraft/nbt/NbtCompound;)V"}, at = {@At("RETURN")})
    private void loadReputation(class_2487 nbt, CallbackInfo ci2) {
        this.numismatic$reputation = nbt.method_10550("Reputation");
    }

    @Inject(method = {"getAdjustedFirstBuyItem"}, at = {@At("HEAD")}, cancellable = true)
    private void adjustFirstStack(CallbackInfoReturnable<class_1799> cir) {
        long jMax;
        if (this.numismatic$reputation == -69420) {
            return;
        }
        CurrencyItem currencyItemMethod_7909 = this.field_9146.method_7909();
        if (currencyItemMethod_7909 instanceof CurrencyItem) {
            CurrencyItem currencyItem = currencyItemMethod_7909;
            long originalValue = currencyItem.getValue(this.field_9146);
            if (this.numismatic$reputation < 0) {
                jMax = (long) (originalValue + (((double) Math.abs(this.numismatic$reputation)) * Math.abs(originalValue) * 0.02d));
            } else {
                jMax = (long) Math.max(1.0f, originalValue - (Math.abs(originalValue) * (this.numismatic$reputation / (this.numismatic$reputation + 100.0f))));
            }
            long adjustedValue = jMax;
            class_1799 roundedStack = CurrencyHelper.getClosest(Math.min(adjustedValue, 990000L));
            if (originalValue != CurrencyHelper.getValue(Collections.singletonList(roundedStack)) && !roundedStack.method_31574(this.field_9146.method_7909())) {
                CurrencyItem.setOriginalValue(roundedStack, originalValue);
            }
            cir.setReturnValue(roundedStack);
        }
    }
}
