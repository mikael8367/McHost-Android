package com.glisco.numismaticoverhaul.mixin;

import com.glisco.numismaticoverhaul.villagers.data.NumismaticTradeOfferExtensions;
import net.minecraft.class_1799;
import net.minecraft.class_1914;
import net.minecraft.class_1916;
import net.minecraft.class_2540;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

/* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/mixin/TradeOfferListMixin.class */
@Mixin({class_1916.class})
public class TradeOfferListMixin {
    @Inject(method = {"method_43715"}, at = {@At(value = "INVOKE", ordinal = 4, target = "Lnet/minecraft/network/PacketByteBuf;writeInt(I)Lio/netty/buffer/ByteBuf;", shift = At.Shift.AFTER)})
    private static void writeReputation(class_2540 buf, class_1914 offer, CallbackInfo ci2) {
        buf.method_10804(((NumismaticTradeOfferExtensions) offer).numismatic$getReputation());
    }

    @Inject(method = {"method_43716"}, at = {@At(value = "INVOKE", target = "Lnet/minecraft/village/TradeOffer;setSpecialPrice(I)V")}, locals = LocalCapture.CAPTURE_FAILHARD)
    private static void readReputation(class_2540 buf, CallbackInfoReturnable<class_1914> cir, class_1799 itemStack, class_1799 itemStack2, class_1799 itemStack3, boolean bl, int i4, int j, int k10, int l10, float f10, int m8, class_1914 tradeOffer) {
        ((NumismaticTradeOfferExtensions) tradeOffer).numismatic$setReputation(buf.method_10816());
    }
}
