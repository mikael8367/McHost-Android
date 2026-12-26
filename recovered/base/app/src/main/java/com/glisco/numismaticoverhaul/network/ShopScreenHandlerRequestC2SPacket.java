package com.glisco.numismaticoverhaul.network;

import com.glisco.numismaticoverhaul.block.ShopScreenHandler;
import io.wispforest.owo.network.ServerAccess;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.runtime.ObjectMethods;
import net.minecraft.class_1703;
import net.minecraft.class_3222;

/* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/network/ShopScreenHandlerRequestC2SPacket.class */
public final class ShopScreenHandlerRequestC2SPacket extends Record {
    private final Action action;
    private final long value;

    /* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/network/ShopScreenHandlerRequestC2SPacket$Action.class */
    public enum Action {
        CREATE_OFFER,
        DELETE_OFFER,
        LOAD_OFFER,
        EXTRACT_CURRENCY,
        TOGGLE_TRANSFER,
        CLICK_BUFFER
    }

    public ShopScreenHandlerRequestC2SPacket(Action action, long value) {
        this.action = action;
        this.value = value;
    }

    @Override // java.lang.Record
    public final String toString() {
        return (String) ObjectMethods.bootstrap(MethodHandles.lookup(), "toString", MethodType.methodType(String.class, ShopScreenHandlerRequestC2SPacket.class), ShopScreenHandlerRequestC2SPacket.class, "action;value", "FIELD:Lcom/glisco/numismaticoverhaul/network/ShopScreenHandlerRequestC2SPacket;->action:Lcom/glisco/numismaticoverhaul/network/ShopScreenHandlerRequestC2SPacket$Action;", "FIELD:Lcom/glisco/numismaticoverhaul/network/ShopScreenHandlerRequestC2SPacket;->value:J").dynamicInvoker().invoke(this) /* invoke-custom */;
    }

    @Override // java.lang.Record
    public final int hashCode() {
        return (int) ObjectMethods.bootstrap(MethodHandles.lookup(), "hashCode", MethodType.methodType(Integer.TYPE, ShopScreenHandlerRequestC2SPacket.class), ShopScreenHandlerRequestC2SPacket.class, "action;value", "FIELD:Lcom/glisco/numismaticoverhaul/network/ShopScreenHandlerRequestC2SPacket;->action:Lcom/glisco/numismaticoverhaul/network/ShopScreenHandlerRequestC2SPacket$Action;", "FIELD:Lcom/glisco/numismaticoverhaul/network/ShopScreenHandlerRequestC2SPacket;->value:J").dynamicInvoker().invoke(this) /* invoke-custom */;
    }

    @Override // java.lang.Record
    public final boolean equals(Object o2) {
        return (boolean) ObjectMethods.bootstrap(MethodHandles.lookup(), "equals", MethodType.methodType(Boolean.TYPE, ShopScreenHandlerRequestC2SPacket.class, Object.class), ShopScreenHandlerRequestC2SPacket.class, "action;value", "FIELD:Lcom/glisco/numismaticoverhaul/network/ShopScreenHandlerRequestC2SPacket;->action:Lcom/glisco/numismaticoverhaul/network/ShopScreenHandlerRequestC2SPacket$Action;", "FIELD:Lcom/glisco/numismaticoverhaul/network/ShopScreenHandlerRequestC2SPacket;->value:J").dynamicInvoker().invoke(this, o2) /* invoke-custom */;
    }

    public Action action() {
        return this.action;
    }

    public long value() {
        return this.value;
    }

    public ShopScreenHandlerRequestC2SPacket(Action action) {
        this(action, 0L);
    }

    public static void handle(ShopScreenHandlerRequestC2SPacket message, ServerAccess access) {
        class_3222 player = access.player();
        long value = message.value();
        class_1703 class_1703Var = player.field_7512;
        if (class_1703Var instanceof ShopScreenHandler) {
            ShopScreenHandler shopHandler = (ShopScreenHandler) class_1703Var;
            switch (message.action()) {
                case LOAD_OFFER:
                    shopHandler.loadOffer(value);
                    break;
                case CREATE_OFFER:
                    shopHandler.createOffer(value);
                    break;
                case DELETE_OFFER:
                    shopHandler.deleteOffer();
                    break;
                case EXTRACT_CURRENCY:
                    shopHandler.extractCurrency();
                    break;
                case TOGGLE_TRANSFER:
                    shopHandler.toggleTransfer();
                    break;
                case CLICK_BUFFER:
                    shopHandler.handleBufferClick();
                    break;
            }
        }
    }
}
