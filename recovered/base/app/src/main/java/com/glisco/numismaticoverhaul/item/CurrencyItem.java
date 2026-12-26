package com.glisco.numismaticoverhaul.item;

import io.wispforest.owo.nbt.NbtKey;
import net.minecraft.class_1799;

/* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/item/CurrencyItem.class */
public interface CurrencyItem {
    public static final NbtKey<Long> ORIGINAL_VALUE = new NbtKey<>("OriginalValue", NbtKey.Type.LONG);

    boolean wasAdjusted(class_1799 class_1799Var);

    long getValue(class_1799 class_1799Var);

    long[] getCombinedValue(class_1799 class_1799Var);

    static void setOriginalValue(class_1799 stack, long value) {
        stack.put(ORIGINAL_VALUE, Long.valueOf(value));
    }

    static long getOriginalValue(class_1799 stack) {
        return ((Long) stack.get(ORIGINAL_VALUE)).longValue();
    }

    static boolean hasOriginalValue(class_1799 stack) {
        return stack.has(ORIGINAL_VALUE);
    }
}
