package com.glisco.numismaticoverhaul.network;

import com.glisco.numismaticoverhaul.ModComponents;
import com.glisco.numismaticoverhaul.currency.CurrencyComponent;
import com.glisco.numismaticoverhaul.currency.CurrencyConverter;
import com.glisco.numismaticoverhaul.currency.CurrencyHelper;
import io.wispforest.owo.network.ServerAccess;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.runtime.ObjectMethods;
import net.minecraft.class_3222;

/* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/network/RequestPurseActionC2SPacket.class */
public final class RequestPurseActionC2SPacket extends Record {
    private final Action action;
    private final long value;

    /* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/network/RequestPurseActionC2SPacket$Action.class */
    public enum Action {
        STORE_ALL,
        EXTRACT,
        EXTRACT_ALL
    }

    public RequestPurseActionC2SPacket(Action action, long value) {
        this.action = action;
        this.value = value;
    }

    @Override // java.lang.Record
    public final String toString() {
        return (String) ObjectMethods.bootstrap(MethodHandles.lookup(), "toString", MethodType.methodType(String.class, RequestPurseActionC2SPacket.class), RequestPurseActionC2SPacket.class, "action;value", "FIELD:Lcom/glisco/numismaticoverhaul/network/RequestPurseActionC2SPacket;->action:Lcom/glisco/numismaticoverhaul/network/RequestPurseActionC2SPacket$Action;", "FIELD:Lcom/glisco/numismaticoverhaul/network/RequestPurseActionC2SPacket;->value:J").dynamicInvoker().invoke(this) /* invoke-custom */;
    }

    @Override // java.lang.Record
    public final int hashCode() {
        return (int) ObjectMethods.bootstrap(MethodHandles.lookup(), "hashCode", MethodType.methodType(Integer.TYPE, RequestPurseActionC2SPacket.class), RequestPurseActionC2SPacket.class, "action;value", "FIELD:Lcom/glisco/numismaticoverhaul/network/RequestPurseActionC2SPacket;->action:Lcom/glisco/numismaticoverhaul/network/RequestPurseActionC2SPacket$Action;", "FIELD:Lcom/glisco/numismaticoverhaul/network/RequestPurseActionC2SPacket;->value:J").dynamicInvoker().invoke(this) /* invoke-custom */;
    }

    @Override // java.lang.Record
    public final boolean equals(Object o2) {
        return (boolean) ObjectMethods.bootstrap(MethodHandles.lookup(), "equals", MethodType.methodType(Boolean.TYPE, RequestPurseActionC2SPacket.class, Object.class), RequestPurseActionC2SPacket.class, "action;value", "FIELD:Lcom/glisco/numismaticoverhaul/network/RequestPurseActionC2SPacket;->action:Lcom/glisco/numismaticoverhaul/network/RequestPurseActionC2SPacket$Action;", "FIELD:Lcom/glisco/numismaticoverhaul/network/RequestPurseActionC2SPacket;->value:J").dynamicInvoker().invoke(this, o2) /* invoke-custom */;
    }

    public Action action() {
        return this.action;
    }

    public long value() {
        return this.value;
    }

    public static void handle(RequestPurseActionC2SPacket message, ServerAccess access) {
        class_3222 player = access.player();
        long value = message.value();
        switch (message.action()) {
            case STORE_ALL:
                ((CurrencyComponent) ModComponents.CURRENCY.get(player)).modify(CurrencyHelper.getMoneyInInventory(player, true));
                break;
            case EXTRACT:
                if (((CurrencyComponent) ModComponents.CURRENCY.get(player)).getValue() >= value) {
                    CurrencyConverter.getAsItemStackList(value).forEach(stack -> {
                        player.method_31548().method_7398(stack);
                    });
                    ((CurrencyComponent) ModComponents.CURRENCY.get(player)).modify(-value);
                    break;
                }
                break;
            case EXTRACT_ALL:
                CurrencyConverter.getAsValidStacks(((CurrencyComponent) ModComponents.CURRENCY.get(player)).getValue()).forEach(stack2 -> {
                    player.method_31548().method_7398(stack2);
                });
                ((CurrencyComponent) ModComponents.CURRENCY.get(player)).modify(-((CurrencyComponent) ModComponents.CURRENCY.get(player)).getValue());
                break;
        }
    }

    public static RequestPurseActionC2SPacket storeAll() {
        return new RequestPurseActionC2SPacket(Action.STORE_ALL, 0L);
    }

    public static RequestPurseActionC2SPacket extractAll() {
        return new RequestPurseActionC2SPacket(Action.EXTRACT_ALL, 0L);
    }

    public static RequestPurseActionC2SPacket extract(long amount) {
        return new RequestPurseActionC2SPacket(Action.EXTRACT, amount);
    }
}
