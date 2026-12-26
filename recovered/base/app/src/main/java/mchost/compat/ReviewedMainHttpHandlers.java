package mchost.compat;

import io.gitlab.jfronny.libjf.mainhttp.api.v0.MainHttpHandler;
import java.util.List;
import net.fabricmc.loader.api.FabricLoader;

/* JADX INFO: loaded from: base.apk:mchost-compat/reviewed-mainhttp-317.jar:mchost/compat/ReviewedMainHttpHandlers.class */
public final class ReviewedMainHttpHandlers {
    private static final List ACTIVE_HANDLERS = FabricLoader.getInstance().getEntrypoints("libjf-mainhttp:v0", MainHttpHandler.class).stream().filter((v0) -> {
        return v0.isActive();
    }).toList();

    public static List getActiveHandlers() {
        return ACTIVE_HANDLERS;
    }

    public static boolean isEnabled() {
        return !ACTIVE_HANDLERS.isEmpty();
    }
}
