package net.devtech.stacc;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.mojang.logging.LogUtils;
import com.unity3d.ads.BuildConfig;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import net.devtech.stacc.mixin.ItemMaxCountAccess;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.resource.IdentifiableResourceReloadListener;
import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import net.minecraft.class_1792;
import net.minecraft.class_1802;
import net.minecraft.class_2960;
import net.minecraft.class_3264;
import net.minecraft.class_3298;
import net.minecraft.class_3300;
import net.minecraft.class_3302;
import net.minecraft.class_3518;
import net.minecraft.class_3695;
import net.minecraft.class_7923;
import org.slf4j.Logger;

/* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:META-INF/jars/stacc-1.5.3-pre.1.jar:net/devtech/stacc/StaccLoader.class */
public class StaccLoader implements ModInitializer {
    private static final Logger LOGGER = LogUtils.getLogger();
    public static final String MOD_ID = "stacc";

    public void onInitialize() {
        final Map<class_1792, Integer> originalSizes = new IdentityHashMap<>();
        ResourceManagerHelper.get(class_3264.field_14190).registerReloadListener(new IdentifiableResourceReloadListener() { // from class: net.devtech.stacc.StaccLoader.1

            /* JADX INFO: renamed from: id, reason: collision with root package name */
            final class_2960 f28461id = StaccLoader.id("cfg");
            final class_2960 resourceId = StaccLoader.id("config.json");

            public class_2960 getFabricId() {
                return this.f28461id;
            }

            public CompletableFuture<Void> method_25931(class_3302.class_4045 synchronizer, class_3300 manager, class_3695 prepareProfiler, class_3695 applyProfiler, Executor prepareExecutor, Executor applyExecutor) {
                CompletableFuture completableFutureSupplyAsync = CompletableFuture.supplyAsync(() -> {
                    Map<class_2960, Integer> stackSizes = new HashMap<>();
                    List<class_3298> resources = manager.method_14489(this.resourceId);
                    for (class_3298 resource : resources) {
                        try {
                            BufferedReader reader = resource.method_43039();
                            try {
                                JsonObject keys = class_3518.method_15255(reader);
                                for (Map.Entry<String, JsonElement> entry : keys.entrySet()) {
                                    class_2960 itemId = new class_2960(entry.getKey());
                                    JsonElement value = entry.getValue();
                                    if (value.isJsonNull()) {
                                        stackSizes.remove(itemId);
                                    } else {
                                        if (value.isJsonArray() || value.isJsonObject()) {
                                            throw new IOException("Invalid stack size for %s: %s! Must be: {[0-1,000,000,000], \"default\", or null}".formatted(itemId, value));
                                        }
                                        if (value instanceof JsonPrimitive) {
                                            JsonPrimitive p10 = (JsonPrimitive) value;
                                            if (p10.isNumber()) {
                                                int size = p10.getAsNumber().intValue();
                                                if (size < 0 || size > 1000000000) {
                                                    throw new IOException("Invalid stack size for %s: %s! Must be: {[0-1,000,000,000], \"default\", or null}".formatted(itemId, Integer.valueOf(size)));
                                                }
                                                stackSizes.put(itemId, Integer.valueOf(size));
                                            } else if (p10.isString() && p10.getAsString().equals(BuildConfig.FLAVOR)) {
                                                stackSizes.remove(itemId);
                                            } else {
                                                throw new IOException("Invalid stack size for %s: %s! Must be: {[0-1,000,000,000], \"default\", or null}".formatted(itemId, value));
                                            }
                                        } else {
                                            continue;
                                        }
                                    }
                                }
                                if (reader != null) {
                                    reader.close();
                                }
                            } catch (Throwable th2) {
                                if (reader != null) {
                                    try {
                                        reader.close();
                                    } catch (Throwable th3) {
                                        th2.addSuppressed(th3);
                                    }
                                }
                                throw th2;
                            }
                        } catch (IOException e10) {
                            throw StaccLoader.rethrow(new IOException("Invalid stack:config.json in pack \"%s\", format is {\"item:id\": 43, \"item:id2\": 5785, ...}!".formatted(resource.method_45304().method_14409()), e10));
                        }
                    }
                    return stackSizes;
                }, prepareExecutor);
                Objects.requireNonNull(synchronizer);
                CompletableFuture completableFutureThenCompose = completableFutureSupplyAsync.thenCompose((v1) -> {
                    return r1.method_18352(v1);
                });
                Map map = originalSizes;
                return completableFutureThenCompose.thenAcceptAsync(u4 -> {
                    Map<class_1792, Integer> restore = new HashMap<>((Map<? extends class_1792, ? extends Integer>) map);
                    for (Map.Entry<class_2960, Integer> entry : u4.entrySet()) {
                        class_2960 key = entry.getKey();
                        Integer value = entry.getValue();
                        ItemMaxCountAccess itemMaxCountAccess = (class_1792) class_7923.field_41178.method_10223(key);
                        map.putIfAbsent(itemMaxCountAccess, Integer.valueOf(itemMaxCountAccess.method_7882()));
                        restore.remove(itemMaxCountAccess);
                        if (itemMaxCountAccess == class_1802.field_8162) {
                            StaccLoader.LOGGER.warn("No item found for: %s".formatted(key));
                        } else {
                            int old = itemMaxCountAccess.method_7882();
                            itemMaxCountAccess.setMaxCount(value.intValue());
                            StaccLoader.LOGGER.info("Changed max count of %s from %s to %s!".formatted(key, Integer.valueOf(old), value));
                        }
                    }
                    restore.forEach((item, originalCount) -> {
                        ((ItemMaxCountAccess) item).setMaxCount(originalCount.intValue());
                        map.remove(item);
                    });
                    StaccGlobals.lastSize = -1;
                }, applyExecutor);
            }
        });
    }

    public static class_2960 id(String path) {
        return new class_2960(MOD_ID, path);
    }

    public static <T extends Throwable> RuntimeException rethrow(Throwable throwable) throws Throwable {
        throw throwable;
    }
}
