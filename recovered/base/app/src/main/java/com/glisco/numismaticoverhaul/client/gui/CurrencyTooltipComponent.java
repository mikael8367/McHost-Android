package com.glisco.numismaticoverhaul.client.gui;

import com.glisco.numismaticoverhaul.currency.CurrencyConverter;
import com.glisco.numismaticoverhaul.item.CurrencyTooltipData;
import com.unity3d.services.UnityAdsConstants;
import io.wispforest.owo.ops.ItemOps;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.stream.Stream;
import net.minecraft.class_124;
import net.minecraft.class_1799;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_4597;
import net.minecraft.class_5684;
import org.joml.Matrix4f;

/* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/client/gui/CurrencyTooltipComponent.class */
public class CurrencyTooltipComponent implements class_5684 {
    private final CurrencyTooltipData data;
    private int widthCache = -1;
    private final List<class_2561> text = new ArrayList();

    public CurrencyTooltipComponent(CurrencyTooltipData data) {
        this.data = data;
        if (data.original()[0] != -1) {
            CurrencyConverter.getAsItemStackList(data.original()).forEach(stack -> {
                this.text.add(createPlaceholder(stack.method_7947()));
            });
            this.text.add(class_2561.method_30163(" "));
        }
        CurrencyConverter.getAsItemStackList(data.value()).forEach(stack2 -> {
            this.text.add(createPlaceholder(stack2.method_7947()));
        });
    }

    public int method_32661() {
        return 10 * this.text.size();
    }

    public int method_32664(class_327 textRenderer) {
        if (this.widthCache == -1) {
            Stream<class_2561> stream = this.text.stream();
            Objects.requireNonNull(textRenderer);
            this.widthCache = textRenderer.method_27525(stream.max(Comparator.comparingInt((v1) -> {
                return r3.method_27525(v1);
            })).orElse(class_2561.method_30163("")));
        }
        return this.widthCache;
    }

    public void method_32665(class_327 textRenderer, int x3, int y2, Matrix4f matrix4f, class_4597.class_4598 immediate) {
        for (int i4 = 0; i4 < this.text.size(); i4++) {
            textRenderer.method_30882(this.text.get(i4), x3, y2 + (i4 * 10), -1, true, matrix4f, immediate, class_327.class_6415.field_33993, 0, 15728880);
        }
    }

    public void method_32666(class_327 textRenderer, int x3, int y2, class_332 context) {
        List<class_1799> originalCoins = this.data.original()[0] != -1 ? CurrencyConverter.getAsItemStackList(this.data.original()) : new ArrayList<>();
        List<class_1799> coins = CurrencyConverter.getAsItemStackList(this.data.value());
        for (int i4 = 0; i4 < originalCoins.size(); i4++) {
            context.method_25290(new class_2960("textures/gui/container/villager2.png"), x3 + (originalCoins.get(i4).method_7947() > 9 ? 14 : 11), y2 + 3, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 176.0f, 9, 2, 512, 256);
            context.method_51445(ItemOps.singleCopy(originalCoins.get(i4)), x3 - 4, (y2 - 5) + (i4 * 10));
        }
        for (int i10 = 0; i10 < coins.size(); i10++) {
            context.method_51445(ItemOps.singleCopy(coins.get(i10)), x3 - 4, (y2 - 5) + (i10 * 10) + (originalCoins.size() == 0 ? 0 : 10 + (originalCoins.size() * 10)));
        }
    }

    private static class_2561 createPlaceholder(int count) {
        String placeholder = "§7   " + count + " ";
        return class_2561.method_43470(placeholder).method_27692(class_124.field_1080);
    }
}
