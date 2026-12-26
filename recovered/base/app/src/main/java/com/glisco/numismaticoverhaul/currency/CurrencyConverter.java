package com.glisco.numismaticoverhaul.currency;

import com.glisco.numismaticoverhaul.item.NumismaticOverhaulItems;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.minecraft.class_1799;

/* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/currency/CurrencyConverter.class */
public class CurrencyConverter {
    public static class_1799[] getAsItemStackArray(long value) {
        class_1799[] output = {null, null, null};
        long[] values = CurrencyResolver.splitValues(value);
        output[2] = new class_1799(NumismaticOverhaulItems.GOLD_COIN, asInt(values[2]));
        output[1] = new class_1799(NumismaticOverhaulItems.SILVER_COIN, asInt(values[1]));
        output[0] = new class_1799(NumismaticOverhaulItems.BRONZE_COIN, asInt(values[0]));
        return output;
    }

    public static List<class_1799> getAsItemStackList(long value) {
        List<class_1799> list = new ArrayList<>();
        Arrays.stream(getAsItemStackArray(value)).forEach(itemStack -> {
            if (itemStack.method_7947() != 0) {
                list.add(0, itemStack);
            }
        });
        return list;
    }

    public static List<class_1799> getAsItemStackList(long[] values) {
        List<class_1799> list = new ArrayList<>();
        for (int i4 = 0; i4 < values.length; i4++) {
            if (values[i4] > 0) {
                list.add(0, new class_1799(Currency.values()[i4], asInt(values[i4])));
            }
        }
        return list;
    }

    public static int getRequiredCurrencyTypes(long value) {
        return splitAtMaxCount(getAsItemStackList(value)).size();
    }

    public static List<class_1799> splitAtMaxCount(List<class_1799> input) {
        List<class_1799> output = new ArrayList<>();
        for (class_1799 stack : input) {
            if (stack.method_7947() <= stack.method_7914()) {
                output.add(stack);
            } else {
                for (int i4 = 0; i4 < stack.method_7947() / stack.method_7914(); i4++) {
                    class_1799 copy = stack.method_7972();
                    copy.method_7939(stack.method_7914());
                    output.add(copy);
                }
                class_1799 copy2 = stack.method_7972();
                copy2.method_7939(stack.method_7947() % stack.method_7914());
                output.add(copy2);
            }
        }
        return output;
    }

    public static List<class_1799> getAsValidStacks(long value) {
        return splitAtMaxCount(getAsItemStackList(value));
    }

    public static List<class_1799> getAsValidStacks(long[] values) {
        return splitAtMaxCount(getAsItemStackList(values));
    }

    public static int asInt(long value) {
        if (value > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) value;
    }
}
