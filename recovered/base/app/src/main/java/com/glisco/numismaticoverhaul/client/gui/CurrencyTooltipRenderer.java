package com.glisco.numismaticoverhaul.client.gui;

import com.glisco.numismaticoverhaul.currency.CurrencyConverter;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_124;
import net.minecraft.class_1799;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_332;

/* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/client/gui/CurrencyTooltipRenderer.class */
public class CurrencyTooltipRenderer {
    public static void renderTooltip(long value, class_332 context, class_2561 title, int x3, int y2) {
        List<class_2561> tooltip = new ArrayList<>();
        tooltip.add(title);
        int y10 = y2 + 10;
        List<class_1799> coins = CurrencyConverter.getAsItemStackList(value);
        context.method_51448().method_46416(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 500.0f);
        for (int i4 = 0; i4 < coins.size(); i4++) {
            renderStack(context, coins.get(i4), tooltip, i4, x3, y10);
        }
        context.method_51448().method_46416(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -500.0f);
        if (tooltip.size() == 1) {
            tooltip.add(class_2561.method_43471("numismatic-overhaul.empty").method_27692(class_124.field_1080));
        }
        context.method_51434(class_310.method_1551().field_1772, tooltip, x3, y10 - 15);
    }

    private static void renderStack(class_332 context, class_1799 stack, List<class_2561> tooltip, int index, int x3, int y2) {
        tooltip.add(createPlaceholder(String.valueOf(stack.method_7947())));
        class_1799 toRender = stack.method_7972();
        toRender.method_7939(1);
        int localX = x3 + 8;
        int localY = y2 - ((2 - index) * 10);
        context.method_51445(toRender, localX, localY);
    }

    private static class_2561 createPlaceholder(String text) {
        String placeholder = "§7   " + text + " ";
        return class_2561.method_30163(placeholder);
    }
}
