package com.glisco.numismaticoverhaul.block;

import com.glisco.numismaticoverhaul.NumismaticOverhaul;
import com.glisco.numismaticoverhaul.currency.CurrencyConverter;
import com.glisco.numismaticoverhaul.network.UpdateShopScreenS2CPacket;
import net.fabricmc.fabric.api.object.builder.v1.block.FabricBlockSettings;
import net.minecraft.class_1264;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1922;
import net.minecraft.class_1937;
import net.minecraft.class_2237;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2464;
import net.minecraft.class_2561;
import net.minecraft.class_2586;
import net.minecraft.class_259;
import net.minecraft.class_2591;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_3222;
import net.minecraft.class_3726;
import net.minecraft.class_3965;
import net.minecraft.class_5558;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/block/ShopBlock.class */
public class ShopBlock extends class_2237 {
    private static final class_265 MAIN_PILLAR = class_2248.method_9541(1.0d, 0.0d, 1.0d, 14.0d, 8.0d, 14.0d);
    private static final class_265 PLATE = class_2248.method_9541(0.0d, 8.0d, 0.0d, 16.0d, 12.0d, 16.0d);
    private static final class_265 PILLAR_1 = class_2248.method_9541(13.0d, 0.0d, 0.0d, 16.0d, 8.0d, 3.0d);
    private static final class_265 PILLAR_2 = class_2248.method_9541(0.0d, 0.0d, 0.0d, 3.0d, 8.0d, 3.0d);
    private static final class_265 PILLAR_3 = class_2248.method_9541(0.0d, 0.0d, 13.0d, 3.0d, 8.0d, 16.0d);
    private static final class_265 PILLAR_4 = class_2248.method_9541(13.0d, 0.0d, 13.0d, 16.0d, 8.0d, 16.0d);
    private static final class_265 SHAPE = class_259.method_17786(MAIN_PILLAR, new class_265[]{PLATE, PILLAR_1, PILLAR_2, PILLAR_3, PILLAR_4});
    private final boolean inexhaustible;

    public ShopBlock(boolean inexhaustible) {
        super(FabricBlockSettings.create().nonOpaque().hardness(5.0f));
        this.inexhaustible = inexhaustible;
    }

    public class_2464 method_9604(class_2680 state) {
        return class_2464.field_11458;
    }

    public class_265 method_9530(class_2680 state, class_1922 world, class_2338 pos, class_3726 context) {
        return SHAPE;
    }

    public class_1269 method_9534(class_2680 state, class_1937 world, class_2338 pos, class_1657 player, class_1268 hand, class_3965 hit) {
        if (!world.field_9236) {
            ShopBlockEntity shop = (ShopBlockEntity) world.method_8321(pos);
            if (shop.getOwner().equals(player.method_5667())) {
                if (player.method_5715()) {
                    return openShopMerchant(player, shop);
                }
                player.method_17355(state.method_26196(world, pos));
                NumismaticOverhaul.CHANNEL.serverHandle(player).send(new UpdateShopScreenS2CPacket(shop));
            } else {
                return openShopMerchant(player, shop);
            }
        }
        return class_1269.field_5812;
    }

    private class_1269 openShopMerchant(class_1657 player, ShopBlockEntity shop) {
        if (shop.getMerchant().method_8257() != null) {
            return class_1269.field_5812;
        }
        ((ShopMerchant) shop.getMerchant()).updateTrades();
        shop.getMerchant().method_8259(player);
        shop.getMerchant().method_17449(player, class_2561.method_43471("gui.numismatic-overhaul.shop.merchant_title"), 0);
        return class_1269.field_5812;
    }

    public void method_9567(class_1937 world, class_2338 pos, class_2680 state, @Nullable class_1309 placer, class_1799 itemStack) {
        if (world.field_9236) {
            return;
        }
        if (!(placer instanceof class_3222)) {
            world.method_22352(pos, true);
            return;
        }
        if (itemStack.method_7938()) {
            ShopBlockEntity shopBlockEntityMethod_8321 = world.method_8321(pos);
            if (shopBlockEntityMethod_8321 instanceof ShopBlockEntity) {
                ShopBlockEntity shop = shopBlockEntityMethod_8321;
                shop.method_17488(itemStack.method_7964());
            }
        }
        world.method_8321(pos).setOwner(placer.method_5667());
    }

    public void method_9536(class_2680 state, class_1937 world, class_2338 pos, class_2680 newState, boolean moved) {
        if (state.method_26204() != newState.method_26204()) {
            ShopBlockEntity shopBlockEntityMethod_8321 = world.method_8321(pos);
            if (shopBlockEntityMethod_8321 instanceof ShopBlockEntity) {
                ShopBlockEntity shop = shopBlockEntityMethod_8321;
                CurrencyConverter.getAsValidStacks(shop.getStoredCurrency()).forEach(stack -> {
                    class_1264.method_5449(shop.method_10997(), pos.method_10263(), pos.method_10264(), pos.method_10260(), stack);
                });
                class_1264.method_5451(world, pos, shop);
            }
            super.method_9536(state, world, pos, newState, moved);
        }
    }

    public boolean inexhaustible() {
        return this.inexhaustible;
    }

    @Nullable
    public class_2586 method_10123(class_2338 pos, class_2680 state) {
        return new ShopBlockEntity(pos, state);
    }

    @Nullable
    public <T extends class_2586> class_5558<T> method_31645(class_1937 world, class_2680 state, class_2591<T> type) {
        return method_31618(type, NumismaticOverhaulBlocks.Entities.SHOP, ShopBlockEntity::tick);
    }
}
