package com.glisco.numismaticoverhaul.villagers.json.adapters;

import com.glisco.numismaticoverhaul.currency.CurrencyHelper;
import com.glisco.numismaticoverhaul.villagers.exceptions.DeserializationException;
import com.glisco.numismaticoverhaul.villagers.json.TradeJsonAdapter;
import com.google.gson.JsonObject;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import net.minecraft.class_1291;
import net.minecraft.class_1297;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1830;
import net.minecraft.class_1914;
import net.minecraft.class_2960;
import net.minecraft.class_3518;
import net.minecraft.class_3853;
import net.minecraft.class_5819;
import net.minecraft.class_7923;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/villagers/json/adapters/SellSusStewAdapter.class */
public class SellSusStewAdapter extends TradeJsonAdapter {
    @Override // com.glisco.numismaticoverhaul.villagers.json.TradeJsonAdapter
    @NotNull
    public class_3853.class_1652 deserialize(JsonObject json) {
        loadDefaultStats(json, true);
        int price = json.get(InAppPurchaseMetaData.KEY_PRICE).getAsInt();
        int duration = class_3518.method_15282(json, "duration", 100);
        class_2960 effectId = new class_2960(class_3518.method_15265(json, "effect_id"));
        class_1291 effect = (class_1291) class_7923.field_41174.method_17966(effectId).orElseThrow(() -> {
            return new DeserializationException("Unknown status effect '" + effectId + "'");
        });
        return new Factory(effect, price, duration, this.villager_experience, this.price_multiplier, this.max_uses);
    }

    /* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/villagers/json/adapters/SellSusStewAdapter$Factory.class */
    static class Factory implements class_3853.class_1652 {
        private final class_1291 effect;
        private final int price;
        private final int duration;
        private final int experience;
        private final int maxUses;
        private final float multiplier;

        public Factory(class_1291 effect, int price, int duration, int experience, float multiplier, int maxUses) {
            this.effect = effect;
            this.price = price;
            this.duration = duration;
            this.experience = experience;
            this.multiplier = multiplier;
            this.maxUses = maxUses;
        }

        @Nullable
        public class_1914 method_7246(class_1297 entity, class_5819 random) {
            class_1799 susStew = new class_1799(class_1802.field_8766, 1);
            class_1830.method_8021(susStew, this.effect, this.duration);
            return new class_1914(CurrencyHelper.getClosest(this.price), susStew, this.maxUses, this.experience, this.multiplier);
        }
    }
}
