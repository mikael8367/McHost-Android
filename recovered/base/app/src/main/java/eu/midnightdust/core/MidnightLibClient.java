package eu.midnightdust.core;

import eu.midnightdust.core.config.MidnightLibConfig;
import eu.midnightdust.lib.config.MidnightConfig;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/midnightlib-1.4.1-fabric.jar:eu/midnightdust/core/MidnightLibClient.class */
public class MidnightLibClient {
    public static List<String> hiddenMods = new ArrayList();

    public static void onInitializeClient() {
        MidnightConfig.init("midnightlib", MidnightLibConfig.class);
    }
}
