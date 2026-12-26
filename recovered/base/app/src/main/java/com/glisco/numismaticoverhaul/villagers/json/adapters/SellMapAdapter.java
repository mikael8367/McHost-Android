package com.glisco.numismaticoverhaul.villagers.json.adapters;

import com.glisco.numismaticoverhaul.NumismaticOverhaul;
import com.glisco.numismaticoverhaul.currency.CurrencyHelper;
import com.glisco.numismaticoverhaul.villagers.json.TradeJsonAdapter;
import com.glisco.numismaticoverhaul.villagers.json.VillagerJsonHelper;
import com.google.gson.JsonObject;
import com.mojang.datafixers.util.Pair;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import io.wispforest.owo.util.RegistryAccess;
import java.util.Locale;
import net.minecraft.class_1297;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1806;
import net.minecraft.class_1914;
import net.minecraft.class_20;
import net.minecraft.class_22;
import net.minecraft.class_2338;
import net.minecraft.class_2378;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_3195;
import net.minecraft.class_3218;
import net.minecraft.class_3518;
import net.minecraft.class_3853;
import net.minecraft.class_5321;
import net.minecraft.class_5819;
import net.minecraft.class_6880;
import net.minecraft.class_6885;
import net.minecraft.class_7058;
import net.minecraft.class_7924;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/villagers/json/adapters/SellMapAdapter.class */
public class SellMapAdapter extends TradeJsonAdapter {
    @Override // com.glisco.numismaticoverhaul.villagers.json.TradeJsonAdapter
    @NotNull
    public class_3853.class_1652 deserialize(JsonObject json) {
        loadDefaultStats(json, true);
        VillagerJsonHelper.assertString(json, "structure");
        int price = json.get(InAppPurchaseMetaData.KEY_PRICE).getAsInt();
        class_2960 structure = new class_2960(class_3518.method_15265(json, "structure"));
        return new Factory(price, structure, this.max_uses, this.villager_experience, this.price_multiplier);
    }

    /* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/villagers/json/adapters/SellMapAdapter$Factory.class */
    private static class Factory implements class_3853.class_1652 {
        private final int price;
        private final class_2960 structureId;
        private final int maxUses;
        private final int experience;
        private final float multiplier;

        public Factory(int price, class_2960 feature, int maxUses, int experience, float multiplier) {
            this.price = price;
            this.structureId = feature;
            this.maxUses = maxUses;
            this.experience = experience;
            this.multiplier = multiplier;
        }

        @Nullable
        public class_1914 method_7246(class_1297 entity, class_5819 random) {
            class_3218 class_3218VarMethod_37908 = entity.method_37908();
            if (!(class_3218VarMethod_37908 instanceof class_3218)) {
                return null;
            }
            class_3218 serverWorld = class_3218VarMethod_37908;
            class_2378<class_3195> registry = serverWorld.method_30349().method_30530(class_7924.field_41246);
            class_6880<class_3195> feature = RegistryAccess.getEntry(registry, this.structureId);
            if (feature == null || feature.method_40230().isEmpty()) {
                NumismaticOverhaul.LOGGER.error("Tried to create map to invalid structure " + this.structureId);
                return null;
            }
            Pair<class_2338, class_6880<class_3195>> result = serverWorld.method_14178().method_12129().method_12103(serverWorld, class_6885.method_40246(new class_6880[]{feature}), entity.method_24515(), 1500, true);
            if (result == null) {
                return null;
            }
            class_2338 blockPos = (class_2338) result.getFirst();
            class_20.class_21 iconType = class_20.class_21.field_84;
            if (feature.method_40226(class_7058.field_37179.method_29177())) {
                iconType = class_20.class_21.field_98;
            }
            if (feature.method_40226(class_7058.field_37171.method_29177())) {
                iconType = class_20.class_21.field_88;
            }
            if (feature.method_40226(class_7058.field_37168.method_29177())) {
                iconType = class_20.class_21.field_85;
            }
            class_1799 itemStack = class_1806.method_8005(serverWorld, blockPos.method_10263(), blockPos.method_10260(), (byte) 2, true, true);
            class_1806.method_8002(serverWorld, itemStack);
            class_22.method_110(itemStack, blockPos, "+", iconType);
            itemStack.method_7977(class_2561.method_43471("filled_map." + ((class_5321) feature.method_40230().get()).method_29177().method_12832().toLowerCase(Locale.ROOT)));
            return new class_1914(CurrencyHelper.getClosest(this.price), new class_1799(class_1802.field_8895), itemStack, this.maxUses, this.experience, this.multiplier);
        }
    }
}
