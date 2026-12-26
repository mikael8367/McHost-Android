package com.glisco.numismaticoverhaul.villagers.json;

import com.glisco.numismaticoverhaul.villagers.exceptions.DeserializationException;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_2487;
import net.minecraft.class_2522;
import net.minecraft.class_2960;
import net.minecraft.class_7923;

/* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/villagers/json/VillagerJsonHelper.class */
public class VillagerJsonHelper {
    private static final Gson gson = new Gson();

    public static void assertElement(JsonObject object, String key) {
        if (!object.has(key)) {
            throw new DeserializationException("Missing property " + key);
        }
    }

    public static void assertInt(JsonObject object, String key) {
        assertElement(object, key);
        if (!object.get(key).isJsonPrimitive()) {
            throw new DeserializationException("Not an integer " + key);
        }
        if (!object.get(key).getAsJsonPrimitive().isNumber()) {
            throw new DeserializationException("Not an integer " + key);
        }
        try {
            Integer.parseInt(object.get(key).getAsString());
        } catch (NumberFormatException e10) {
            throw new DeserializationException("Not an integer " + key);
        }
    }

    public static void assertString(JsonObject object, String key) {
        assertElement(object, key);
        if (!object.get(key).isJsonPrimitive()) {
            throw new DeserializationException("Not a String " + key);
        }
        if (!object.get(key).getAsJsonPrimitive().isString()) {
            throw new DeserializationException("Not a String " + key);
        }
    }

    public static void assertJsonObject(JsonObject object, String key) {
        assertElement(object, key);
        if (!object.get(key).isJsonObject()) {
            throw new DeserializationException("Not a JsonObject " + key);
        }
    }

    public static int int_getOrDefault(JsonObject object, String key, int defaultValue) {
        return object.has(key) ? object.get(key).getAsInt() : defaultValue;
    }

    public static float float_getOrDefault(JsonObject object, String key, float defaultValue) {
        return object.has(key) ? object.get(key).getAsFloat() : defaultValue;
    }

    public static boolean boolean_getOrDefault(JsonObject object, String key, boolean defaultValue) {
        return object.has(key) ? object.get(key).getAsBoolean() : defaultValue;
    }

    public static class_1799 ItemStack_getOrDefault(JsonObject object, String key, class_1799 defaultValue) {
        return object.has(key) ? getItemStackFromJson(object.get(key).getAsJsonObject()) : defaultValue;
    }

    public static class_1799 getItemStackFromJson(JsonObject json) {
        if (!json.has("item")) {
            throw new DeserializationException("ItemStack missing item ID " + json);
        }
        class_1792 item = getItemFromID(json.get("item").getAsString());
        int count = json.has("count") ? json.get("count").getAsInt() : 1;
        class_1799 stack = new class_1799(item, count);
        if (json.has("tag")) {
            String toParse = json.get("tag").getAsJsonObject().toString();
            class_2487 stackTag = null;
            try {
                stackTag = new class_2522(new StringReader(toParse)).method_10727();
            } catch (CommandSyntaxException e10) {
                VillagerTradesHandler.addLoadingException(new DeserializationException("Tag parsing error: " + e10.getMessage()));
            }
            if (stackTag != null) {
                stack.method_7980(stackTag);
            }
        }
        return stack;
    }

    public static class_1792 getItemFromID(String id2) {
        return (class_1792) class_7923.field_41178.method_17966(class_2960.method_12829(id2)).orElseThrow(() -> {
            return new DeserializationException("Invalid item: \"" + id2 + "\"");
        });
    }

    public static <T> T deepCopy(T t10, Class<T> cls) {
        try {
            return (T) gson.fromJson(gson.toJson(t10, cls), cls);
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }
}
