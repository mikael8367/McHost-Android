package com.glisco.numismaticoverhaul.currency;

import com.glisco.numismaticoverhaul.item.CurrencyItem;
import com.glisco.numismaticoverhaul.item.MoneyBagItem;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_2487;

/* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/currency/CurrencyHelper.class */
public class CurrencyHelper {
    public static long getMoneyInInventory(class_1657 player, boolean remove) {
        long value = 0;
        for (int i4 = 0; i4 < player.method_31548().method_5439(); i4++) {
            class_1799 stack = player.method_31548().method_5438(i4);
            if (!isCombined(stack)) {
                CurrencyItem currencyItemMethod_7909 = stack.method_7909();
                if (currencyItemMethod_7909 instanceof CurrencyItem) {
                    CurrencyItem currencyItem = currencyItemMethod_7909;
                    value += currencyItem.getValue(stack);
                    if (remove) {
                        player.method_31548().method_7378(stack);
                    }
                }
            }
        }
        return value;
    }

    public static int getValue(List<class_1799> stacks) {
        return stacks.stream().mapToInt(stack -> {
            if (stack == null || isCombined(stack)) {
                return 0;
            }
            CurrencyItem currencyItemMethod_7909 = stack.method_7909();
            if (!(currencyItemMethod_7909 instanceof CurrencyItem)) {
                return 0;
            }
            CurrencyItem currencyItem = currencyItemMethod_7909;
            return (int) currencyItem.getValue(stack);
        }).sum();
    }

    public static void offerAsCoins(class_1657 player, long value) {
        for (class_1799 itemStack : CurrencyConverter.getAsValidStacks(value)) {
            player.method_31548().method_7398(itemStack);
        }
    }

    public static boolean deductFromInventory(class_1657 player, long value) {
        long presentInInventory = getMoneyInInventory(player, false);
        if (presentInInventory < value) {
            return false;
        }
        getMoneyInInventory(player, true);
        offerAsCoins(player, presentInInventory - value);
        return true;
    }

    public static List<class_1799> getAsStacks(long value, int maxStacks) {
        List<class_1799> stacks = new ArrayList<>();
        List<class_1799> rawStacks = CurrencyConverter.getAsValidStacks(value);
        if (rawStacks.size() <= maxStacks) {
            stacks.addAll(rawStacks);
        } else {
            stacks.add(MoneyBagItem.create(value));
        }
        return stacks;
    }

    public static class_1799 getClosest(long value) {
        long[] values = CurrencyResolver.splitValues(value);
        for (int i4 = 0; i4 < 2 && values[i4 + 1] != 0; i4++) {
            int i10 = i4 + 1;
            values[i10] = values[i10] + ((long) Math.round(values[i4] / 100.0f));
            values[i4] = 0;
        }
        return CurrencyConverter.getAsItemStackList(CurrencyResolver.combineValues(values)).get(0);
    }

    public static long[] getFromNbt(class_2487 nbt, String key) {
        if (nbt.method_10573(key, 12)) {
            return (long[]) nbt.method_10565(key).clone();
        }
        if (!nbt.method_10573(key, 11)) {
            return new long[0];
        }
        int[] intArray = nbt.method_10561(key);
        long[] longArray = new long[intArray.length];
        for (int i4 = 0; i4 < intArray.length; i4++) {
            longArray[i4] = intArray[i4];
        }
        return longArray;
    }

    private static boolean isCombined(class_1799 stack) {
        return stack.method_7985() && stack.method_7969().method_10573("Combined", 1);
    }
}
