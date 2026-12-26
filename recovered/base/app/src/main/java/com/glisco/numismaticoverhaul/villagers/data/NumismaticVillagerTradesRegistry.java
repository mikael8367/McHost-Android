package com.glisco.numismaticoverhaul.villagers.data;

import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import net.minecraft.class_3545;
import net.minecraft.class_3852;
import net.minecraft.class_3853;
import org.apache.commons.lang3.ArrayUtils;

/* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/villagers/data/NumismaticVillagerTradesRegistry.class */
public class NumismaticVillagerTradesRegistry {
    private static final HashMap<class_3852, Int2ObjectOpenHashMap<List<class_3853.class_1652>>> TRADES_REGISTRY = new HashMap<>();
    private static final Int2ObjectOpenHashMap<List<class_3853.class_1652>> WANDERING_TRADER_REGISTRY = new Int2ObjectOpenHashMap<>();
    private static final HashMap<class_3852, Int2ObjectOpenHashMap<List<class_3853.class_1652>>> REMAPPED_FABRIC_TRADES = new HashMap<>();
    private static final Int2ObjectOpenHashMap<List<class_3853.class_1652>> REMAPPED_FABRIC_WANDERING_TRADER_TRADES = new Int2ObjectOpenHashMap<>();
    private static final AtomicBoolean MOD_VILLAGERS_WRAPPED = new AtomicBoolean(false);

    public static void registerFabricVillagerTrades(class_3852 profession, int level, List<class_3853.class_1652> factories) {
        getVillagerTradeList(REMAPPED_FABRIC_TRADES, profession, level).addAll(factories.stream().map(RemappingTradeWrapper::wrap).toList());
    }

    public static void registerFabricWanderingTraderTrades(int level, List<class_3853.class_1652> factories) {
        ((List) getOrDefaultAndAdd(REMAPPED_FABRIC_WANDERING_TRADER_TRADES, Integer.valueOf(level), new ArrayList())).addAll(factories.stream().map(RemappingTradeWrapper::wrap).toList());
    }

    public static void registerVillagerTrade(class_3852 profession, int level, class_3853.class_1652 trade) {
        getVillagerTradeList(TRADES_REGISTRY, profession, level).add(trade);
    }

    public static void registerWanderingTraderTrade(int level, class_3853.class_1652 trade) {
        ((List) getOrDefaultAndAdd(WANDERING_TRADER_REGISTRY, Integer.valueOf(level), new ArrayList())).add(trade);
    }

    public static void wrapModVillagers() {
        if (MOD_VILLAGERS_WRAPPED.get()) {
            return;
        }
        class_3853.field_17067.forEach((profession, int2TradesMap) -> {
            if (TRADES_REGISTRY.containsKey(profession)) {
                return;
            }
            int2TradesMap.forEach((integer, factories) -> {
                registerFabricVillagerTrades(profession, integer.intValue(), Arrays.asList(factories));
            });
        });
        MOD_VILLAGERS_WRAPPED.set(true);
    }

    private static List<class_3853.class_1652> getVillagerTradeList(HashMap<class_3852, Int2ObjectOpenHashMap<List<class_3853.class_1652>>> registry, class_3852 profession, int level) {
        Int2ObjectOpenHashMap<List<class_3853.class_1652>> villagerMap = (Int2ObjectOpenHashMap) getOrDefaultAndAdd(registry, profession, new Int2ObjectOpenHashMap());
        return (List) getOrDefaultAndAdd(villagerMap, Integer.valueOf(level), new ArrayList());
    }

    public static <K, V> V getOrDefaultAndAdd(Map<K, V> map, K key, V defaultValue) {
        if (map.containsKey(key)) {
            return map.get(key);
        }
        map.put(key, defaultValue);
        return defaultValue;
    }

    public static void clearRegistries() {
        TRADES_REGISTRY.clear();
        WANDERING_TRADER_REGISTRY.clear();
    }

    public static class_3545<HashMap<class_3852, Int2ObjectOpenHashMap<class_3853.class_1652[]>>, Int2ObjectOpenHashMap<class_3853.class_1652[]>> getRegistryForLoading() {
        RegistryProcessor processor = RegistryProcessor.begin();
        HashMap<class_3852, Int2ObjectOpenHashMap<List<class_3853.class_1652>>> map = TRADES_REGISTRY;
        Objects.requireNonNull(processor);
        map.forEach(processor::processProfession);
        REMAPPED_FABRIC_TRADES.forEach((villagerProfession, listInt2ObjectOpenHashMap) -> {
            if (TRADES_REGISTRY.containsKey(villagerProfession)) {
                return;
            }
            processor.processProfession(villagerProfession, listInt2ObjectOpenHashMap);
        });
        Int2ObjectOpenHashMap<List<class_3853.class_1652>> int2ObjectOpenHashMap = WANDERING_TRADER_REGISTRY;
        Objects.requireNonNull(processor);
        int2ObjectOpenHashMap.forEach(processor::processWanderingTrader);
        Int2ObjectOpenHashMap<List<class_3853.class_1652>> int2ObjectOpenHashMap2 = REMAPPED_FABRIC_WANDERING_TRADER_TRADES;
        Objects.requireNonNull(processor);
        int2ObjectOpenHashMap2.forEach(processor::processWanderingTrader);
        return processor.finish();
    }

    /* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/villagers/data/NumismaticVillagerTradesRegistry$RegistryProcessor.class */
    private static class RegistryProcessor {
        private final HashMap<class_3852, Int2ObjectOpenHashMap<class_3853.class_1652[]>> villagerTrades = new HashMap<>();
        private final Int2ObjectOpenHashMap<class_3853.class_1652[]> wanderingTraderTrades = new Int2ObjectOpenHashMap<>();

        private RegistryProcessor() {
        }

        public static RegistryProcessor begin() {
            return new RegistryProcessor();
        }

        public void processProfession(class_3852 profession, Int2ObjectOpenHashMap<List<class_3853.class_1652>> professionTradesPerLevel) {
            Int2ObjectOpenHashMap<class_3853.class_1652[]> factories = this.villagerTrades.getOrDefault(profession, new Int2ObjectOpenHashMap<>());
            professionTradesPerLevel.forEach((level, factoryList) -> {
                class_3853.class_1652[] oldFactories = (class_3853.class_1652[]) factories.getOrDefault(level.intValue(), new class_3853.class_1652[0]);
                factories.put(level.intValue(), (class_3853.class_1652[]) ArrayUtils.addAll(oldFactories, (class_3853.class_1652[]) factoryList.toArray(new class_3853.class_1652[0])));
            });
            this.villagerTrades.put(profession, factories);
        }

        public void processWanderingTrader(Integer level, List<class_3853.class_1652> trades) {
            class_3853.class_1652[] oldFactories = (class_3853.class_1652[]) this.wanderingTraderTrades.getOrDefault(level.intValue(), new class_3853.class_1652[0]);
            this.wanderingTraderTrades.put(level.intValue(), (class_3853.class_1652[]) ArrayUtils.addAll(oldFactories, (class_3853.class_1652[]) trades.toArray(new class_3853.class_1652[0])));
        }

        public class_3545<HashMap<class_3852, Int2ObjectOpenHashMap<class_3853.class_1652[]>>, Int2ObjectOpenHashMap<class_3853.class_1652[]>> finish() {
            return new class_3545<>(this.villagerTrades, this.wanderingTraderTrades);
        }
    }
}
