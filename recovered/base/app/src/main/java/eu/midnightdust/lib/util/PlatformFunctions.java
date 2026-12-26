package eu.midnightdust.lib.util;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.architectury.injectables.annotations.ExpectPlatform;
import eu.midnightdust.lib.util.fabric.PlatformFunctionsImpl;
import java.nio.file.Path;
import net.minecraft.class_2168;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/midnightlib-1.4.1-fabric.jar:eu/midnightdust/lib/util/PlatformFunctions.class */
public class PlatformFunctions {
    @ExpectPlatform.Transformed
    @ExpectPlatform
    public static Path getConfigDirectory() {
        return PlatformFunctionsImpl.getConfigDirectory();
    }

    @ExpectPlatform.Transformed
    @ExpectPlatform
    public static boolean isClientEnv() {
        return PlatformFunctionsImpl.isClientEnv();
    }

    @ExpectPlatform.Transformed
    @ExpectPlatform
    public static boolean isModLoaded(String modid) {
        return PlatformFunctionsImpl.isModLoaded(modid);
    }

    @ExpectPlatform.Transformed
    @ExpectPlatform
    public static void registerCommand(LiteralArgumentBuilder<class_2168> command) {
        PlatformFunctionsImpl.registerCommand(command);
    }
}
