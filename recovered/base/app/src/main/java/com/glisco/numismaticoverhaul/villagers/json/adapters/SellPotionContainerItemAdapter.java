package com.glisco.numismaticoverhaul.villagers.json.adapters;

import com.glisco.numismaticoverhaul.currency.CurrencyHelper;
import com.glisco.numismaticoverhaul.villagers.json.TradeJsonAdapter;
import com.glisco.numismaticoverhaul.villagers.json.VillagerJsonHelper;
import com.google.gson.JsonObject;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import java.util.List;
import net.minecraft.class_1297;
import net.minecraft.class_1799;
import net.minecraft.class_1842;
import net.minecraft.class_1844;
import net.minecraft.class_1845;
import net.minecraft.class_1914;
import net.minecraft.class_3853;
import net.minecraft.class_5819;
import net.minecraft.class_7923;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/villagers/json/adapters/SellPotionContainerItemAdapter.class */
public class SellPotionContainerItemAdapter extends TradeJsonAdapter {
    @Override // com.glisco.numismaticoverhaul.villagers.json.TradeJsonAdapter
    @NotNull
    public class_3853.class_1652 deserialize(JsonObject json) {
        loadDefaultStats(json, true);
        VillagerJsonHelper.assertJsonObject(json, "container_item");
        VillagerJsonHelper.assertJsonObject(json, "buy_item");
        int price = json.get(InAppPurchaseMetaData.KEY_PRICE).getAsInt();
        class_1799 container_item = VillagerJsonHelper.getItemStackFromJson(json.get("container_item").getAsJsonObject());
        class_1799 buy_item = VillagerJsonHelper.getItemStackFromJson(json.get("buy_item").getAsJsonObject());
        return new Factory(container_item, buy_item, price, this.max_uses, this.villager_experience, this.price_multiplier);
    }

    /* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/villagers/json/adapters/SellPotionContainerItemAdapter$Factory.class */
    private static class Factory implements class_3853.class_1652 {
        private final class_1799 containerItem;
        private final class_1799 buyItem;
        private final int price;
        private final int maxUses;
        private final int experience;
        private final float priceMultiplier;

        public Factory(class_1799 containerItem, class_1799 buyItem, int price, int maxUses, int experience, float priceMultiplier) {
            this.containerItem = containerItem;
            this.buyItem = buyItem;
            this.price = price;
            this.maxUses = maxUses;
            this.experience = experience;
            this.priceMultiplier = priceMultiplier;
        }

        public class_1914 method_7246(class_1297 entity, class_5819 random) {
            List<class_1842> list = class_7923.field_41179.method_10220().filter(potion -> {
                return !potion.method_8049().isEmpty() && class_1845.method_20361(potion);
            }).toList();
            class_1842 potion2 = list.get(random.method_43048(list.size()));
            class_1799 itemStack2 = class_1844.method_8061(this.containerItem.method_7972(), potion2);
            return new class_1914(CurrencyHelper.getClosest(this.price), this.buyItem, itemStack2, this.maxUses, this.experience, this.priceMultiplier);
        }
    }
}
