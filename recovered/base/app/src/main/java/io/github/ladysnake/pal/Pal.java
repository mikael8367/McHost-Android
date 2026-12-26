package io.github.ladysnake.pal;

import com.google.common.base.Suppliers;
import io.github.ladysnake.pal.impl.PalInternals;
import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Supplier;
import net.fabricmc.api.ModInitializer;
import net.minecraft.class_1657;
import net.minecraft.class_2960;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/PlayerAbilityLib-1.8.0.jar:io/github/ladysnake/pal/Pal.class */
public final class Pal implements ModInitializer {
    public static void grantAbility(class_1657 player, PlayerAbility ability, AbilitySource reason) {
        reason.grantTo(player, ability);
    }

    public static void revokeAbility(class_1657 player, PlayerAbility ability, AbilitySource reason) {
        reason.revokeFrom(player, ability);
    }

    public static AbilitySource getAbilitySource(String namespace, String name) {
        return getAbilitySource(new class_2960(namespace, name));
    }

    public static AbilitySource getAbilitySource(class_2960 abilitySourceId) {
        return PalInternals.registerSource(abilitySourceId, null, (v1, v2) -> {
            return new AbilitySource(v1, v2);
        });
    }

    public static AbilitySource getAbilitySource(class_2960 abilitySourceId, int priority) {
        return PalInternals.registerSource(abilitySourceId, Integer.valueOf(priority), (v1, v2) -> {
            return new AbilitySource(v1, v2);
        });
    }

    public static PlayerAbility registerAbility(String namespace, String path, BiFunction<PlayerAbility, class_1657, AbilityTracker> factory) {
        return registerAbility(new class_2960(namespace, path), factory);
    }

    public static PlayerAbility registerAbility(class_2960 abilityId, BiFunction<PlayerAbility, class_1657, AbilityTracker> factory) {
        return PalInternals.registerAbility(new PlayerAbility((class_2960) Objects.requireNonNull(abilityId), (BiFunction) Objects.requireNonNull(factory)));
    }

    public static boolean isAbilityRegistered(@Nullable class_2960 abilityId) {
        return PalInternals.isAbilityRegistered(abilityId);
    }

    public static Supplier<PlayerAbility> provideRegisteredAbility(class_2960 abilityId) {
        Objects.requireNonNull(abilityId, "abilityId cannot be null");
        return Suppliers.memoize(() -> {
            return (PlayerAbility) Objects.requireNonNull(PalInternals.getAbility(abilityId), abilityId + " has not been registered");
        });
    }

    public void onInitialize() {
        new VanillaAbilities();
        PalInternals.loadConfig();
    }
}
