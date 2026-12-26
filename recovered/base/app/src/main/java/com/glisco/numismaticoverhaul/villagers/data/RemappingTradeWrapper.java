package com.glisco.numismaticoverhaul.villagers.data;

import com.glisco.numismaticoverhaul.currency.CurrencyHelper;
import net.minecraft.class_1297;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1914;
import net.minecraft.class_3853;
import net.minecraft.class_5819;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/villagers/data/RemappingTradeWrapper.class */
public class RemappingTradeWrapper implements class_3853.class_1652 {
    private final class_3853.class_1652 delegate;

    private RemappingTradeWrapper(class_3853.class_1652 delegate) {
        this.delegate = delegate;
    }

    public static RemappingTradeWrapper wrap(class_3853.class_1652 delegate) {
        return new RemappingTradeWrapper(delegate);
    }

    @Nullable
    public class_1914 method_7246(class_1297 entity, class_5819 random) {
        class_1914 tempOffer = this.delegate.method_7246(entity, random);
        if (tempOffer == null) {
            return null;
        }
        class_1799 firstBuyRemapped = remap(tempOffer.method_8246());
        class_1799 secondBuyRemapped = remap(tempOffer.method_8247());
        class_1799 sellRemapped = remap(tempOffer.method_8250());
        return new class_1914(firstBuyRemapped, secondBuyRemapped, sellRemapped, tempOffer.method_8249(), tempOffer.method_8248(), tempOffer.method_19279(), tempOffer.method_19278(), tempOffer.method_21725());
    }

    private static class_1799 remap(class_1799 stack) {
        if (stack.method_7909() != class_1802.field_8687) {
            return stack;
        }
        int moneyWorth = stack.method_7947() * 125;
        return CurrencyHelper.getClosest(moneyWorth);
    }
}
