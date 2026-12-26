package dev.onyxstudios.cca.internal.base;

import com.unity3d.ads.core.domain.AndroidGetIsModulesInitEnabled;
import dev.onyxstudios.cca.api.v3.component.ComponentRegistry;
import dev.onyxstudios.cca.internal.base.asm.StaticComponentLoadingException;
import java.io.IOException;
import java.io.Reader;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Collection;
import java.util.Properties;
import javax.annotation.Nonnull;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.class_2960;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/* JADX WARN: Classes with same name are omitted, all sources:
  base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-base-5.2.1.jar:dev/onyxstudios/cca/internal/base/ComponentsInternals.class
  base.apk:mchost-compat/stacc-153-original-field-annotation.jar:META-INF/jars/cardinal-components-base-5.2.1.jar:dev/onyxstudios/cca/internal/base/ComponentsInternals.class
 */
/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-base-5.2.1.jar:dev/onyxstudios/cca/internal/base/ComponentsInternals.class */
public final class ComponentsInternals {
    public static final Logger LOGGER = LogManager.getLogger("Cardinal Components API");
    private static boolean logDeserializationWarnings = true;

    public static void init() {
        Path path = FabricLoader.getInstance().getConfigDir().resolve("cardinal-components-api.properties");
        try {
            Reader reader = Files.newBufferedReader(path);
            try {
                Properties cfg = new Properties();
                cfg.load(reader);
                logDeserializationWarnings = Boolean.parseBoolean(cfg.getProperty("log-deserialization-warnings", AndroidGetIsModulesInitEnabled.ENABLE_MODULES_INIT_VALUE));
                if (reader != null) {
                    reader.close();
                }
            } catch (Throwable th2) {
                if (reader != null) {
                    try {
                        reader.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        } catch (IOException e10) {
            try {
                Files.writeString(path, "# If set to false, warnings will not get logged when a component fails to be resolved (typically due to mods being removed)\n# Default value: true\nlog-deserialization-warnings = true\n\n# Internal value, do not edit or your changes may be arbitrarily reset\nconfig-version = 1\n", new OpenOption[0]);
            } catch (IOException e11) {
                LOGGER.error("Failed to write config file at {}", path);
            }
        }
    }

    @Nonnull
    public static <R> R createFactory(Class<R> cls) {
        try {
            Constructor<?>[] constructors = cls.getConstructors();
            if (constructors.length != 1) {
                throw new IllegalArgumentException("Expected 1 constructor declaration in " + cls + ", got " + Arrays.toString(constructors));
            }
            return (R) constructors[0].newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e10) {
            throw new StaticComponentLoadingException("Failed to instantiate generated component factory", e10);
        }
    }

    public static void logDeserializationWarnings(Collection<String> missedKeyIds) {
        String str;
        if (logDeserializationWarnings) {
            for (String missedKeyId : missedKeyIds) {
                class_2960 id2 = class_2960.method_12829(missedKeyId);
                if (id2 == null) {
                    str = "invalid identifier";
                } else {
                    str = ComponentRegistry.get(id2) == null ? "unregistered key" : "provider does not have ";
                }
                String cause = str;
                LOGGER.warn("Failed to deserialize component: {} {}", cause, missedKeyId);
            }
        }
    }
}
