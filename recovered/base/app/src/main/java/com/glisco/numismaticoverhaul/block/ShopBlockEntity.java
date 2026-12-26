package com.glisco.numismaticoverhaul.block;

import com.glisco.numismaticoverhaul.NumismaticOverhaul;
import io.wispforest.owo.ops.WorldOps;
import io.wispforest.owo.util.ImplementedInventory;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.IntStream;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1262;
import net.minecraft.class_1278;
import net.minecraft.class_1657;
import net.minecraft.class_1661;
import net.minecraft.class_1703;
import net.minecraft.class_1799;
import net.minecraft.class_1915;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2371;
import net.minecraft.class_2487;
import net.minecraft.class_2561;
import net.minecraft.class_2596;
import net.minecraft.class_2602;
import net.minecraft.class_2622;
import net.minecraft.class_2624;
import net.minecraft.class_2680;
import net.minecraft.class_3908;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/block/ShopBlockEntity.class */
public class ShopBlockEntity extends class_2624 implements ImplementedInventory, class_1278, class_3908 {
    private static final int[] SLOTS = IntStream.range(0, 27).toArray();
    private static final int[] NO_SLOTS = new int[0];
    private final class_2371<class_1799> INVENTORY;
    private final class_1915 merchant;
    private final List<ShopOffer> offers;
    private long storedCurrency;
    private UUID owner;
    private boolean allowsTransfer;
    private int tradeIndex;

    /* JADX WARN: Code duplicated, block: B:7:0x003b  */
    public ShopBlockEntity(class_2338 pos, class_2680 state) {
        boolean z2;
        super(NumismaticOverhaulBlocks.Entities.SHOP, pos, state);
        this.INVENTORY = class_2371.method_10213(27, class_1799.field_8037);
        this.allowsTransfer = false;
        ShopBlock shopBlockMethod_26204 = state.method_26204();
        if (shopBlockMethod_26204 instanceof ShopBlock) {
            ShopBlock shop = shopBlockMethod_26204;
            if (shop.inexhaustible()) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        boolean inexhaustible = z2;
        this.merchant = new ShopMerchant(this, inexhaustible);
        this.offers = new ArrayList();
        this.storedCurrency = 0L;
    }

    public class_2371<class_1799> getItems() {
        return this.INVENTORY;
    }

    public int[] method_5494(class_2350 side) {
        return this.allowsTransfer ? SLOTS : NO_SLOTS;
    }

    public boolean method_5492(int slot, class_1799 stack, @Nullable class_2350 dir) {
        return this.allowsTransfer;
    }

    public boolean method_5493(int slot, class_1799 stack, class_2350 dir) {
        return false;
    }

    protected class_2561 method_17823() {
        return class_2561.method_43471("gui.numismatic-overhaul.shop.inventory_title");
    }

    @NotNull
    public class_1915 getMerchant() {
        return this.merchant;
    }

    public List<ShopOffer> getOffers() {
        return this.offers;
    }

    public long getStoredCurrency() {
        return this.storedCurrency;
    }

    public boolean isTransferEnabled() {
        return this.allowsTransfer;
    }

    public void toggleTransfer() {
        this.allowsTransfer = !this.allowsTransfer;
    }

    public void setStoredCurrency(long storedCurrency) {
        this.storedCurrency = storedCurrency;
        method_5431();
    }

    public void addCurrency(long value) {
        this.storedCurrency += value;
        method_5431();
    }

    public void method_11007(class_2487 tag) {
        super.method_11007(tag);
        class_1262.method_5426(tag, this.INVENTORY);
        ShopOffer.writeAll(tag, this.offers);
        tag.method_10556("AllowsTransfer", this.allowsTransfer);
        tag.method_10544("StoredCurrency", this.storedCurrency);
        if (this.owner != null) {
            tag.method_25927("Owner", this.owner);
        }
    }

    public void method_11014(class_2487 tag) {
        super.method_11014(tag);
        class_1262.method_5429(tag, this.INVENTORY);
        ShopOffer.readAll(tag, this.offers);
        if (tag.method_10545("Owner")) {
            this.owner = tag.method_25926("Owner");
        }
        this.allowsTransfer = tag.method_10577("AllowsTransfer");
        this.storedCurrency = tag.method_10537("StoredCurrency");
    }

    public void addOrReplaceOffer(ShopOffer offer) {
        int indexToReplace = -1;
        for (int i4 = 0; i4 < this.offers.size(); i4++) {
            if (class_1799.method_7973(offer.getSellStack(), this.offers.get(i4).getSellStack())) {
                indexToReplace = i4;
                break;
            }
        }
        if (indexToReplace == -1) {
            if (this.offers.size() >= 24) {
                NumismaticOverhaul.LOGGER.error("Tried adding more than 24 trades to shop at {}", this.field_11867);
                return;
            }
            this.offers.add(offer);
        } else {
            this.offers.set(indexToReplace, offer);
        }
        method_5431();
    }

    public void deleteOffer(class_1799 stack) {
        if (!this.offers.removeIf(offer -> {
            return class_1799.method_7973(stack, offer.getSellStack());
        })) {
            NumismaticOverhaul.LOGGER.error("Tried to delete invalid trade for {} from shop at {}", stack, this.field_11867);
        } else {
            method_5431();
        }
    }

    public static void tick(class_1937 world, class_2338 pos, class_2680 state, ShopBlockEntity blockEntity) {
        blockEntity.tick();
    }

    public void tick() {
        if (this.field_11863.method_8510() % 60 == 0) {
            this.tradeIndex++;
        }
    }

    @Environment(EnvType.CLIENT)
    public class_1799 getItemToRender() {
        if (this.tradeIndex > this.offers.size() - 1) {
            this.tradeIndex = 0;
        }
        return this.offers.get(this.tradeIndex).getSellStack();
    }

    protected class_1703 method_5465(int syncId, class_1661 playerInventory) {
        return new ShopScreenHandler(syncId, playerInventory, this);
    }

    public boolean method_5443(class_1657 player) {
        return player.method_5667().equals(this.owner);
    }

    public class_2487 method_16887() {
        class_2487 tag = new class_2487();
        method_11007(tag);
        tag.method_10551("Items");
        tag.method_10551("StoredCurrency");
        return tag;
    }

    public UUID getOwner() {
        return this.owner;
    }

    public void setOwner(UUID owner) {
        this.owner = owner;
        method_5431();
    }

    @Nullable
    public class_2596<class_2602> method_38235() {
        return class_2622.method_38585(this);
    }

    public void method_5431() {
        super.method_5431();
        WorldOps.updateIfOnServer(this.field_11863, this.field_11867);
    }
}
