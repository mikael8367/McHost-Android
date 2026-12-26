package com.mchost.compat.chunk;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;

/* JADX WARN: Classes with same name are omitted, all sources:
  base.apk:mchost-compat/chunk-requests-1201-lithium0114.jar:com/mchost/compat/chunk/ChunkRequestInitializer.class
  base.apk:mchost-compat/chunk-requests-1201-loader0172.jar:com/mchost/compat/chunk/ChunkRequestInitializer.class
  base.apk:mchost-compat/chunk-requests-1201.jar:com/mchost/compat/chunk/ChunkRequestInitializer.class
 */
/* JADX INFO: loaded from: base.apk:mchost-compat/chunk-requests-1201-lithium0114.jar:com/mchost/compat/chunk/ChunkRequestInitializer.class */
public final class ChunkRequestInitializer implements ModInitializer {
    public void onInitialize() {
        FabricLoader fabricLoader = FabricLoader.getInstance();
        if (fabricLoader.getEnvironmentType() != EnvType.SERVER) {
            throw new IllegalStateException("Dedicated server only");
        }
        if (!"0.11.4".equals(((ModContainer) fabricLoader.getModContainer("lithium").orElseThrow(() -> {
            return new IllegalStateException("Reviewed chunk provider is missing");
        })).getMetadata().getVersion().getFriendlyString())) {
            throw new IllegalStateException("Unreviewed chunk provider generation");
        }
        ServerLifecycleEvents.SERVER_STOPPING.register(minecraftServer -> {
            ChunkRequestLifecycle.stopping();
        });
        System.out.println("[McHost] CHUNK_FUTURE_TRACKING_ENABLED reviewed generation, original mods unchanged");
    }
}
