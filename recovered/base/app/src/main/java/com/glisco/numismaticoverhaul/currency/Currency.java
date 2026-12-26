package com.glisco.numismaticoverhaul.currency;

import com.glisco.numismaticoverhaul.item.NumismaticOverhaulItems;
import net.minecraft.class_1792;
import net.minecraft.class_1935;

/* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/currency/Currency.class */
public enum Currency implements class_1935 {
    BRONZE { // from class: com.glisco.numismaticoverhaul.currency.Currency.1
        @Override // com.glisco.numismaticoverhaul.currency.Currency
        public int getNameColor() {
            return 11426620;
        }

        @Override // com.glisco.numismaticoverhaul.currency.Currency
        public long getRawValue(long amount) {
            return amount;
        }

        public class_1792 method_8389() {
            return NumismaticOverhaulItems.BRONZE_COIN;
        }
    },
    SILVER { // from class: com.glisco.numismaticoverhaul.currency.Currency.2
        @Override // com.glisco.numismaticoverhaul.currency.Currency
        public int getNameColor() {
            return 6386036;
        }

        @Override // com.glisco.numismaticoverhaul.currency.Currency
        public long getRawValue(long amount) {
            return amount * 100;
        }

        public class_1792 method_8389() {
            return NumismaticOverhaulItems.SILVER_COIN;
        }
    },
    GOLD { // from class: com.glisco.numismaticoverhaul.currency.Currency.3
        @Override // com.glisco.numismaticoverhaul.currency.Currency
        public int getNameColor() {
            return 12425272;
        }

        @Override // com.glisco.numismaticoverhaul.currency.Currency
        public long getRawValue(long amount) {
            return amount * 10000;
        }

        public class_1792 method_8389() {
            return NumismaticOverhaulItems.GOLD_COIN;
        }
    };

    public abstract int getNameColor();

    public abstract long getRawValue(long j);
}
