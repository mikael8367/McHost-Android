package com.glisco.numismaticoverhaul.client.gui;

import com.glisco.numismaticoverhaul.ModComponents;
import com.glisco.numismaticoverhaul.NumismaticOverhaul;
import com.glisco.numismaticoverhaul.currency.Currency;
import com.glisco.numismaticoverhaul.currency.CurrencyComponent;
import com.glisco.numismaticoverhaul.currency.CurrencyResolver;
import com.glisco.numismaticoverhaul.item.CurrencyTooltipData;
import com.glisco.numismaticoverhaul.network.RequestPurseActionC2SPacket;
import com.unity3d.services.UnityAdsConstants;
import io.wispforest.owo.ui.component.ButtonComponent;
import io.wispforest.owo.ui.component.LabelComponent;
import io.wispforest.owo.ui.container.StackLayout;
import io.wispforest.owo.ui.core.Component;
import io.wispforest.owo.ui.layers.Layer;
import io.wispforest.owo.ui.parsing.UIModelLoader;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.LongSupplier;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_437;
import net.minecraft.class_5251;
import net.minecraft.class_5684;
import org.apache.commons.lang3.mutable.MutableInt;
import org.apache.commons.lang3.mutable.MutableObject;

/* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/client/gui/PurseLayerElement.class */
public class PurseLayerElement<S extends class_437> implements Consumer<Layer<S, StackLayout>.Instance> {
    private final AlignmentFunction<S> alignmentFunction;

    /* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/client/gui/PurseLayerElement$AlignmentFunction.class */
    @FunctionalInterface
    public interface AlignmentFunction<S extends class_437> {
        void align(Layer<S, StackLayout>.Instance instance, Component component, int i4, int i10);
    }

    public PurseLayerElement(AlignmentFunction<S> alignmentFunction) {
        this.alignmentFunction = alignmentFunction;
    }

    @Override // java.util.function.Consumer
    public void accept(Layer<S, StackLayout>.Instance instance) {
        int x3 = NumismaticOverhaul.CONFIG.pursePositionX();
        int y2 = NumismaticOverhaul.CONFIG.pursePositionY();
        StackLayout popup = UIModelLoader.get(NumismaticOverhaul.id("purse")).expandTemplate(StackLayout.class, "popup", Map.of());
        this.alignmentFunction.align(instance, popup, x3 - 30, y2 + 15);
        MutableObject<LongSupplier> total = new MutableObject<>();
        MutableInt goldCount = configureSelector(popup.childById(LabelComponent.class, "gold-count"), popup.childById(ButtonComponent.class, "gold-increment"), popup.childById(ButtonComponent.class, "gold-decrement"), Currency.GOLD, total);
        MutableInt silverCount = configureSelector(popup.childById(LabelComponent.class, "silver-count"), popup.childById(ButtonComponent.class, "silver-increment"), popup.childById(ButtonComponent.class, "silver-decrement"), Currency.SILVER, total);
        MutableInt bronzeCount = configureSelector(popup.childById(LabelComponent.class, "bronze-count"), popup.childById(ButtonComponent.class, "bronze-increment"), popup.childById(ButtonComponent.class, "bronze-decrement"), Currency.BRONZE, total);
        total.setValue(() -> {
            return value(bronzeCount, silverCount, goldCount);
        });
        popup.childById(ButtonComponent.class, "extract-button").onPress($ -> {
            long value = value(bronzeCount, silverCount, goldCount);
            if (class_437.method_25442() && class_437.method_25441()) {
                NumismaticOverhaul.CHANNEL.clientHandle().send(RequestPurseActionC2SPacket.extractAll());
                return;
            }
            if (value > 0) {
                NumismaticOverhaul.CHANNEL.clientHandle().send(RequestPurseActionC2SPacket.extract(value));
                ((CurrencyComponent) ModComponents.CURRENCY.get(class_310.method_1551().field_1724)).silentModify(-value);
                adjust(((LongSupplier) total.getValue()).getAsLong(), bronzeCount, Currency.BRONZE, 0, popup.childById(LabelComponent.class, "bronze-count"));
                adjust(((LongSupplier) total.getValue()).getAsLong(), silverCount, Currency.SILVER, 0, popup.childById(LabelComponent.class, "silver-count"));
                adjust(((LongSupplier) total.getValue()).getAsLong(), goldCount, Currency.GOLD, 0, popup.childById(LabelComponent.class, "gold-count"));
            }
        });
        ButtonComponent button = UIModelLoader.get(NumismaticOverhaul.id("purse")).expandTemplate(ButtonComponent.class, "button", Map.of());
        instance.adapter.rootComponent.child(button);
        this.alignmentFunction.align(instance, button, x3, y2);
        button.onPress(buttonComponent -> {
            if (popup.hasParent()) {
                popup.remove();
            } else {
                instance.adapter.rootComponent.child(popup);
            }
        });
        ScreenEvents.afterRender(instance.screen).register((screen, drawContext, mouseX, mouseY, tickDelta) -> {
            CurrencyComponent comp = (CurrencyComponent) ModComponents.CURRENCY.get(class_310.method_1551().field_1724);
            button.tooltip(List.of(class_5684.method_32662(class_2561.method_43471("gui.numismatic-overhaul.purse_title").method_10862(class_2583.field_24360.method_27703(class_5251.method_27717(Currency.GOLD.getNameColor()))).method_30937()), new CurrencyTooltipComponent(new CurrencyTooltipData(comp.getValue(), -1L))));
        });
    }

    private static MutableInt configureSelector(LabelComponent display, ButtonComponent incrementButton, ButtonComponent decrementButton, Currency currency, MutableObject<LongSupplier> totalSupplier) {
        MutableInt value = new MutableInt();
        incrementButton.onPress($ -> {
            adjust(((LongSupplier) totalSupplier.getValue()).getAsLong(), value, currency, class_437.method_25442() ? 10 : 1, display);
        });
        decrementButton.onPress($2 -> {
            adjust(((LongSupplier) totalSupplier.getValue()).getAsLong(), value, currency, class_437.method_25442() ? -10 : -1, display);
        });
        return value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void adjust(long selectedTotal, MutableInt value, Currency currency, int adjustBy, LabelComponent display) {
        long total = ((CurrencyComponent) ModComponents.CURRENCY.get(class_310.method_1551().field_1724)).getValue();
        long stepSize = currency.getRawValue(1L);
        long by = Math.min(adjustBy, (total - selectedTotal) / stepSize);
        value.setValue(Float.valueOf(class_3532.method_15363(((long) value.intValue()) + by, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, Math.min(total / stepSize, 99L))));
        display.text(class_2561.method_43470(String.valueOf(value.getValue())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long value(MutableInt bronze, MutableInt silver, MutableInt gold) {
        return CurrencyResolver.combineValues(new long[]{bronze.intValue(), silver.intValue(), gold.intValue()});
    }
}
