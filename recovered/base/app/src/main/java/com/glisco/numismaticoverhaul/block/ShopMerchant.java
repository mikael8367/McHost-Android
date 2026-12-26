package com.glisco.numismaticoverhaul.block;

import com.glisco.numismaticoverhaul.currency.CurrencyHelper;
import java.util.Arrays;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1914;
import net.minecraft.class_1915;
import net.minecraft.class_1916;
import net.minecraft.class_3222;
import net.minecraft.class_3414;
import net.minecraft.class_3417;
import net.minecraft.class_3943;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/block/ShopMerchant.class */
public class ShopMerchant implements class_1915 {
    private final ShopBlockEntity shop;
    private final boolean inexhaustible;
    private class_1916 recipeList = new class_1916();
    private class_1657 customer;

    public ShopMerchant(ShopBlockEntity blockEntity, boolean inexhaustible) {
        this.shop = blockEntity;
        this.inexhaustible = inexhaustible;
    }

    public void updateTrades() {
        this.recipeList.clear();
        this.shop.getOffers().forEach(offer -> {
            this.recipeList.add(offer.toTradeOffer(this.shop, this.inexhaustible));
        });
    }

    public void method_8259(@Nullable class_1657 customer) {
        this.customer = customer;
    }

    @Nullable
    public class_1657 method_8257() {
        return this.customer;
    }

    public class_1916 method_8264() {
        return this.recipeList;
    }

    public void method_8261(@Nullable class_1916 offers) {
        this.recipeList = offers;
    }

    public void method_8262(class_1914 offer) {
        offer.method_8244();
        if (!this.inexhaustible) {
            ShopOffer.remove(this.shop.getItems(), offer.method_8250());
            updateTrades();
            class_3222 class_3222VarMethod_8257 = method_8257();
            if (class_3222VarMethod_8257 instanceof class_3222) {
                class_3222 serverPlayer = class_3222VarMethod_8257;
                serverPlayer.field_13987.method_14364(new class_3943(serverPlayer.field_7512.field_7763, this.recipeList, 0, 0, false, false));
            }
        }
        this.shop.addCurrency(CurrencyHelper.getValue(Arrays.asList(offer.method_8246(), offer.method_8247())));
    }

    public void method_8258(class_1799 stack) {
    }

    public int method_19269() {
        return 0;
    }

    public void method_19271(int experience) {
    }

    public boolean method_19270() {
        return false;
    }

    public class_3414 method_18010() {
        return class_3417.field_14815;
    }

    public boolean method_38069() {
        return false;
    }
}
