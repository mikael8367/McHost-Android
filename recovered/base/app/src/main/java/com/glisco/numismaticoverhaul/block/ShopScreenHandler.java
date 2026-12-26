package com.glisco.numismaticoverhaul.block;

import com.glisco.numismaticoverhaul.ModComponents;
import com.glisco.numismaticoverhaul.NumismaticOverhaul;
import com.glisco.numismaticoverhaul.client.gui.ShopScreen;
import com.glisco.numismaticoverhaul.currency.CurrencyComponent;
import com.glisco.numismaticoverhaul.network.ShopScreenHandlerRequestC2SPacket;
import com.glisco.numismaticoverhaul.network.UpdateShopScreenS2CPacket;
import io.wispforest.owo.client.screens.ScreenUtils;
import io.wispforest.owo.client.screens.SlotGenerator;
import io.wispforest.owo.client.screens.SyncedProperty;
import java.util.ArrayList;
import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1263;
import net.minecraft.class_1277;
import net.minecraft.class_1657;
import net.minecraft.class_1661;
import net.minecraft.class_1703;
import net.minecraft.class_1735;
import net.minecraft.class_1799;
import net.minecraft.class_310;

/* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/block/ShopScreenHandler.class */
public class ShopScreenHandler extends class_1703 {
    private final class_1657 owner;
    private final class_1263 shopInventory;
    private final SyncedProperty<class_1799> tradeEditBuffer;
    private final List<ShopOffer> offers;

    @Environment(EnvType.SERVER)
    private ShopBlockEntity shop;

    public ShopScreenHandler(int syncId, class_1661 playerInventory) {
        this(syncId, playerInventory, new class_1277(27));
    }

    public ShopScreenHandler(int syncId, class_1661 playerInventory, class_1263 shopInventory) {
        super(NumismaticOverhaul.SHOP_SCREEN_HANDLER_TYPE, syncId);
        this.shop = null;
        this.shopInventory = shopInventory;
        this.owner = playerInventory.field_7546;
        if (!this.owner.method_37908().field_9236) {
            this.shop = (ShopBlockEntity) shopInventory;
            this.offers = this.shop.getOffers();
        } else {
            this.offers = new ArrayList();
        }
        SlotGenerator.begin(x$0 -> {
            this.method_7621(x$0);
        }, 8, 17).slotFactory((inv, index, x3, y2) -> {
            return new AutoHidingSlot(inv, index, x3, y2, 0, false);
        }).grid(this.shopInventory, 0, 9, 3).slotFactory(class_1735::new).moveTo(8, 85).playerInventory(playerInventory);
        this.tradeEditBuffer = createProperty(class_1799.class, class_1799.field_8037);
        this.tradeEditBuffer.observe(stack -> {
            if (this.owner.method_37908().field_9236) {
                ShopScreen shopScreen = class_310.method_1551().field_1755;
                if (shopScreen instanceof ShopScreen) {
                    ShopScreen screen = shopScreen;
                    screen.afterDataUpdate();
                }
            }
        });
    }

    public boolean method_7597(class_1657 player) {
        return this.shopInventory.method_5443(player);
    }

    public void loadOffer(long index) {
        if (this.owner.method_37908().field_9236) {
            NumismaticOverhaul.CHANNEL.clientHandle().send(new ShopScreenHandlerRequestC2SPacket(ShopScreenHandlerRequestC2SPacket.Action.LOAD_OFFER, index));
        } else if (index > this.offers.size() - 1) {
            NumismaticOverhaul.LOGGER.error("Player {} attempted to load invalid trade at index {}", this.owner.method_5477(), Long.valueOf(index));
        } else {
            this.tradeEditBuffer.set(this.offers.get((int) index).getSellStack());
        }
    }

    public void createOffer(long price) {
        if (!this.owner.method_37908().field_9236) {
            class_1799 stack = (class_1799) this.tradeEditBuffer.get();
            if (stack.method_7960()) {
                return;
            }
            this.shop.addOrReplaceOffer(new ShopOffer(stack, price));
            updateClient();
            return;
        }
        NumismaticOverhaul.CHANNEL.clientHandle().send(new ShopScreenHandlerRequestC2SPacket(ShopScreenHandlerRequestC2SPacket.Action.CREATE_OFFER, price));
    }

    public void extractCurrency() {
        if (!this.owner.method_37908().field_9236) {
            ((CurrencyComponent) ModComponents.CURRENCY.get(this.owner)).modify(this.shop.getStoredCurrency());
            this.shop.setStoredCurrency(0L);
            updateClient();
            return;
        }
        NumismaticOverhaul.CHANNEL.clientHandle().send(new ShopScreenHandlerRequestC2SPacket(ShopScreenHandlerRequestC2SPacket.Action.EXTRACT_CURRENCY));
    }

    public void deleteOffer() {
        if (!this.owner.method_37908().field_9236) {
            this.shop.deleteOffer((class_1799) this.tradeEditBuffer.get());
            updateClient();
        } else {
            NumismaticOverhaul.CHANNEL.clientHandle().send(new ShopScreenHandlerRequestC2SPacket(ShopScreenHandlerRequestC2SPacket.Action.DELETE_OFFER));
        }
    }

    public void toggleTransfer() {
        if (!this.owner.method_37908().field_9236) {
            this.shop.toggleTransfer();
            updateClient();
        } else {
            NumismaticOverhaul.CHANNEL.clientHandle().send(new ShopScreenHandlerRequestC2SPacket(ShopScreenHandlerRequestC2SPacket.Action.TOGGLE_TRANSFER));
        }
    }

    public void handleBufferClick() {
        if (!this.owner.method_37908().field_9236) {
            this.tradeEditBuffer.set(method_34255().method_7972());
        } else {
            NumismaticOverhaul.CHANNEL.clientHandle().send(new ShopScreenHandlerRequestC2SPacket(ShopScreenHandlerRequestC2SPacket.Action.CLICK_BUFFER));
        }
    }

    private void updateClient() {
        NumismaticOverhaul.CHANNEL.serverHandle(this.owner).send(new UpdateShopScreenS2CPacket(this.shop));
    }

    public class_1799 getBufferStack() {
        return (class_1799) this.tradeEditBuffer.get();
    }

    public class_1799 method_7601(class_1657 player, int invSlot) {
        return ScreenUtils.handleSlotTransfer(this, invSlot, this.shopInventory.method_5439());
    }

    /* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/block/ShopScreenHandler$AutoHidingSlot.class */
    private static class AutoHidingSlot extends class_1735 {
        private final int targetTab;
        private final boolean hide;

        public AutoHidingSlot(class_1263 inventory, int index, int x3, int y2, int targetTab, boolean hide) {
            super(inventory, index, x3, y2);
            this.targetTab = targetTab;
            this.hide = hide;
        }

        @Environment(EnvType.CLIENT)
        public boolean method_7682() {
            ShopScreen shopScreen = class_310.method_1551().field_1755;
            if (!(shopScreen instanceof ShopScreen)) {
                return true;
            }
            ShopScreen screen = shopScreen;
            if (this.hide) {
                return screen.tab() != this.targetTab;
            }
            return screen.tab() == this.targetTab;
        }
    }
}
