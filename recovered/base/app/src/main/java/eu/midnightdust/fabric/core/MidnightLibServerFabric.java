package eu.midnightdust.fabric.core;

import eu.midnightdust.core.MidnightLibServer;
import net.fabricmc.api.DedicatedServerModInitializer;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/midnightlib-1.4.1-fabric.jar:eu/midnightdust/fabric/core/MidnightLibServerFabric.class */
public class MidnightLibServerFabric implements DedicatedServerModInitializer {
    public void onInitializeServer() {
        MidnightLibServer.onInitializeServer();
    }
}
