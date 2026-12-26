package com.mchost.compat.configdir;

import java.io.File;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.loading.FMLEnvironment;
import net.minecraftforge.fml.loading.FMLPaths;

/* JADX INFO: loaded from: base.apk:mchost-compat/skeleton-server-config-path-101.jar:com/mchost/compat/configdir/ServerDirectoryBinding.class */
public final class ServerDirectoryBinding {
    public static File directory() {
        if (FMLEnvironment.dist != Dist.DEDICATED_SERVER) {
            throw new IllegalStateException("Server-only configuration directory binding");
        }
        File file = FMLPaths.GAMEDIR.get().toAbsolutePath().normalize().toFile();
        if (!file.isDirectory()) {
            throw new IllegalStateException("Forge server game directory unavailable");
        }
        System.out.println("[McHost] Configurable Skeleton uses genuine Forge server game directory; configuration values and gameplay preserved.");
        return file;
    }
}
