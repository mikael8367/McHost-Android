package com.glisco.numismaticoverhaul.network;

import com.glisco.numismaticoverhaul.NumismaticOverhaul;
import com.glisco.numismaticoverhaul.block.ShopBlockEntity;
import com.glisco.numismaticoverhaul.block.ShopOffer;
import com.glisco.numismaticoverhaul.client.gui.ShopScreen;
import io.wispforest.owo.network.ClientAccess;
import io.wispforest.owo.network.serialization.PacketBufSerializer;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.runtime.ObjectMethods;
import java.util.List;

/* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/network/UpdateShopScreenS2CPacket.class */
public final class UpdateShopScreenS2CPacket extends Record {
    private final List<ShopOffer> offers;
    private final long storedCurrency;
    private final boolean transferEnabled;

    public UpdateShopScreenS2CPacket(List<ShopOffer> offers, long storedCurrency, boolean transferEnabled) {
        this.offers = offers;
        this.storedCurrency = storedCurrency;
        this.transferEnabled = transferEnabled;
    }

    @Override // java.lang.Record
    public final String toString() {
        return (String) ObjectMethods.bootstrap(MethodHandles.lookup(), "toString", MethodType.methodType(String.class, UpdateShopScreenS2CPacket.class), UpdateShopScreenS2CPacket.class, "offers;storedCurrency;transferEnabled", "FIELD:Lcom/glisco/numismaticoverhaul/network/UpdateShopScreenS2CPacket;->offers:Ljava/util/List;", "FIELD:Lcom/glisco/numismaticoverhaul/network/UpdateShopScreenS2CPacket;->storedCurrency:J", "FIELD:Lcom/glisco/numismaticoverhaul/network/UpdateShopScreenS2CPacket;->transferEnabled:Z").dynamicInvoker().invoke(this) /* invoke-custom */;
    }

    @Override // java.lang.Record
    public final int hashCode() {
        return (int) ObjectMethods.bootstrap(MethodHandles.lookup(), "hashCode", MethodType.methodType(Integer.TYPE, UpdateShopScreenS2CPacket.class), UpdateShopScreenS2CPacket.class, "offers;storedCurrency;transferEnabled", "FIELD:Lcom/glisco/numismaticoverhaul/network/UpdateShopScreenS2CPacket;->offers:Ljava/util/List;", "FIELD:Lcom/glisco/numismaticoverhaul/network/UpdateShopScreenS2CPacket;->storedCurrency:J", "FIELD:Lcom/glisco/numismaticoverhaul/network/UpdateShopScreenS2CPacket;->transferEnabled:Z").dynamicInvoker().invoke(this) /* invoke-custom */;
    }

    @Override // java.lang.Record
    public final boolean equals(Object o2) {
        return (boolean) ObjectMethods.bootstrap(MethodHandles.lookup(), "equals", MethodType.methodType(Boolean.TYPE, UpdateShopScreenS2CPacket.class, Object.class), UpdateShopScreenS2CPacket.class, "offers;storedCurrency;transferEnabled", "FIELD:Lcom/glisco/numismaticoverhaul/network/UpdateShopScreenS2CPacket;->offers:Ljava/util/List;", "FIELD:Lcom/glisco/numismaticoverhaul/network/UpdateShopScreenS2CPacket;->storedCurrency:J", "FIELD:Lcom/glisco/numismaticoverhaul/network/UpdateShopScreenS2CPacket;->transferEnabled:Z").dynamicInvoker().invoke(this, o2) /* invoke-custom */;
    }

    public List<ShopOffer> offers() {
        return this.offers;
    }

    public long storedCurrency() {
        return this.storedCurrency;
    }

    public boolean transferEnabled() {
        return this.transferEnabled;
    }

    public UpdateShopScreenS2CPacket(ShopBlockEntity shop) {
        this(shop.getOffers(), shop.getStoredCurrency(), shop.isTransferEnabled());
    }

    public static void handle(UpdateShopScreenS2CPacket message, ClientAccess access) {
        ShopScreen shopScreen = access.runtime().field_1755;
        if (shopScreen instanceof ShopScreen) {
            ShopScreen screen = shopScreen;
            screen.update(message);
        }
    }

    public static void initialize() {
        PacketBufSerializer.register(ShopOffer.class, (buf, shopOffer) -> {
            buf.method_10794(shopOffer.toNbt());
        }, buf2 -> {
            return ShopOffer.fromNbt(buf2.method_10798());
        });
        NumismaticOverhaul.CHANNEL.registerClientbound(UpdateShopScreenS2CPacket.class, UpdateShopScreenS2CPacket::handle);
    }
}
