package com.glisco.numismaticoverhaul.currency;

import com.glisco.numismaticoverhaul.NumismaticOverhaul;
import com.glisco.numismaticoverhaul.item.MoneyBagItem;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import java.util.function.Consumer;
import net.minecraft.class_117;
import net.minecraft.class_1799;
import net.minecraft.class_3518;
import net.minecraft.class_3532;
import net.minecraft.class_47;
import net.minecraft.class_5338;
import net.minecraft.class_5341;
import net.minecraft.class_79;
import net.minecraft.class_85;

/* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/currency/MoneyBagLootEntry.class */
public class MoneyBagLootEntry extends class_85 {
    private final int min;
    private final int max;

    private MoneyBagLootEntry(int min, int max, int weight, int quality, class_5341[] conditions, class_117[] functions) {
        super(weight, quality, conditions, functions);
        this.min = min;
        this.max = max;
    }

    protected void method_433(Consumer<class_1799> lootConsumer, class_47 context) {
        int value = class_3532.method_15395(context.method_294(), this.min, this.max);
        if (value == 0) {
            return;
        }
        lootConsumer.accept(MoneyBagItem.createCombined(CurrencyResolver.splitValues(value)));
    }

    public static class_85.class_86<?> builder(int min, int max) {
        return method_434((weight, quality, conditions, functions) -> {
            return new MoneyBagLootEntry(min, max, weight, quality, conditions, functions);
        });
    }

    public class_5338 method_29318() {
        return NumismaticOverhaul.MONEY_BAG_ENTRY;
    }

    /* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/currency/MoneyBagLootEntry$Serializer.class */
    public static class Serializer extends class_85.class_90<MoneyBagLootEntry> {
        public /* bridge */ /* synthetic */ class_79 method_424(JsonObject jsonObject, JsonDeserializationContext jsonDeserializationContext, class_5341[] class_5341VarArr) {
            return super.method_441(jsonObject, jsonDeserializationContext, class_5341VarArr);
        }

        public /* bridge */ /* synthetic */ Object method_517(JsonObject jsonObject, JsonDeserializationContext jsonDeserializationContext) {
            return super.method_29319(jsonObject, jsonDeserializationContext);
        }

        public /* bridge */ /* synthetic */ void method_516(JsonObject jsonObject, Object obj, JsonSerializationContext jsonSerializationContext) {
            super.method_29320(jsonObject, (class_79) obj, jsonSerializationContext);
        }

        /* JADX INFO: renamed from: addEntryFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public void method_422(JsonObject jsonObject, MoneyBagLootEntry moneyBagLootEntry, JsonSerializationContext jsonSerializationContext) {
            super.method_442(jsonObject, moneyBagLootEntry, jsonSerializationContext);
            jsonObject.addProperty("min", Integer.valueOf(moneyBagLootEntry.min));
            jsonObject.addProperty("max", Integer.valueOf(moneyBagLootEntry.max));
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: fromJson, reason: merged with bridge method [inline-methods] */
        public MoneyBagLootEntry method_443(JsonObject jsonObject, JsonDeserializationContext jsonDeserializationContext, int i4, int j, class_5341[] lootConditions, class_117[] lootFunctions) {
            int mix = class_3518.method_15282(jsonObject, "min", 0);
            int max = class_3518.method_15260(jsonObject, "max");
            return new MoneyBagLootEntry(mix, max, i4, j, lootConditions, lootFunctions);
        }
    }
}
