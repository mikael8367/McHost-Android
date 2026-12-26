package com.glisco.numismaticoverhaul.mixin;

import com.glisco.numismaticoverhaul.NumismaticOverhaul;
import com.glisco.numismaticoverhaul.item.NumismaticOverhaulItems;
import net.minecraft.class_1282;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1309;
import net.minecraft.class_1799;
import net.minecraft.class_1937;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/mixin/LivingEntityMixin.class */
@Mixin({class_1309.class})
public abstract class LivingEntityMixin extends class_1297 {
    public LivingEntityMixin(class_1299<?> type, class_1937 world) {
        super(type, world);
    }

    @Inject(method = {"dropLoot"}, at = {@At("TAIL")})
    public void injectCoins(class_1282 source, boolean causedByPlayer, CallbackInfo ci2) {
        if (method_5864().method_20210(NumismaticOverhaul.THE_BOURGEOISIE)) {
            if (this.field_5974.method_43057() > 0.5f) {
                method_5775(new class_1799(NumismaticOverhaulItems.BRONZE_COIN, this.field_5974.method_39332(9, 35)));
            }
            if (this.field_5974.method_43057() > 0.2f) {
                method_5775(new class_1799(NumismaticOverhaulItems.SILVER_COIN));
            }
        }
    }
}
