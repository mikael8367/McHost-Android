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

/* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/villagers/json/adapters/DimensionAwareSellStackAdapter.class */
public class DimensionAwareSellStackAdapter extends TradeJsonAdapter {
    @Override // com.glisco.numismaticoverhaul.villagers.json.TradeJsonAdapter
    @NotNull
    public class_3853.class_1652 deserialize(JsonObject json) {
        loadDefaultStats(json, true);
        VillagerJsonHelper.assertJsonObject(json, "sell");
        VillagerJsonHelper.assertString(json, "dimension");
        class_1799 sell = VillagerJsonHelper.getItemStackFromJson(json.get("sell").getAsJsonObject());
        String dimension = json.get("dimension").getAsString();
        int price = json.get(InAppPurchaseMetaData.KEY_PRICE).getAsInt();
        return new Factory(sell, price, dimension, this.max_uses, this.villager_experience, this.price_multiplier);
    }

    /* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/villagers/json/adapters/DimensionAwareSellStackAdapter$Factory.class */
    private static class Factory implements class_3853.class_1652 {
        private final class_1799 sell;
        private final int maxUses;
        private final int experience;
        private final int price;
        private final float multiplier;
        private final String targetDimensionId;

        public Factory(class_1799 sell, int price, String targetDimensionId, int maxUses, int experience, float multiplier) {
            this.sell = sell;
            this.maxUses = maxUses;
            this.experience = experience;
            this.price = price;
            this.multiplier = multiplier;
            this.targetDimensionId = targetDimensionId;
        }

        public class_1914 method_7246(class_1297 entity, class_5819 random) {
            if (entity.method_37908().method_27983().method_29177().toString().equals(this.targetDimensionId)) {
                return new class_1914(CurrencyHelper.getClosest(this.price), this.sell, this.maxUses, this.experience, this.multiplier);
            }
            return null;
        }
    }
}
