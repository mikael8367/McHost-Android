package com.glisco.numismaticoverhaul.mixin;

import com.glisco.numismaticoverhaul.villagers.json.VillagerTradesHandler;
import java.util.Collections;
import java.util.List;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/mixin/ServerWorldMixin.class */
@Mixin({class_3218.class})
public class ServerWorldMixin {
    @Inject(method = {"onPlayerConnected"}, at = {@At("TAIL")})
    public void playerConnect(class_3222 player, CallbackInfo ci2) {
        VillagerTradesHandler.broadcastErrors((List<class_3222>) Collections.singletonList(player));
    }
}
