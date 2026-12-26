package io.github.ladysnake.pal;

import io.github.ladysnake.pal.impl.PalInternals;
import io.github.ladysnake.pal.impl.PlayerAbilityView;
import java.util.function.BiFunction;
import net.fabricmc.fabric.api.event.Event;
import net.minecraft.class_1657;
import net.minecraft.class_2960;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Contract;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/PlayerAbilityLib-1.8.0.jar:io/github/ladysnake/pal/PlayerAbility.class */
public final class PlayerAbility {

    @ApiStatus.Internal
    final Event<PlayerAbilityUpdatedCallback> updateEvent = PalInternals.createUpdateEvent();
    private final BiFunction<PlayerAbility, class_1657, AbilityTracker> trackerFactory;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private final class_2960 f23900id;

    @ApiStatus.Internal
    PlayerAbility(class_2960 id2, BiFunction<PlayerAbility, class_1657, AbilityTracker> trackerFactory) {
        this.f23900id = id2;
        this.trackerFactory = trackerFactory;
    }

    public AbilityTracker getTracker(class_1657 player) {
        return PlayerAbilityView.of(player).get(this);
    }

    public boolean isEnabledFor(class_1657 player) {
        return getTracker(player).isEnabled();
    }

    @Contract("_ -> new")
    @ApiStatus.Internal
    public AbilityTracker createTracker(class_1657 player) {
        return this.trackerFactory.apply(this, player);
    }

    public class_2960 getId() {
        return this.f23900id;
    }

    public String toString() {
        return "PlayerAbility@" + this.f23900id;
    }
}
