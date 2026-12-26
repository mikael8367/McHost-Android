package com.llamalad7.mixinextras.utils;

import java.util.Map;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/terraform-wood-api-v1-7.0.1.jar:META-INF/jars/mixinextras-fabric-0.2.0-beta.5.jar:com/llamalad7/mixinextras/utils/Blackboard.class */
public class Blackboard {
    private static final Map<String, Object> IMPL = BlackboardMarkerExtension.getImpl();

    public static boolean has(String key) {
        return IMPL.containsKey(key);
    }

    public static <T> T get(String str) {
        return (T) IMPL.get(str);
    }

    public static <T> T getOrPut(String str, Supplier<T> supplier) {
        return (T) IMPL.computeIfAbsent(str, k10 -> {
            return supplier.get();
        });
    }

    public static void put(String key, Object value) {
        IMPL.put(key, value);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> void modify(String key, UnaryOperator<T> unaryOperator) {
        IMPL.put(key, unaryOperator.apply(get(key)));
    }

    public static void remove(String key) {
        IMPL.remove(key);
    }
}
