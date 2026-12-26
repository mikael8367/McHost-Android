package com.glisco.numismaticoverhaul.villagers.json;

import com.glisco.numismaticoverhaul.NumismaticOverhaul;
import com.glisco.numismaticoverhaul.villagers.data.NumismaticVillagerTradesRegistry;
import com.glisco.numismaticoverhaul.villagers.exceptions.DeserializationContext;
import com.glisco.numismaticoverhaul.villagers.exceptions.DeserializationException;
import com.glisco.numismaticoverhaul.villagers.json.adapters.BuyStackAdapter;
import com.glisco.numismaticoverhaul.villagers.json.adapters.DimensionAwareSellStackAdapter;
import com.glisco.numismaticoverhaul.villagers.json.adapters.EnchantItemAdapter;
import com.glisco.numismaticoverhaul.villagers.json.adapters.ProcessItemAdapter;
import com.glisco.numismaticoverhaul.villagers.json.adapters.SellDyedArmorAdapter;
import com.glisco.numismaticoverhaul.villagers.json.adapters.SellMapAdapter;
import com.glisco.numismaticoverhaul.villagers.json.adapters.SellPotionContainerItemAdapter;
import com.glisco.numismaticoverhaul.villagers.json.adapters.SellSingleEnchantmentAdapter;
import com.glisco.numismaticoverhaul.villagers.json.adapters.SellStackAdapter;
import com.glisco.numismaticoverhaul.villagers.json.adapters.SellSusStewAdapter;
import com.glisco.numismaticoverhaul.villagers.json.adapters.SellTagAdapter;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import net.minecraft.class_2561;
import net.minecraft.class_2568;
import net.minecraft.class_2583;
import net.minecraft.class_2960;
import net.minecraft.class_3222;
import net.minecraft.class_3852;
import net.minecraft.class_3853;
import net.minecraft.class_5250;
import net.minecraft.class_7923;
import net.minecraft.server.MinecraftServer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/villagers/json/VillagerTradesHandler.class */
public class VillagerTradesHandler {
    public static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    public static final Map<String, Integer> professionKeys = new HashMap();
    public static final Map<class_2960, TradeJsonAdapter> tradeTypesRegistry = new HashMap();
    private static final List<DeserializationException> EXCEPTIONS_DURING_LOADING = new ArrayList();

    static {
        professionKeys.put("novice", 1);
        professionKeys.put("apprentice", 2);
        professionKeys.put("journeyman", 3);
        professionKeys.put("expert", 4);
        professionKeys.put("master", 5);
    }

    public static void registerDefaultAdapters() {
        tradeTypesRegistry.put(NumismaticOverhaul.id("sell_stack"), new SellStackAdapter());
        tradeTypesRegistry.put(NumismaticOverhaul.id("sell_sus_stew"), new SellSusStewAdapter());
        tradeTypesRegistry.put(NumismaticOverhaul.id("sell_tag"), new SellTagAdapter());
        tradeTypesRegistry.put(NumismaticOverhaul.id("dimension_sell_stack"), new DimensionAwareSellStackAdapter());
        tradeTypesRegistry.put(NumismaticOverhaul.id("sell_map"), new SellMapAdapter());
        tradeTypesRegistry.put(NumismaticOverhaul.id("sell_single_enchantment"), new SellSingleEnchantmentAdapter());
        tradeTypesRegistry.put(NumismaticOverhaul.id("enchant_item"), new EnchantItemAdapter());
        tradeTypesRegistry.put(NumismaticOverhaul.id("process_item"), new ProcessItemAdapter());
        tradeTypesRegistry.put(NumismaticOverhaul.id("sell_dyed_armor"), new SellDyedArmorAdapter());
        tradeTypesRegistry.put(NumismaticOverhaul.id("sell_potion_container"), new SellPotionContainerItemAdapter());
        tradeTypesRegistry.put(NumismaticOverhaul.id("buy_item"), new BuyStackAdapter());
        tradeTypesRegistry.put(NumismaticOverhaul.id("buy_stack"), new BuyStackAdapter());
    }

    public static void loadProfession(class_2960 fileId, JsonObject jsonRoot) {
        DeserializationContext.clear();
        String fileName = "§a" + fileId.method_12836() + "§f:§6" + fileId.method_12832();
        class_2960 professionId = class_2960.method_12829(jsonRoot.get("profession").getAsString());
        DeserializationContext.setFile(fileName);
        DeserializationContext.setProfession(professionId.method_12832());
        try {
            if (professionId.method_12832().equals("wandering_trader")) {
                deserializeTrades(jsonRoot, (v0, v1) -> {
                    NumismaticVillagerTradesRegistry.registerWanderingTraderTrade(v0, v1);
                });
            } else {
                class_3852 profession = (class_3852) class_7923.field_41195.method_17966(professionId).orElseThrow(() -> {
                    return new DeserializationException("Invalid profession");
                });
                deserializeTrades(jsonRoot, (integer, factory) -> {
                    NumismaticVillagerTradesRegistry.registerVillagerTrade(profession, integer.intValue(), factory);
                });
            }
        } catch (DeserializationException e10) {
            addLoadingException(e10);
        }
    }

    private static void deserializeTrades(@NotNull JsonObject jsonRoot, BiConsumer<Integer, class_3853.class_1652> tradeConsumer) {
        if (!jsonRoot.get("trades").isJsonObject()) {
            throw new DeserializationException(jsonRoot.get("trades") + " is not a JsonObject");
        }
        for (Map.Entry<String, JsonElement> entry : jsonRoot.get("trades").getAsJsonObject().entrySet()) {
            int level = professionKeys.get(entry.getKey()).intValue();
            if (!entry.getValue().isJsonArray()) {
                throw new DeserializationException(entry.getValue() + " is not a JsonArray");
            }
            JsonArray<JsonElement> tradesArray = entry.getValue().getAsJsonArray();
            for (JsonElement tradeElement : tradesArray) {
                if (!tradeElement.isJsonObject()) {
                    addLoadingException(new DeserializationException(tradeElement + " is not a JsonObject"));
                } else {
                    JsonObject trade = tradeElement.getAsJsonObject();
                    DeserializationContext.setTrade(trade);
                    DeserializationContext.setLevel(level);
                    if (!trade.has(HandleInvocationsFromAdViewer.KEY_AD_TYPE)) {
                        throw new DeserializationException("Type missing");
                    }
                    TradeJsonAdapter adapter = tradeTypesRegistry.get(class_2960.method_12829(trade.get(HandleInvocationsFromAdViewer.KEY_AD_TYPE).getAsString()));
                    if (adapter == null) {
                        throw new DeserializationException("Unknown trade type " + trade.get(HandleInvocationsFromAdViewer.KEY_AD_TYPE).getAsString());
                    }
                    try {
                        tradeConsumer.accept(Integer.valueOf(level), adapter.deserialize(trade));
                    } catch (DeserializationException e10) {
                        addLoadingException(e10);
                    }
                }
            }
        }
    }

    public static void addLoadingException(DeserializationException e10) {
        EXCEPTIONS_DURING_LOADING.add(e10);
        NumismaticOverhaul.LOGGER.error("");
        NumismaticOverhaul.LOGGER.error(" -- Caught exception during loading trade definitions, full stacktrace commencing -- ");
        NumismaticOverhaul.LOGGER.error("");
        e10.printStackTrace();
    }

    public static void broadcastErrors(MinecraftServer server) {
        broadcastErrors((List<class_3222>) server.method_3760().method_14571());
    }

    public static void broadcastErrors(List<class_3222> players) {
        if (!EXCEPTIONS_DURING_LOADING.isEmpty()) {
            players.forEach(playerEntity -> {
                playerEntity.method_7353(class_2561.method_43470("§cThe following errors have occurred during numismatic-overhaul reload:"), false);
                playerEntity.method_7353(class_2561.method_43473(), false);
                EXCEPTIONS_DURING_LOADING.forEach(e10 -> {
                    class_5250 message = class_2561.method_43470("§7-> " + e10.getMessage() + " §8(hover for more info)");
                    class_5250 hoverText = class_2561.method_43470("");
                    hoverText.method_10852(class_2561.method_43470("File: §7" + e10.getContext().file + "\n\n"));
                    hoverText.method_10852(class_2561.method_43470("Profession: §a" + e10.getContext().profession + "\n"));
                    hoverText.method_10852(class_2561.method_43470("Level: §6" + e10.getContext().level + "\n\n"));
                    hoverText.method_10852(class_2561.method_43470("Problematic trade: \n§7" + GSON.toJson(e10.getContext().trade)));
                    message.method_10862(class_2583.field_24360.method_10949(new class_2568(class_2568.class_5247.field_24342, hoverText)));
                    playerEntity.method_7353(message, false);
                });
            });
            EXCEPTIONS_DURING_LOADING.clear();
        }
    }
}
