package io.github.ladysnake.pal;

import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.minecraft.class_1657;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/PlayerAbilityLib-1.8.0.jar:io/github/ladysnake/pal/PlayerAbilityEnableCallback.class */
@FunctionalInterface
public interface PlayerAbilityEnableCallback {
    public static final Event<PlayerAbilityEnableCallback> EVENT = EventFactory.createArrayBacked(PlayerAbilityEnableCallback.class, listeners -> {
        return (player, abilityId, abilitySource) -> {
            for (PlayerAbilityEnableCallback listener : listeners) {
                if (!listener.allow(player, abilityId, abilitySource)) {
                    return false;
                }
            }
            return true;
        };
    });

    boolean allow(class_1657 class_1657Var, PlayerAbility playerAbility, AbilitySource abilitySource);
}
