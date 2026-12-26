package com.glisco.numismaticoverhaul.mixin;

import com.glisco.numismaticoverhaul.ModComponents;
import com.glisco.numismaticoverhaul.NumismaticOverhaul;
import com.glisco.numismaticoverhaul.currency.CurrencyComponent;
import com.glisco.numismaticoverhaul.currency.CurrencyConverter;
import io.wispforest.owo.ops.ItemOps;
import java.util.List;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1937;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/mixin/ServerPlayerEntityMixin.class */
@Mixin({class_1657.class})
public class ServerPlayerEntityMixin {
    @Inject(method = {"vanishCursedItems"}, at = {@At("TAIL")})
    public void onServerDeath(CallbackInfo ci2) {
        class_1657 player = (class_1657) this;
        class_1937 world = player.method_37908();
        if (world.field_9236) {
            return;
        }
        CurrencyComponent component = (CurrencyComponent) ModComponents.CURRENCY.get(player);
        float dropPercentage = world.method_8450().method_20746(NumismaticOverhaul.MONEY_DROP_PERCENTAGE).method_20763() * 0.01f;
        int dropped = (int) (component.getValue() * dropPercentage);
        List<class_1799> stacksDropped = CurrencyConverter.getAsValidStacks(dropped);
        for (class_1799 drop : stacksDropped) {
            for (int i4 = 0; i4 < drop.method_7947(); i4++) {
                player.method_7329(ItemOps.singleCopy(drop), true, false);
            }
        }
        component.modify(-dropped);
    }
}
