package com.glisco.numismaticoverhaul.villagers.json.adapters;

import com.glisco.numismaticoverhaul.currency.CurrencyHelper;
import com.glisco.numismaticoverhaul.villagers.json.TradeJsonAdapter;
import com.glisco.numismaticoverhaul.villagers.json.VillagerJsonHelper;
import com.google.gson.JsonObject;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import net.minecraft.class_1297;
import net.minecraft.class_1799;
import net.minecraft.class_1914;
import net.minecraft.class_3853;
import net.minecraft.class_5819;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/villagers/json/adapters/BuyStackAdapter.class */
public class BuyStackAdapter extends TradeJsonAdapter {
    @Override // com.glisco.numismaticoverhaul.villagers.json.TradeJsonAdapter
    @NotNull
    public class_3853.class_1652 deserialize(JsonObject json) {
        loadDefaultStats(json, true);
        VillagerJsonHelper.assertJsonObject(json, "buy");
        int price = json.get(InAppPurchaseMetaData.KEY_PRICE).getAsInt();
        class_1799 buy = VillagerJsonHelper.getItemStackFromJson(json.get("buy").getAsJsonObject());
        return new Factory(buy, price, this.max_uses, this.villager_experience, this.price_multiplier);
    }

    /* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/villagers/json/adapters/BuyStackAdapter$Factory.class */
    private static class Factory implements class_3853.class_1652 {
        private final class_1799 buy;
        private final int price;
        private final int maxUses;
        private final int experience;
        private final float multiplier;

        public Factory(class_1799 buy, int price, int maxUses, int experience, float multiplier) {
            this.buy = buy;
            this.price = price;
            this.maxUses = maxUses;
            this.experience = experience;
            this.multiplier = multiplier;
        }

        public class_1914 method_7246(class_1297 entity, class_5819 random) {
            return new class_1914(this.buy, CurrencyHelper.getClosest(this.price), this.maxUses, this.experience, this.multiplier);
        }
    }
}
