package com.glisco.numismaticoverhaul.villagers.json.adapters;

import com.glisco.numismaticoverhaul.currency.CurrencyHelper;
import com.glisco.numismaticoverhaul.villagers.json.TradeJsonAdapter;
import com.glisco.numismaticoverhaul.villagers.json.VillagerJsonHelper;
import com.google.gson.JsonObject;
import java.util.Map;
import net.minecraft.class_1297;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1887;
import net.minecraft.class_1890;
import net.minecraft.class_1914;
import net.minecraft.class_3518;
import net.minecraft.class_3532;
import net.minecraft.class_3853;
import net.minecraft.class_5819;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/villagers/json/adapters/EnchantItemAdapter.class */
public class EnchantItemAdapter extends TradeJsonAdapter {
    @Override // com.glisco.numismaticoverhaul.villagers.json.TradeJsonAdapter
    @NotNull
    public class_3853.class_1652 deserialize(JsonObject json) {
        loadDefaultStats(json, false);
        VillagerJsonHelper.assertInt(json, "level");
        boolean allow_treasure = VillagerJsonHelper.boolean_getOrDefault(json, "allow_treasure", false);
        int level = json.get("level").getAsInt();
        class_1799 item = VillagerJsonHelper.ItemStack_getOrDefault(json, "item", new class_1799(class_1802.field_8529));
        int base_price = class_3518.method_15282(json, "base_price", 200);
        return new Factory(item, this.max_uses, this.villager_experience, level, allow_treasure, this.price_multiplier, base_price);
    }

    /* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/villagers/json/adapters/EnchantItemAdapter$Factory.class */
    private static class Factory implements class_3853.class_1652 {
        private final int experience;
        private final int maxUses;
        private final int level;
        private final boolean allowTreasure;
        private final class_1799 toEnchant;
        private final float multiplier;
        private final int basePrice;

        public Factory(class_1799 item, int maxUses, int experience, int level, boolean allowTreasure, float multiplier, int basePrice) {
            this.experience = experience;
            this.maxUses = maxUses;
            this.level = level;
            this.allowTreasure = allowTreasure;
            this.toEnchant = item;
            this.multiplier = multiplier;
            this.basePrice = basePrice;
        }

        public class_1914 method_7246(class_1297 entity, class_5819 random) {
            class_1799 itemStack = class_1890.method_8233(random, this.toEnchant.method_7972(), this.level, this.allowTreasure);
            int price = this.basePrice;
            for (Map.Entry<class_1887, Integer> entry : class_1890.method_8222(itemStack).entrySet()) {
                price = (int) (price + (price * 0.1f) + (this.basePrice * (entry.getKey().method_8193() ? 2.0f : 1.0f) * entry.getValue().intValue() * class_3532.method_15344(random, 0.8f, 1.2f) * (5.0f / entry.getKey().method_8186().method_8197())));
            }
            return new class_1914(CurrencyHelper.getClosest(price), this.toEnchant, itemStack, this.maxUses, this.experience, this.multiplier);
        }
    }
}
