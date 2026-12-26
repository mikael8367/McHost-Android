package com.glisco.numismaticoverhaul.villagers.json.adapters;

import com.glisco.numismaticoverhaul.currency.CurrencyHelper;
import com.glisco.numismaticoverhaul.villagers.json.TradeJsonAdapter;
import com.glisco.numismaticoverhaul.villagers.json.VillagerJsonHelper;
import com.google.common.collect.Lists;
import com.google.gson.JsonObject;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import java.util.List;
import net.minecraft.class_1297;
import net.minecraft.class_1767;
import net.minecraft.class_1768;
import net.minecraft.class_1769;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1914;
import net.minecraft.class_3853;
import net.minecraft.class_5819;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/villagers/json/adapters/SellDyedArmorAdapter.class */
public class SellDyedArmorAdapter extends TradeJsonAdapter {
    @Override // com.glisco.numismaticoverhaul.villagers.json.TradeJsonAdapter
    @NotNull
    public class_3853.class_1652 deserialize(JsonObject json) {
        loadDefaultStats(json, true);
        VillagerJsonHelper.assertString(json, "item");
        int price = json.get(InAppPurchaseMetaData.KEY_PRICE).getAsInt();
        class_1792 item = VillagerJsonHelper.getItemFromID(json.get("item").getAsString());
        return new Factory(item, price, this.max_uses, this.villager_experience, this.price_multiplier);
    }

    /* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/villagers/json/adapters/SellDyedArmorAdapter$Factory.class */
    private static class Factory implements class_3853.class_1652 {
        private final class_1792 sell;
        private final int price;
        private final int maxUses;
        private final int experience;
        private final float priceMultiplier;

        public Factory(class_1792 item, int price, int maxUses, int experience, float priceMultiplier) {
            this.sell = item;
            this.price = price;
            this.maxUses = maxUses;
            this.experience = experience;
            this.priceMultiplier = priceMultiplier;
        }

        public class_1914 method_7246(class_1297 entity, class_5819 random) {
            class_1799 itemStack2 = new class_1799(this.sell);
            if (this.sell instanceof class_1768) {
                List<class_1769> list = Lists.newArrayList();
                list.add(getDye(random));
                if (random.method_43057() > 0.7f) {
                    list.add(getDye(random));
                }
                if (random.method_43057() > 0.8f) {
                    list.add(getDye(random));
                }
                itemStack2 = class_1768.method_19261(itemStack2, list);
            }
            return new class_1914(CurrencyHelper.getClosest(this.price), itemStack2, this.maxUses, this.experience, this.priceMultiplier);
        }

        private static class_1769 getDye(class_5819 random) {
            return class_1769.method_7803(class_1767.method_7791(random.method_43048(16)));
        }
    }
}
