package com.glisco.numismaticoverhaul.item;

import com.glisco.numismaticoverhaul.ModComponents;
import com.glisco.numismaticoverhaul.NumismaticOverhaul;
import com.glisco.numismaticoverhaul.currency.Currency;
import com.glisco.numismaticoverhaul.currency.CurrencyComponent;
import io.wispforest.owo.itemgroup.OwoItemSettings;
import java.util.Optional;
import net.minecraft.class_1268;
import net.minecraft.class_1271;
import net.minecraft.class_1657;
import net.minecraft.class_1727;
import net.minecraft.class_1735;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1937;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_5251;
import net.minecraft.class_5536;
import net.minecraft.class_5630;
import net.minecraft.class_5632;

/* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/item/CoinItem.class */
public class CoinItem extends class_1792 implements CurrencyItem {
    public final Currency currency;
    public final class_2583 NAME_STYLE;

    public CoinItem(Currency currency) {
        super(new OwoItemSettings().group(NumismaticOverhaul.NUMISMATIC_GROUP).maxCount(99));
        this.currency = currency;
        this.NAME_STYLE = class_2583.field_24360.method_27703(class_5251.method_27717(currency.getNameColor()));
    }

    public boolean method_31566(class_1799 clickedStack, class_1799 otherStack, class_1735 slot, class_5536 clickType, class_1657 player, class_5630 cursorStackReference) {
        if ((slot instanceof class_1727) || clickType != class_5536.field_27013) {
            return false;
        }
        if (otherStack.method_7909() == this && otherStack.method_7947() + clickedStack.method_7947() <= otherStack.method_7914()) {
            return false;
        }
        CurrencyItem currencyItemMethod_7909 = otherStack.method_7909();
        if (!(currencyItemMethod_7909 instanceof CurrencyItem)) {
            return false;
        }
        CurrencyItem currencyItem = currencyItemMethod_7909;
        long[] values = currencyItem.getCombinedValue(otherStack);
        int iOrdinal = this.currency.ordinal();
        values[iOrdinal] = values[iOrdinal] + ((long) clickedStack.method_7947());
        class_1799 stack = MoneyBagItem.createCombined(values);
        if (!slot.method_7680(stack)) {
            return false;
        }
        slot.method_48931(stack);
        cursorStackReference.method_32332(class_1799.field_8037);
        return true;
    }

    public class_1271<class_1799> method_7836(class_1937 world, class_1657 user, class_1268 hand) {
        class_1799 clickedStack = user.method_5998(hand);
        long rawValue = ((CoinItem) clickedStack.method_7909()).currency.getRawValue(clickedStack.method_7947());
        if (!world.field_9236) {
            ((CurrencyComponent) ModComponents.CURRENCY.get(user)).modify(rawValue);
        }
        return class_1271.method_22427(class_1799.field_8037);
    }

    public Optional<class_5632> method_32346(class_1799 stack) {
        return Optional.of(new CurrencyTooltipData(this.currency.getRawValue(stack.method_7947()), CurrencyItem.hasOriginalValue(stack) ? CurrencyItem.getOriginalValue(stack) : -1L));
    }

    public class_2561 method_7848() {
        return super.method_7848().method_27661().method_10862(this.NAME_STYLE);
    }

    public class_2561 method_7864(class_1799 stack) {
        return super.method_7864(stack).method_27661().method_10862(this.NAME_STYLE);
    }

    @Override // com.glisco.numismaticoverhaul.item.CurrencyItem
    public boolean wasAdjusted(class_1799 other) {
        return other.method_7909() != this;
    }

    @Override // com.glisco.numismaticoverhaul.item.CurrencyItem
    public long getValue(class_1799 stack) {
        return this.currency.getRawValue(stack.method_7947());
    }

    @Override // com.glisco.numismaticoverhaul.item.CurrencyItem
    public long[] getCombinedValue(class_1799 stack) {
        long[] values = new long[3];
        values[this.currency.ordinal()] = stack.method_7947();
        return values;
    }
}
