package io.github.ladysnake.pal;

import net.fabricmc.fabric.api.event.Event;
import net.minecraft.class_1657;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/PlayerAbilityLib-1.8.0.jar:io/github/ladysnake/pal/PlayerAbilityUpdatedCallback.class */
@FunctionalInterface
public interface PlayerAbilityUpdatedCallback {
    void onAbilityUpdated(class_1657 class_1657Var, boolean z2);

    static Event<PlayerAbilityUpdatedCallback> event(PlayerAbility ability) {
        return ability.updateEvent;
    }
}
