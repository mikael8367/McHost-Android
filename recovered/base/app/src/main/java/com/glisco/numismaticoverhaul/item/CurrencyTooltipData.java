package com.glisco.numismaticoverhaul.item;

import com.glisco.numismaticoverhaul.currency.CurrencyResolver;
import net.minecraft.class_5632;

/* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/item/CurrencyTooltipData.class */
public final class CurrencyTooltipData implements class_5632 {
    private final long[] value;
    private final long[] original;

    public CurrencyTooltipData(long[] value, long[] original) {
        this.value = value;
        this.original = original;
    }

    public CurrencyTooltipData(long value, long original) {
        this.value = CurrencyResolver.splitValues(value);
        if (original == -1) {
            this.original = new long[]{-1};
        } else {
            this.original = CurrencyResolver.splitValues(original);
        }
    }

    public long[] original() {
        return this.original;
    }

    public long[] value() {
        return this.value;
    }
}
