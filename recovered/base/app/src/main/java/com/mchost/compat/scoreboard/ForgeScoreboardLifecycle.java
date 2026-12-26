package com.mchost.compat.scoreboard;

import net.minecraftforge.event.server.ServerStoppedEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/* JADX INFO: loaded from: base.apk:mchost-compat/reviewed-scoreboard-lifecycle-1201.jar:com/mchost/compat/scoreboard/ForgeScoreboardLifecycle.class */
@Mod("mchost_scoreboard_lifecycle")
@Mod.EventBusSubscriber(modid = "mchost_scoreboard_lifecycle", bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class ForgeScoreboardLifecycle {
    public ForgeScoreboardLifecycle() {
        System.out.println("[McHost] REVIEWED_SCOREBOARD_LIFECYCLE_CANDIDATE runtime verification pending");
    }

    @SubscribeEvent
    public static void stopped(ServerStoppedEvent serverStoppedEvent) {
        try {
            if (!TrackedScoreboardScheduler.serverStopped()) {
                System.err.println("[McHost] REVIEWED_SCOREBOARD_STOP incomplete; no successful shutdown claim");
            }
        } catch (InterruptedException e10) {
            Thread.currentThread().interrupt();
            System.err.println("[McHost] REVIEWED_SCOREBOARD_STOP interrupted; no successful shutdown claim");
        }
    }
}
