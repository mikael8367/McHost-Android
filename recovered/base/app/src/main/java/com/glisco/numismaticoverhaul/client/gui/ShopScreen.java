package com.glisco.numismaticoverhaul.client.gui;

import com.glisco.numismaticoverhaul.NumismaticOverhaul;
import com.glisco.numismaticoverhaul.block.ShopOffer;
import com.glisco.numismaticoverhaul.block.ShopScreenHandler;
import com.glisco.numismaticoverhaul.currency.CurrencyResolver;
import com.glisco.numismaticoverhaul.network.UpdateShopScreenS2CPacket;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import io.wispforest.owo.ops.TextOps;
import io.wispforest.owo.ui.base.BaseUIModelHandledScreen;
import io.wispforest.owo.ui.component.ButtonComponent;
import io.wispforest.owo.ui.component.ItemComponent;
import io.wispforest.owo.ui.component.LabelComponent;
import io.wispforest.owo.ui.component.TextureComponent;
import io.wispforest.owo.ui.container.FlowLayout;
import io.wispforest.owo.ui.container.ScrollContainer;
import io.wispforest.owo.ui.core.Component;
import io.wispforest.owo.ui.parsing.UIParsing;
import io.wispforest.owo.ui.util.UISounds;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.stream.Stream;
import net.fabricmc.fabric.api.client.rendering.v1.TooltipComponentCallback;
import net.minecraft.class_1661;
import net.minecraft.class_1703;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1836;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_342;
import net.minecraft.class_4185;
import net.minecraft.class_5250;
import net.minecraft.class_5684;
import net.minecraft.class_7923;

/* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/client/gui/ShopScreen.class */
public class ShopScreen extends BaseUIModelHandledScreen<FlowLayout, ShopScreenHandler> {
    public static final class_2960 TEXTURE = NumismaticOverhaul.id("textures/gui/shop_gui.png");
    public static final class_2960 TRADES_TEXTURE = NumismaticOverhaul.id("textures/gui/shop_gui_trades.png");
    private final List<class_4185> tabButtons;
    private final List<ShopOffer> offers;
    private Runnable afterDataUpdate;
    private Consumer<String> priceDisplay;
    private int tab;

    static {
        UIParsing.registerFactory("numismatic.fake-slot", element -> {
            return new FakeSlotComponent(class_1799.field_8037);
        });
    }

    public ShopScreen(ShopScreenHandler handler, class_1661 inventory, class_2561 title) {
        super(handler, inventory, title, FlowLayout.class, NumismaticOverhaul.id("shop"));
        this.tabButtons = new ArrayList();
        this.offers = new ArrayList();
        this.afterDataUpdate = () -> {
        };
        this.priceDisplay = s3 -> {
        };
        this.tab = 0;
        this.field_25270++;
        this.field_25268 = 5;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void build(FlowLayout rootComponent) {
        this.tabButtons.clear();
        FlowLayout leftColumn = rootComponent.childById(FlowLayout.class, "left-column");
        leftColumn.child(makeTabButton(class_1802.field_8106, false, button -> {
            selectTab(0);
        }));
        leftColumn.child(makeTabButton(class_1802.field_8687, true, button2 -> {
            selectTab(1);
        }));
        rootComponent.childById(ButtonComponent.class, "extract-button").onPress(button3 -> {
            ((ShopScreenHandler) this.field_2797).extractCurrency();
        });
        rootComponent.childById(FlowLayout.class, "transfer-button").mouseDown().subscribe((x3, y2, button4) -> {
            if (button4 != 0) {
                return false;
            }
            ((ShopScreenHandler) this.field_2797).toggleTransfer();
            UISounds.playInteractionSound();
            return true;
        });
    }

    protected boolean method_2381(double mouseX, double mouseY, int left, int top, int button) {
        ItemComponent buffer = component(ItemComponent.class, "trade-buffer");
        if (buffer == null || !buffer.isInBoundingBox(mouseX, mouseY)) {
            return super.method_2381(mouseX, mouseY, left, top, button);
        }
        return false;
    }

    public void update(UpdateShopScreenS2CPacket data) {
        class_5250 class_5250VarMethod_43471;
        class_5250 class_5250VarWithColor;
        if (this.uiAdapter == null) {
            return;
        }
        long[] storedCurrency = CurrencyResolver.splitValues(data.storedCurrency());
        component(LabelComponent.class, "bronze-count").text(class_2561.method_43470(String.valueOf(storedCurrency[0])));
        component(LabelComponent.class, "silver-count").text(class_2561.method_43470(String.valueOf(storedCurrency[1])));
        component(LabelComponent.class, "gold-count").text(class_2561.method_43470(String.valueOf(storedCurrency[2])));
        int prevOffers = this.offers.size();
        this.offers.clear();
        this.offers.addAll(data.offers());
        populateTrades(this.tab);
        if (this.tab == 1 && this.offers.size() > prevOffers) {
            ScrollContainer offersScroll = component(ScrollContainer.class, "offer-container");
            FlowLayout leftColumn = offersScroll.childById(FlowLayout.class, "first-trades-column");
            offersScroll.scrollTo((Component) leftColumn.children().get(leftColumn.children().size() - 1));
        }
        FlowLayout flowLayoutComponent = component(FlowLayout.class, "transfer-button");
        if (data.transferEnabled()) {
            class_5250VarMethod_43471 = class_2561.method_43471("gui.numismatic-overhaul.shop.transfer_tooltip.enabled");
        } else {
            class_5250VarMethod_43471 = class_2561.method_43471("gui.numismatic-overhaul.shop.transfer_tooltip.disabled");
        }
        flowLayoutComponent.tooltip(class_5250VarMethod_43471);
        LabelComponent labelComponentComponent = component(LabelComponent.class, "transfer-label");
        if (data.transferEnabled()) {
            class_5250VarWithColor = TextOps.withColor("✔", 2686911);
        } else {
            class_5250VarWithColor = TextOps.withColor("✘", 15408438);
        }
        labelComponentComponent.text(class_5250VarWithColor);
        afterDataUpdate();
    }

    public void afterDataUpdate() {
        this.afterDataUpdate.run();
    }

    private void selectTab(int index) {
        if (this.tab == index) {
            return;
        }
        if (index == 0) {
            swapBackgroundTexture(TEXTURE);
            this.field_25268 = 5;
            component(FlowLayout.class, "right-column").removeChild(component(FlowLayout.class, "trade-edit-widget"));
            this.afterDataUpdate = () -> {
            };
            this.priceDisplay = s3 -> {
            };
        } else {
            swapBackgroundTexture(TRADES_TEXTURE);
            this.field_25268 = 69420;
            FlowLayout editWidget = this.model.expandTemplate(FlowLayout.class, "trade-edit-widget", Map.of());
            ButtonComponent submitButton = editWidget.childById(ButtonComponent.class, "submit-button");
            ButtonComponent deleteButton = editWidget.childById(ButtonComponent.class, "delete-button");
            ItemComponent tradeBuffer = editWidget.childById(ItemComponent.class, "trade-buffer");
            tradeBuffer.showOverlay(true);
            tradeBuffer.mouseDown().subscribe((mouseX, mouseY, button) -> {
                ((ShopScreenHandler) this.field_2797).handleBufferClick();
                return true;
            });
            class_342 priceField = editWidget.childById(class_342.class, "price-field");
            priceField.method_1880(7);
            priceField.method_1890(s10 -> {
                return s10.matches("\\d*");
            });
            priceField.method_1863(s11 -> {
                afterDataUpdate();
                long[] price = CurrencyResolver.splitValues(s11.isBlank() ? 0L : Integer.parseInt(s11));
                component(LabelComponent.class, "offer-bronze-count").text(class_2561.method_43470(String.valueOf(price[0])));
                component(LabelComponent.class, "offer-silver-count").text(class_2561.method_43470(String.valueOf(price[1])));
                component(LabelComponent.class, "offer-gold-count").text(class_2561.method_43470(String.valueOf(price[2])));
            });
            submitButton.onPress(button2 -> {
                ((ShopScreenHandler) this.field_2797).createOffer(Integer.parseInt(priceField.method_1882()));
            });
            deleteButton.onPress(button3 -> {
                ((ShopScreenHandler) this.field_2797).deleteOffer();
            });
            Objects.requireNonNull(priceField);
            this.priceDisplay = priceField::method_1852;
            this.afterDataUpdate = () -> {
                String priceText = priceField.method_1882();
                class_1799 bufferStack = ((ShopScreenHandler) this.field_2797).getBufferStack();
                boolean hasOffer = hasOfferFor(bufferStack);
                submitButton.field_22763 = !priceText.isBlank() && Integer.parseInt(priceText) > 0 && !bufferStack.method_7960() && (this.offers.size() < 24 || hasOffer);
                deleteButton.field_22763 = hasOffer;
                tradeBuffer.stack(bufferStack);
                if (!bufferStack.method_7960()) {
                    ArrayList<class_5684> tooltip = new ArrayList<>();
                    Stream map = bufferStack.method_7950(this.field_22787.field_1724, this.field_22787.field_1690.field_1827 ? class_1836.field_41071 : class_1836.field_41070).stream().map((v0) -> {
                        return v0.method_30937();
                    }).map(class_5684::method_32662);
                    Objects.requireNonNull(tooltip);
                    map.forEach((v1) -> {
                        r1.add(v1);
                    });
                    bufferStack.method_32347().ifPresent(data -> {
                        class_5684 fabricComponent = ((TooltipComponentCallback) TooltipComponentCallback.EVENT.invoker()).getComponent(data);
                        tooltip.add(1, (class_5684) Objects.requireNonNullElseGet(fabricComponent, () -> {
                            return class_5684.method_32663(data);
                        }));
                    });
                    tradeBuffer.tooltip(tooltip);
                    return;
                }
                tradeBuffer.tooltip((List) null);
            };
            component(FlowLayout.class, "right-column").child(0, editWidget);
        }
        populateTrades(index);
        int i4 = 0;
        while (i4 < this.tabButtons.size()) {
            this.tabButtons.get(i4).field_22763 = i4 != index;
            i4++;
        }
        this.tab = index;
    }

    private boolean hasOfferFor(class_1799 stack) {
        return this.offers.stream().anyMatch(offer -> {
            return class_1799.method_7973(stack, offer.getSellStack());
        });
    }

    private void populateTrades(int tab) {
        FlowLayout firstColumn = component(FlowLayout.class, "first-trades-column");
        FlowLayout secondColumn = (FlowLayout) component(FlowLayout.class, "second-trades-column");
        firstColumn.clearChildren();
        secondColumn.clearChildren();
        if (tab == 0) {
            return;
        }
        for (int i4 = 0; i4 < this.offers.size(); i4++) {
            int offerIndex = i4;
            ShopOffer offer = this.offers.get(offerIndex);
            FlowLayout component = this.model.expandTemplate(FlowLayout.class, "trade-button", Map.of(InAppPurchaseMetaData.KEY_PRICE, String.valueOf(offer.getPrice())));
            component.childById(ItemComponent.class, "item-display").stack(offer.getSellStack());
            component.childById(ButtonComponent.class, "trade-button").onPress(button -> {
                ((ShopScreenHandler) this.field_2797).loadOffer(offerIndex);
                this.priceDisplay.accept(String.valueOf(offer.getPrice()));
            });
            (i4 % 2 == 0 ? firstColumn : secondColumn).child(component);
        }
    }

    private void swapBackgroundTexture(class_2960 newTexture) {
        FlowLayout background = component(FlowLayout.class, "background");
        background.removeChild((Component) background.children().get(0));
        background.child(0, this.model.expandTemplate(TextureComponent.class, "background-texture", Map.of("texture", newTexture.toString())));
    }

    private FlowLayout makeTabButton(class_1792 icon, boolean active, Consumer<ButtonComponent> onPress) {
        FlowLayout buttonContainer = this.model.expandTemplate(FlowLayout.class, "tab-button", Map.of("icon-item", class_7923.field_41178.method_10221(icon).toString()));
        class_4185 class_4185Var = (ButtonComponent) buttonContainer.childById(ButtonComponent.class, "tab-button");
        this.tabButtons.add(class_4185Var);
        ((ButtonComponent) class_4185Var).field_22763 = active;
        class_4185Var.onPress(onPress);
        return buttonContainer;
    }

    public int tab() {
        return this.tab;
    }

    /* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/client/gui/ShopScreen$FakeSlotComponent.class */
    public static class FakeSlotComponent extends ItemComponent {
        protected FakeSlotComponent(class_1799 stack) {
            super(stack);
        }

        public boolean shouldDrawTooltip(double mouseX, double mouseY) {
            class_1703 screenHandler = class_310.method_1551().field_1724.field_7512;
            return (screenHandler == null || screenHandler.method_34255().method_7960()) && super.shouldDrawTooltip(mouseX, mouseY);
        }
    }
}
