package io.github.ladysnake.pal.impl;

import io.github.ladysnake.pal.AbilityTracker;
import io.github.ladysnake.pal.PlayerAbility;
import net.minecraft.class_1657;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/PlayerAbilityLib-1.8.0.jar:io/github/ladysnake/pal/impl/PlayerAbilityView.class */
public interface PlayerAbilityView {
    Iterable<PlayerAbility> listPalAbilities();

    AbilityTracker get(PlayerAbility playerAbility);

    void refreshAllPalAbilities(boolean z2);

    static PlayerAbilityView of(class_1657 player) {
        if (player.method_37908().field_9236) {
            throw new IllegalStateException("Player abilities must be accessed from the logical server (check !world.isClient)");
        }
        return (PlayerAbilityView) player;
    }
}
