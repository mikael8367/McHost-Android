package com.glisco.numismaticoverhaul.villagers.exceptions;

import com.glisco.numismaticoverhaul.villagers.json.VillagerJsonHelper;
import com.google.gson.JsonObject;

/* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/villagers/exceptions/DeserializationContext.class */
public class DeserializationContext {
    private static String file_cache;
    private static String profession_cache;
    private static int level_cache;
    private static JsonObject trade_cache;
    public final String file = file_cache;
    public final String profession = profession_cache;
    public final JsonObject trade = (JsonObject) VillagerJsonHelper.deepCopy(trade_cache, JsonObject.class);
    public final int level = level_cache;

    static {
        clear();
    }

    private DeserializationContext() {
    }

    public static DeserializationContext getCurrentState() {
        return new DeserializationContext();
    }

    public static void clear() {
        file_cache = "none";
        profession_cache = "none";
        trade_cache = null;
        level_cache = -1;
    }

    public static void setFile(String file) {
        file_cache = file;
    }

    public static void setProfession(String profession) {
        profession_cache = profession;
    }

    public static void setLevel(int level) {
        level_cache = level;
    }

    public static void setTrade(JsonObject trade) {
        trade_cache = trade;
    }
}
