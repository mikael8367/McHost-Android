package io.github.ladysnake.pal.impl;

import com.google.common.base.Preconditions;
import com.unity3d.ads.core.domain.AndroidGetIsModulesInitEnabled;
import io.github.ladysnake.pal.AbilitySource;
import io.github.ladysnake.pal.AbilityTracker;
import io.github.ladysnake.pal.PlayerAbility;
import io.github.ladysnake.pal.PlayerAbilityUpdatedCallback;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import java.util.function.BiFunction;
import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.class_1657;
import net.minecraft.class_2960;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/PlayerAbilityLib-1.8.0.jar:io/github/ladysnake/pal/impl/PalInternals.class */
public final class PalInternals {
    public static final Logger LOGGER = LogManager.getLogger("PlayerAbilityLib");
    private static boolean alwaysLogTamperWarnings = true;
    private static boolean hasLoggedTamperWarning = false;
    private static final Map<class_2960, PlayerAbility> abilities = new HashMap();
    private static final Map<class_2960, AbilitySource> sources = new HashMap();

    public static void populate(class_1657 player, Map<PlayerAbility, AbilityTracker> map) {
        for (PlayerAbility ability : abilities.values()) {
            map.put(ability, ability.createTracker(player));
        }
    }

    public static void logTamperWarning(PlayerAbility ability, boolean enabled, boolean expected) {
        if (alwaysLogTamperWarnings || !hasLoggedTamperWarning) {
            LOGGER.warn("Player ability {} was updated externally (expected {}, was {}).", ability.getId(), expected ? "enabled" : "disabled", enabled ? "enabled" : "disabled", new RuntimeException("stacktrace"));
            hasLoggedTamperWarning = true;
        }
    }

    public static void loadConfig() {
        Path configFile = FabricLoader.getInstance().getConfigDir().resolve("pal.properties");
        Properties props = new Properties();
        props.put("alwaysLogTamperWarnings", AndroidGetIsModulesInitEnabled.ENABLE_MODULES_INIT_VALUE);
        if (Files.exists(configFile, new LinkOption[0])) {
            try {
                Reader reader = Files.newBufferedReader(configFile);
                try {
                    props.load(reader);
                    alwaysLogTamperWarnings = Boolean.parseBoolean(props.getProperty("alwaysLogTamperWarnings"));
                    if (reader != null) {
                        reader.close();
                        return;
                    }
                    return;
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
                LOGGER.error("Failed to load config file", e10);
            }
        }
        try {
            Writer writer = Files.newBufferedWriter(configFile, new OpenOption[0]);
            try {
                props.store(writer, String.join("\n", "PlayerAbilityLib configuration file", "", "If alwaysLogTamperWarnings is set to false, external update messages will be logged only once per game session"));
                if (writer != null) {
                    writer.close();
                }
            } catch (Throwable th4) {
                if (writer != null) {
                    try {
                        writer.close();
                    } catch (Throwable th5) {
                        th4.addSuppressed(th5);
                    }
                }
                throw th4;
            }
        } catch (IOException e11) {
            LOGGER.error("Failed to create config file", e11);
        }
    }

    @Contract("null -> null; !null -> _")
    @Nullable
    public static PlayerAbility getAbility(@Nullable class_2960 id2) {
        return abilities.get(id2);
    }

    public static synchronized PlayerAbility registerAbility(PlayerAbility ability) {
        if (abilities.containsKey(ability.getId())) {
            throw new IllegalStateException("An ability was already registered with the id " + ability);
        }
        abilities.put(ability.getId(), ability);
        return ability;
    }

    public static AbilitySource getSource(@Nullable class_2960 sourceId) {
        return sources.get(sourceId);
    }

    public static AbilitySource registerSource(class_2960 sourceId, @Nullable Integer priority, BiFunction<class_2960, Integer, AbilitySource> factory) {
        Preconditions.checkNotNull(sourceId);
        AbilitySource existing = sources.get(sourceId);
        if (existing == null) {
            synchronized (sources) {
                existing = sources.get(sourceId);
                if (existing == null) {
                    AbilitySource source = factory.apply(sourceId, Integer.valueOf(priority == null ? 0 : priority.intValue()));
                    sources.put(sourceId, source);
                    return source;
                }
            }
        }
        if (priority != null && existing.getPriority() != priority.intValue()) {
            throw new IllegalStateException(sourceId + " has been registered twice with differing priorities: " + existing.getPriority() + ", " + priority);
        }
        return existing;
    }

    public static boolean isAbilityRegistered(class_2960 abilityId) {
        return abilityId != null && abilities.containsKey(abilityId);
    }

    public static Event<PlayerAbilityUpdatedCallback> createUpdateEvent() {
        return EventFactory.createArrayBacked(PlayerAbilityUpdatedCallback.class, listeners -> {
            return (player, nowEnabled) -> {
                for (PlayerAbilityUpdatedCallback listener : listeners) {
                    listener.onAbilityUpdated(player, nowEnabled);
                }
            };
        });
    }
}
