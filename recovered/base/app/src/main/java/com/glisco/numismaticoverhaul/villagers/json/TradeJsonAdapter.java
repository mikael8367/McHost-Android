package com.glisco.numismaticoverhaul.villagers.json;

import com.glisco.numismaticoverhaul.villagers.exceptions.DeserializationException;
import com.google.gson.JsonObject;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import net.minecraft.class_3853;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/villagers/json/TradeJsonAdapter.class */
public abstract class TradeJsonAdapter {
    protected int max_uses;
    protected int villager_experience;
    protected float price_multiplier;

    @NotNull
    public abstract class_3853.class_1652 deserialize(JsonObject jsonObject);

    protected void loadDefaultStats(JsonObject jsonObject, boolean verifyPrice) {
        this.max_uses = VillagerJsonHelper.int_getOrDefault(jsonObject, "max_uses", 12);
        this.villager_experience = VillagerJsonHelper.int_getOrDefault(jsonObject, "villager_experience", 5);
        this.price_multiplier = VillagerJsonHelper.float_getOrDefault(jsonObject, "price_multiplier", 0.05f);
        if (verifyPrice) {
            if (!jsonObject.has(InAppPurchaseMetaData.KEY_PRICE)) {
                throw new DeserializationException("Missing price");
            }
            VillagerJsonHelper.assertInt(jsonObject, InAppPurchaseMetaData.KEY_PRICE);
            if (jsonObject.get(InAppPurchaseMetaData.KEY_PRICE).getAsInt() == 0) {
                throw new DeserializationException("Price must not be zero");
            }
        }
    }
}
