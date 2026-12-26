package com.glisco.numismaticoverhaul.mixin;

import com.glisco.numismaticoverhaul.villagers.data.NumismaticVillagerTradesRegistry;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import net.fabricmc.fabric.impl.object.builder.TradeOfferInternals;
import net.minecraft.class_3852;
import net.minecraft.class_3853;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;

/* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/mixin/TradeOfferInternalsMixin.class */
@Mixin({TradeOfferInternals.class})
public class TradeOfferInternalsMixin {
    @Overwrite(remap = false)
    public static synchronized void registerVillagerOffers(class_3852 profession, int level, Consumer<List<class_3853.class_1652>> factory) {
        ArrayList<class_3853.class_1652> factories = new ArrayList<>();
        factory.accept(factories);
        NumismaticVillagerTradesRegistry.registerFabricVillagerTrades(profession, level, factories);
    }

    @Overwrite(remap = false)
    public static synchronized void registerWanderingTraderOffers(int level, Consumer<List<class_3853.class_1652>> factory) {
        ArrayList<class_3853.class_1652> factories = new ArrayList<>();
        factory.accept(factories);
        NumismaticVillagerTradesRegistry.registerFabricWanderingTraderTrades(level, factories);
    }

    @Overwrite(remap = false)
    private static void registerOffers(Int2ObjectMap<class_3853.class_1652[]> leveledTradeMap, int level, Consumer<List<class_3853.class_1652>> factory) {
    }
}
