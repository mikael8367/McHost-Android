package com.mchost.compat.chunk;

import java.lang.reflect.Field;
import java.util.concurrent.ExecutorService;
import net.minecraftforge.event.server.ServerStoppedEvent;
import net.minecraftforge.event.server.ServerStoppingEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/* JADX INFO: loaded from: base.apk:mchost-compat/chunk-requests-canary-1201.jar:com/mchost/compat/chunk/ForgeChunkRequestInitializer.class */
@Mod("mchost_chunk_request_lifecycle")
@Mod.EventBusSubscriber(modid = "mchost_chunk_request_lifecycle", bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class ForgeChunkRequestInitializer {
    public ForgeChunkRequestInitializer() {
        System.out.println("[McHost] CANARY_CHUNK_FUTURE_TRACKING_CANDIDATE exact reviewed generation");
    }

    @SubscribeEvent
    public static void stopping(ServerStoppingEvent serverStoppingEvent) {
        ChunkRequestLifecycle.stopping();
    }

    @SubscribeEvent
    public static void stopped(ServerStoppedEvent serverStoppedEvent) {
        try {
            Field declaredField = Class.forName("net.mehvahdjukaar.supplementaries.common.block.tiles.BlockGeneratorBlockTile", false, ForgeChunkRequestInitializer.class.getClassLoader()).getDeclaredField("EXECUTORS");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(null);
            if (!(obj instanceof ExecutorService)) {
                throw new IllegalStateException("Unreviewed sign executor API");
            }
            ((ExecutorService) obj).shutdown();
            System.out.println("[McHost] REVIEWED_SIGN_EXECUTOR_SHUTDOWN_REQUESTED after SERVER_STOPPED");
        } catch (ReflectiveOperationException e10) {
            throw new IllegalStateException("Reviewed sign executor lifecycle failed", e10);
        }
    }
}
