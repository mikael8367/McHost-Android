package com.glisco.numismaticoverhaul.client;

import com.glisco.numismaticoverhaul.NumismaticOverhaul;
import com.glisco.numismaticoverhaul.block.NumismaticOverhaulBlocks;
import com.glisco.numismaticoverhaul.client.gui.CurrencyTooltipComponent;
import com.glisco.numismaticoverhaul.client.gui.PiggyBankScreen;
import com.glisco.numismaticoverhaul.client.gui.PurseLayerElement;
import com.glisco.numismaticoverhaul.client.gui.ShopScreen;
import com.glisco.numismaticoverhaul.item.CurrencyTooltipData;
import com.glisco.numismaticoverhaul.item.NumismaticOverhaulItems;
import com.glisco.numismaticoverhaul.mixin.LayerInstanceAccessor;
import com.unity3d.services.UnityAdsConstants;
import io.wispforest.owo.ui.container.StackLayout;
import io.wispforest.owo.ui.core.Component;
import io.wispforest.owo.ui.core.OwoUIDrawContext;
import io.wispforest.owo.ui.core.Positioning;
import io.wispforest.owo.ui.core.Sizing;
import io.wispforest.owo.ui.layers.Layers;
import java.util.List;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.rendering.v1.TooltipComponentCallback;
import net.minecraft.class_2960;
import net.minecraft.class_339;
import net.minecraft.class_344;
import net.minecraft.class_3929;
import net.minecraft.class_481;
import net.minecraft.class_490;
import net.minecraft.class_492;
import net.minecraft.class_5272;
import net.minecraft.class_5616;

/* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/client/NumismaticOverhaulClient.class */
@Environment(EnvType.CLIENT)
public class NumismaticOverhaulClient implements ClientModInitializer {
    public void onInitializeClient() {
        class_3929.method_17542(NumismaticOverhaul.SHOP_SCREEN_HANDLER_TYPE, ShopScreen::new);
        class_3929.method_17542(NumismaticOverhaul.PIGGY_BANK_SCREEN_HANDLER_TYPE, PiggyBankScreen::new);
        class_5272.method_27879(NumismaticOverhaulItems.BRONZE_COIN, new class_2960("coins"), (stack, world, entity, seed) -> {
            return stack.method_7947() / 100.0f;
        });
        class_5272.method_27879(NumismaticOverhaulItems.SILVER_COIN, new class_2960("coins"), (stack2, world2, entity2, seed2) -> {
            return stack2.method_7947() / 100.0f;
        });
        class_5272.method_27879(NumismaticOverhaulItems.GOLD_COIN, new class_2960("coins"), (stack3, world3, entity3, seed3) -> {
            return stack3.method_7947() / 100.0f;
        });
        class_5272.method_27879(NumismaticOverhaulItems.MONEY_BAG, new class_2960("size"), (stack4, world4, entity4, seed4) -> {
            long[] values = NumismaticOverhaulItems.MONEY_BAG.getCombinedValue(stack4);
            if (values.length < 3) {
                return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            }
            if (values[2] > 0) {
                return 1.0f;
            }
            if (values[1] > 0) {
                return 0.5f;
            }
            return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        });
        TooltipComponentCallback.EVENT.register(data -> {
            if (!(data instanceof CurrencyTooltipData)) {
                return null;
            }
            CurrencyTooltipData currencyData = (CurrencyTooltipData) data;
            return new CurrencyTooltipComponent(currencyData);
        });
        class_5616.method_32144(NumismaticOverhaulBlocks.Entities.SHOP, ShopBlockEntityRender::new);
        Layers.add(PurseLayerContainer::new, new PurseLayerElement((instance, component, xOffset, yOffset) -> {
            instance.aggressivePositioning = true;
            ((LayerInstanceAccessor) instance).numismatic$getLayoutUpdaters().add(() -> {
                if (instance.screen.method_47424()) {
                    component.positioning(Positioning.absolute(instance.screen.owo$getRootX() + xOffset + 11, instance.screen.owo$getRootY() + yOffset + 33));
                } else {
                    component.positioning(Positioning.absolute(-50, -50));
                }
            });
        }), new Class[]{class_481.class});
        Layers.add(PurseLayerContainer::new, new PurseLayerElement((instance2, component2, xOffset2, yOffset2) -> {
            instance2.aggressivePositioning = true;
            ((LayerInstanceAccessor) instance2).numismatic$getLayoutUpdaters().add(() -> {
                class_339 recipeBookButton = instance2.queryWidget($ -> {
                    return $ instanceof class_344;
                });
                if (recipeBookButton == null) {
                    return;
                }
                component2.positioning(Positioning.absolute(recipeBookButton.method_46426() + xOffset2 + NumismaticOverhaul.CONFIG.pursePositionX(), recipeBookButton.method_46427() + yOffset2 + NumismaticOverhaul.CONFIG.pursePositionY()));
            });
        }), new Class[]{class_490.class});
        Layers.add(PurseLayerContainer::new, new PurseLayerElement((instance3, component3, xOffset3, yOffset3) -> {
            instance3.alignComponentToHandledScreenCoordinates(component3, 232 + xOffset3, 33 + yOffset3);
        }), new Class[]{class_492.class});
    }

    /* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/client/NumismaticOverhaulClient$PurseLayerContainer.class */
    private static class PurseLayerContainer extends StackLayout {
        protected PurseLayerContainer(Sizing horizontalSizing, Sizing verticalSizing) {
            super(horizontalSizing, verticalSizing);
        }

        protected void drawChildren(OwoUIDrawContext context, int mouseX, int mouseY, float partialTicks, float delta, List<Component> children) {
            context.method_51448().method_22903();
            context.method_51448().method_46416(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 300.0f);
            super.drawChildren(context, mouseX, mouseY, partialTicks, delta, children);
            context.method_51448().method_22909();
        }
    }
}
