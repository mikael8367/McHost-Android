package com.mchost.compat.timer;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;

/* JADX INFO: loaded from: base.apk:mchost-compat/reviewed-tps-timer-120.jar:com/mchost/compat/timer/ReviewedTimerInitializer.class */
public final class ReviewedTimerInitializer implements ModInitializer {
    public void onInitialize() {
        ServerLifecycleEvents.SERVER_STOPPED.register(minecraftServer -> {
            if (!TrackedTimer.stop()) {
                throw new IllegalStateException("Reviewed Timer was not captured");
            }
            System.out.println("[McHost QA] REVIEWED_TPS_TIMER_STOPPED");
        });
    }
}
