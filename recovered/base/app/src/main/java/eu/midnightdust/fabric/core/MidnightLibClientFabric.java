package eu.midnightdust.fabric.core;

import eu.midnightdust.core.MidnightLibClient;
import eu.midnightdust.lib.util.MidnightColorUtil;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/midnightlib-1.4.1-fabric.jar:eu/midnightdust/fabric/core/MidnightLibClientFabric.class */
public class MidnightLibClientFabric implements ClientModInitializer {
    public void onInitializeClient() {
        MidnightLibClient.onInitializeClient();
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            MidnightColorUtil.tick();
        });
    }
}
