package com.glisco.numismaticoverhaul.currency;

import com.glisco.numismaticoverhaul.ModComponents;
import com.glisco.numismaticoverhaul.NumismaticOverhaul;
import com.glisco.numismaticoverhaul.NumismaticOverhaulConfigModel;
import com.glisco.numismaticoverhaul.item.CoinItem;
import dev.onyxstudios.cca.api.v3.component.Component;
import dev.onyxstudios.cca.api.v3.component.sync.AutoSyncedComponent;
import io.wispforest.owo.config.ConfigSynchronizer;
import io.wispforest.owo.ops.TextOps;
import io.wispforest.owo.ui.core.Color;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_124;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_2487;
import net.minecraft.class_2561;
import net.minecraft.class_5250;

/* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/currency/CurrencyComponent.class */
public class CurrencyComponent implements Component, AutoSyncedComponent {
    private long value;
    private final class_1657 provider;
    private final List<Long> transactions = new ArrayList();

    public CurrencyComponent(class_1657 provider) {
        this.provider = provider;
    }

    @Override // dev.onyxstudios.cca.api.v3.component.Component
    public void readFromNbt(class_2487 tag) {
        this.value = tag.method_10537("Value");
    }

    @Override // dev.onyxstudios.cca.api.v3.component.Component
    public void writeToNbt(class_2487 tag) {
        tag.method_10544("Value", this.value);
    }

    public long getValue() {
        return this.value;
    }

    @Deprecated
    public void setValue(long value) {
        this.value = value;
        if (!this.provider.method_37908().field_9236) {
            ModComponents.CURRENCY.sync(this.provider);
        }
    }

    public void modify(long value) {
        NumismaticOverhaulConfigModel.MoneyMessageLocation moneyMessageLocation;
        class_5250 class_5250VarMethod_43473;
        setValue(this.value + value);
        long tempValue = value < 0 ? -value : value;
        List<class_1799> transactionStacks = CurrencyConverter.getAsItemStackList(tempValue);
        if (transactionStacks.isEmpty() || this.provider.method_37908().method_8608() || (moneyMessageLocation = (NumismaticOverhaulConfigModel.MoneyMessageLocation) ConfigSynchronizer.getClientOptions(this.provider, NumismaticOverhaul.CONFIG).get(NumismaticOverhaul.CONFIG.keys.moneyMessageLocation)) == NumismaticOverhaulConfigModel.MoneyMessageLocation.DISABLED) {
            return;
        }
        if (moneyMessageLocation == NumismaticOverhaulConfigModel.MoneyMessageLocation.CHAT) {
            class_5250VarMethod_43473 = TextOps.withColor("numismatic §> ", new int[]{Currency.GOLD.getNameColor(), Color.ofFormatting(class_124.field_1080).argb()});
        } else {
            class_5250VarMethod_43473 = class_2561.method_43473();
        }
        class_5250 message = class_5250VarMethod_43473;
        message.method_10852(value < 0 ? class_2561.method_43470("§c- ") : class_2561.method_43470("§a+ "));
        message.method_10852(class_2561.method_43470("§7["));
        for (class_1799 stack : transactionStacks) {
            message.method_10852(class_2561.method_43470("§b" + stack.method_7947() + " "));
            message.method_10852(TextOps.translateWithColor("currency.numismatic-overhaul." + ((CoinItem) stack.method_7909()).currency.name().toLowerCase(), ((CoinItem) stack.method_7909()).currency.getNameColor()));
            if (transactionStacks.indexOf(stack) != transactionStacks.size() - 1) {
                message.method_10852(class_2561.method_43470(", "));
            }
        }
        message.method_10852(class_2561.method_43470("§7]"));
        this.provider.method_7353(message, moneyMessageLocation == NumismaticOverhaulConfigModel.MoneyMessageLocation.ACTIONBAR);
    }

    public void silentModify(long value) {
        setValue(this.value + value);
    }

    public void pushTransaction(long value) {
        this.transactions.add(Long.valueOf(value));
    }

    public Long popTransaction() {
        return this.transactions.remove(this.transactions.size() - 1);
    }

    public void commitTransactions() {
        modify(this.transactions.stream().mapToLong((v0) -> {
            return v0.longValue();
        }).sum());
        this.transactions.clear();
    }
}
