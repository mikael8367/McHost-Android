package com.mchost.compat.timer.mixin;

import com.mchost.compat.timer.ReviewedTimerGuard;
import com.mchost.compat.timer.TrackedTimer;
import java.util.Timer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/* JADX INFO: loaded from: base.apk:mchost-compat/reviewed-tps-timer-120.jar:com/mchost/compat/timer/mixin/ReviewedTimerMixin.class */
@Mixin(targets = {"me.obsilabor.tpshud.server.TpsHudFabricServer"}, remap = false)
public abstract class ReviewedTimerMixin {
    @Redirect(method = {"onInitializeServer$lambda$0"}, at = @At(value = "NEW", target = "java/util/Timer"), require = 1, expect = 1, allow = 1, remap = false)
    private static Timer mchostReviewedTimer() {
        ReviewedTimerGuard.verify();
        return TrackedTimer.create();
    }
}
