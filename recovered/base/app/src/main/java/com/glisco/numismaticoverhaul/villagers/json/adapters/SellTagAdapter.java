package com.glisco.numismaticoverhaul.villagers.json.adapters;

import com.glisco.numismaticoverhaul.NumismaticOverhaul;
import com.glisco.numismaticoverhaul.currency.Currency;
import com.glisco.numismaticoverhaul.currency.CurrencyHelper;
import com.glisco.numismaticoverhaul.villagers.json.TradeJsonAdapter;
import com.glisco.numismaticoverhaul.villagers.json.VillagerJsonHelper;
import com.google.gson.JsonObject;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import io.wispforest.owo.ops.TextOps;
import net.minecraft.class_124;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1914;
import net.minecraft.class_1935;
import net.minecraft.class_2960;
import net.minecraft.class_3518;
import net.minecraft.class_3853;
import net.minecraft.class_5819;
import net.minecraft.class_6862;
import net.minecraft.class_6885;
import net.minecraft.class_7923;
import net.minecraft.class_7924;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/villagers/json/adapters/SellTagAdapter.class */
public class SellTagAdapter extends TradeJsonAdapter {
    @Override // com.glisco.numismaticoverhaul.villagers.json.TradeJsonAdapter
    @NotNull
    public class_3853.class_1652 deserialize(JsonObject json) {
        loadDefaultStats(json, true);
        VillagerJsonHelper.assertJsonObject(json, "sell");
        JsonObject sellObject = class_3518.method_15296(json, "sell");
        class_2960 tag = new class_2960(class_3518.method_15265(sellObject, "tag"));
        int count = class_3518.method_15282(sellObject, "count", 1);
        int price = json.get(InAppPurchaseMetaData.KEY_PRICE).getAsInt();
        return new Factory(tag, count, price, this.max_uses, this.villager_experience, this.price_multiplier);
    }

    /* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/villagers/json/adapters/SellTagAdapter$Factory.class */
    private static class Factory implements class_3853.class_1652 {
        private final class_2960 sellTag;
        private final int count;
        private final int maxUses;
        private final int experience;
        private final int price;
        private final float multiplier;

        public Factory(class_2960 sellTag, int count, int price, int maxUses, int experience, float multiplier) {
            this.sellTag = sellTag;
            this.count = count;
            this.maxUses = maxUses;
            this.experience = experience;
            this.price = price;
            this.multiplier = multiplier;
        }

        public class_1914 method_7246(class_1297 entity, class_5819 random) {
            class_6885.class_6888<class_1792> entries = (class_6885.class_6888) class_7923.field_41178.method_40266(class_6862.method_40092(class_7924.field_41197, this.sellTag)).orElse(null);
            if (entries == null) {
                NumismaticOverhaul.LOGGER.warn("Could not generate trade for tag '" + this.sellTag + "', as it does not exist");
                class_1657 player = entity.method_37908().method_18460(entity, 15.0d);
                if (player != null) {
                    player.method_7353(TextOps.withColor("numismatic §> there has been a problem generating trades, check the log for details", new int[]{Currency.GOLD.getNameColor(), TextOps.color(class_124.field_1080)}), false);
                    return null;
                }
                return null;
            }
            class_1799 sellStack = new class_1799((class_1935) entries.method_40240(random.method_43048(entries.method_40247())).comp_349(), this.count);
            return new class_1914(CurrencyHelper.getClosest(this.price), sellStack, this.maxUses, this.experience, this.multiplier);
        }
    }
}
