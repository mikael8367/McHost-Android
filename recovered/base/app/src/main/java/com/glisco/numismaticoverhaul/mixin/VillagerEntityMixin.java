package com.glisco.numismaticoverhaul.mixin;

import com.glisco.numismaticoverhaul.villagers.data.NumismaticTradeOfferExtensions;
import net.minecraft.class_1294;
import net.minecraft.class_1299;
import net.minecraft.class_1646;
import net.minecraft.class_1657;
import net.minecraft.class_1937;
import net.minecraft.class_3988;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/mixin/VillagerEntityMixin.class */
@Mixin({class_1646.class})
public abstract class VillagerEntityMixin extends class_3988 {
    @Shadow
    public abstract int method_20594(class_1657 class_1657Var);

    public VillagerEntityMixin(class_1299<? extends class_3988> entityType, class_1937 world) {
        super(entityType, world);
    }

    @Inject(method = {"prepareOffersFor"}, at = {@At("TAIL")})
    private void captureReputation(class_1657 player, CallbackInfo ci2) {
        int iMethod_5578;
        int reputation = method_20594(player);
        if (player.method_6059(class_1294.field_18980)) {
            iMethod_5578 = (player.method_6112(class_1294.field_18980).method_5578() + 1) * 10;
        } else {
            iMethod_5578 = 0;
        }
        int adjustedReputation = reputation + iMethod_5578;
        method_8264().forEach(offer -> {
            ((NumismaticTradeOfferExtensions) offer).numismatic$setReputation(adjustedReputation);
        });
    }
}
