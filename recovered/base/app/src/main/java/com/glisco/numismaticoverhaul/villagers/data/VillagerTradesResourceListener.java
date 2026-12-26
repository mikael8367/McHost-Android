package com.glisco.numismaticoverhaul.villagers.data;

import com.glisco.numismaticoverhaul.NumismaticOverhaul;
import com.glisco.numismaticoverhaul.villagers.json.VillagerTradesHandler;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import java.util.HashMap;
import java.util.Map;
import net.fabricmc.fabric.api.resource.IdentifiableResourceReloadListener;
import net.minecraft.class_2960;
import net.minecraft.class_3300;
import net.minecraft.class_3545;
import net.minecraft.class_3695;
import net.minecraft.class_3852;
import net.minecraft.class_3853;
import net.minecraft.class_4309;

/* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/villagers/data/VillagerTradesResourceListener.class */
public class VillagerTradesResourceListener extends class_4309 implements IdentifiableResourceReloadListener {
    protected /* bridge */ /* synthetic */ Object method_18789(class_3300 class_3300Var, class_3695 class_3695Var) {
        return super.method_20731(class_3300Var, class_3695Var);
    }

    public VillagerTradesResourceListener() {
        super(new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().setLenient().create(), "villager_trades");
    }

    public class_2960 getFabricId() {
        return NumismaticOverhaul.id("villager_data_loader");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: apply, reason: merged with bridge method [inline-methods] */
    public void method_18788(Map<class_2960, JsonElement> loader, class_3300 manager, class_3695 profiler) {
        if (NumismaticOverhaul.CONFIG.enableVillagerTrading()) {
            NumismaticVillagerTradesRegistry.clearRegistries();
            loader.forEach((identifier, jsonElement) -> {
                if (jsonElement.isJsonObject()) {
                    JsonObject root = jsonElement.getAsJsonObject();
                    VillagerTradesHandler.loadProfession(identifier, root);
                }
            });
            NumismaticVillagerTradesRegistry.wrapModVillagers();
            class_3545<HashMap<class_3852, Int2ObjectOpenHashMap<class_3853.class_1652[]>>, Int2ObjectOpenHashMap<class_3853.class_1652[]>> registry = NumismaticVillagerTradesRegistry.getRegistryForLoading();
            class_3853.field_17067.putAll((Map) registry.method_15442());
            if (!((Int2ObjectOpenHashMap) registry.method_15441()).isEmpty()) {
                class_3853.field_17724.clear();
                class_3853.field_17724.putAll((Map) registry.method_15441());
            }
        }
    }
}
