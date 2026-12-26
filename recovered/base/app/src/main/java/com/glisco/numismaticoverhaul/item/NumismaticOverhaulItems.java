package com.glisco.numismaticoverhaul.item;

import com.glisco.numismaticoverhaul.currency.Currency;
import io.wispforest.owo.registration.reflect.ItemRegistryContainer;

/* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/item/NumismaticOverhaulItems.class */
public class NumismaticOverhaulItems implements ItemRegistryContainer {
    public static final CoinItem BRONZE_COIN = new CoinItem(Currency.BRONZE);
    public static final CoinItem SILVER_COIN = new CoinItem(Currency.SILVER);
    public static final CoinItem GOLD_COIN = new CoinItem(Currency.GOLD);
    public static final MoneyBagItem MONEY_BAG = new MoneyBagItem();
}
