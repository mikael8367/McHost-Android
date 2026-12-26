package io.github.ladysnake.pal.impl;

import io.github.ladysnake.pal.PlayerAbility;
import io.github.ladysnake.pal.SimpleAbilityTracker;
import java.util.Objects;
import java.util.function.Predicate;
import net.minecraft.class_1656;
import net.minecraft.class_1657;
import net.minecraft.class_1934;
import net.minecraft.class_310;
import net.minecraft.class_3222;
import net.minecraft.class_634;
import net.minecraft.class_640;
import org.jetbrains.annotations.Contract;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/PlayerAbilityLib-1.8.0.jar:io/github/ladysnake/pal/impl/VanillaAbilityTracker.class */
public final class VanillaAbilityTracker extends SimpleAbilityTracker {
    private final AbilitySetter setter;
    private final Predicate<class_1656> getter;

    /* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/PlayerAbilityLib-1.8.0.jar:io/github/ladysnake/pal/impl/VanillaAbilityTracker$AbilitySetter.class */
    @FunctionalInterface
    public interface AbilitySetter {
        @Contract(mutates = "param2")
        void set(class_1934 class_1934Var, class_1656 class_1656Var, boolean z2);
    }

    public VanillaAbilityTracker(PlayerAbility abilityId, class_1657 player, AbilitySetter setter, Predicate<class_1656> getter) {
        super(abilityId, player);
        this.setter = setter;
        this.getter = getter;
    }

    @Override // io.github.ladysnake.pal.SimpleAbilityTracker
    protected void updateState(boolean enabled) {
        super.updateState(enabled);
        updateBacking(enabled);
    }

    private void updateBacking(boolean enabled) {
        this.setter.set(getGamemode(this.player), this.player.method_31549(), enabled);
    }

    @Override // io.github.ladysnake.pal.SimpleAbilityTracker
    protected void sync() {
        this.player.method_7355();
    }

    @Override // io.github.ladysnake.pal.SimpleAbilityTracker, io.github.ladysnake.pal.AbilityTracker
    public boolean isEnabled() {
        return this.getter.test(this.player.method_31549());
    }

    public void checkConflict() {
        boolean enabled = isEnabled();
        updateBacking(shouldBeEnabled());
        boolean expected = isEnabled();
        if (enabled != expected) {
            updateState(true);
            PalInternals.logTamperWarning(this.ability, enabled, expected);
        }
    }

    private static class_1934 getGamemode(class_1657 player) {
        if (player.method_37908().field_9236) {
            class_640 playerListEntry = ((class_634) Objects.requireNonNull(class_310.method_1551().method_1562())).method_2871(player.method_7334().getId());
            return playerListEntry != null ? playerListEntry.method_2958() : class_1934.field_9215;
        }
        return ((class_3222) player).field_13974.method_14257();
    }
}
