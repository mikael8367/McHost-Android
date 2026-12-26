package com.glisco.numismaticoverhaul.villagers.json.adapters;

import com.glisco.numismaticoverhaul.currency.CurrencyHelper;
import com.glisco.numismaticoverhaul.villagers.json.TradeJsonAdapter;
import com.google.gson.JsonObject;
import java.util.List;
import java.util.stream.Collectors;
import net.minecraft.class_1297;
import net.minecraft.class_1772;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1887;
import net.minecraft.class_1889;
import net.minecraft.class_1914;
import net.minecraft.class_3532;
import net.minecraft.class_3853;
import net.minecraft.class_5819;
import net.minecraft.class_7923;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/villagers/json/adapters/SellSingleEnchantmentAdapter.class */
public class SellSingleEnchantmentAdapter extends TradeJsonAdapter {
    @Override // com.glisco.numismaticoverhaul.villagers.json.TradeJsonAdapter
    @NotNull
    public class_3853.class_1652 deserialize(JsonObject json) {
        loadDefaultStats(json, false);
        return new Factory(this.max_uses, this.villager_experience, this.price_multiplier);
    }

    /* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/villagers/json/adapters/SellSingleEnchantmentAdapter$Factory.class */
    private static class Factory implements class_3853.class_1652 {
        private final int experience;
        private final int maxUses;
        private final float multiplier;

        public Factory(int maxUses, int experience, float multiplier) {
            this.experience = experience;
            this.maxUses = maxUses;
            this.multiplier = multiplier;
        }

        public class_1914 method_7246(class_1297 entity, class_5819 random) {
            List<class_1887> list = (List) class_7923.field_41176.method_10220().filter((v0) -> {
                return v0.method_25949();
            }).collect(Collectors.toList());
            class_1887 enchantment = list.get(random.method_43048(list.size()));
            int enchantmentLevel = class_3532.method_15395(random, enchantment.method_8187(), enchantment.method_8183());
            class_1799 itemStack = class_1772.method_7808(new class_1889(enchantment, enchantmentLevel));
            int cost = (100 * (10 / enchantment.method_8186().method_8197())) + ((random.method_43048(50) + enchantmentLevel) * enchantmentLevel * enchantmentLevel * (10 / enchantment.method_8186().method_8197()));
            if (enchantment.method_8193()) {
                cost *= 2;
            }
            return new class_1914(CurrencyHelper.getClosest(cost), new class_1799(class_1802.field_8529), itemStack, this.maxUses, this.experience, this.multiplier);
        }
    }
}
