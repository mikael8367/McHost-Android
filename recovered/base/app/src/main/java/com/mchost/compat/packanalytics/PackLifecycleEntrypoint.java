package com.mchost.compat.packanalytics;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;

/* JADX INFO: loaded from: base.apk:mchost-compat/pack-scheduler-1211.jar:com/mchost/compat/packanalytics/PackLifecycleEntrypoint.class */
public final class PackLifecycleEntrypoint implements ModInitializer {
    public void onInitialize() {
        ServerLifecycleEvents.SERVER_STOPPED.register(minecraftServer -> {
            try {
                System.out.println("[McHost] PACK_SCHEDULER_SHUTDOWN owned=" + ScheduledTaskLifecycle.shutdownOwned(25000L) + " graceful=true");
            } catch (InterruptedException e10) {
                Thread.currentThread().interrupt();
                System.out.println("[McHost] PACK_SCHEDULER_SHUTDOWN unverified=interrupted");
            }
        });
    }
}
