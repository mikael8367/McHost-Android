package io.github.ladysnake.pal;

import io.github.ladysnake.pal.impl.PalInternals;
import io.github.ladysnake.pal.impl.VanillaAbilityTracker;
import java.util.SortedSet;
import java.util.TreeSet;
import net.minecraft.class_1657;
import net.minecraft.class_2487;
import net.minecraft.class_2499;
import net.minecraft.class_2519;
import net.minecraft.class_2960;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/PlayerAbilityLib-1.8.0.jar:io/github/ladysnake/pal/SimpleAbilityTracker.class */
public class SimpleAbilityTracker implements AbilityTracker {
    protected final class_1657 player;
    protected final SortedSet<AbilitySource> abilitySources = new TreeSet();
    protected final PlayerAbility ability;

    public SimpleAbilityTracker(PlayerAbility ability, class_1657 player) {
        this.ability = ability;
        this.player = player;
    }

    @Override // io.github.ladysnake.pal.AbilityTracker
    public void addSource(AbilitySource abilitySource) {
        boolean wasEmpty = this.abilitySources.isEmpty();
        if (this.abilitySources.add(abilitySource) && wasEmpty && ((PlayerAbilityEnableCallback) PlayerAbilityEnableCallback.EVENT.invoker()).allow(this.player, this.ability, abilitySource)) {
            updateState(true);
            sync();
        }
    }

    @Override // io.github.ladysnake.pal.AbilityTracker
    public void removeSource(AbilitySource abilitySource) {
        if (this.abilitySources.remove(abilitySource) && this.abilitySources.isEmpty()) {
            updateState(false);
            sync();
        }
    }

    @Override // io.github.ladysnake.pal.AbilityTracker
    public boolean isGrantedBy(AbilitySource abilitySource) {
        return this.abilitySources.contains(abilitySource);
    }

    @Override // io.github.ladysnake.pal.AbilityTracker
    public AbilitySource getActiveSource() {
        return this.abilitySources.last();
    }

    @Override // io.github.ladysnake.pal.AbilityTracker
    public void refresh(boolean syncVanilla) {
        updateState(shouldBeEnabled());
        if (syncVanilla || !(this instanceof VanillaAbilityTracker)) {
            sync();
        }
    }

    protected boolean shouldBeEnabled() {
        for (AbilitySource abilitySource : this.abilitySources) {
            if (((PlayerAbilityEnableCallback) PlayerAbilityEnableCallback.EVENT.invoker()).allow(this.player, this.ability, abilitySource)) {
                return true;
            }
        }
        return false;
    }

    @Override // io.github.ladysnake.pal.AbilityTracker
    public void save(class_2487 tag) {
        class_2499 list = new class_2499();
        for (AbilitySource abilitySource : this.abilitySources) {
            list.add(class_2519.method_23256(abilitySource.getId().toString()));
        }
        tag.method_10566("ability_sources", list);
    }

    @Override // io.github.ladysnake.pal.AbilityTracker
    public void load(class_2487 tag) {
        class_2499 list = tag.method_10554("ability_sources", 8);
        for (int i4 = 0; i4 < list.size(); i4++) {
            AbilitySource source = PalInternals.getSource(class_2960.method_12829(list.method_10608(i4)));
            if (source != null) {
                addSource(source);
            } else {
                PalInternals.LOGGER.warn("Unknown ability source {} attached to {} for {}", list.method_10608(i4), this.player, this.ability);
            }
        }
    }

    protected void updateState(boolean enabled) {
        ((PlayerAbilityUpdatedCallback) PlayerAbilityUpdatedCallback.event(this.ability).invoker()).onAbilityUpdated(this.player, enabled);
    }

    protected void sync() {
    }

    @Override // io.github.ladysnake.pal.AbilityTracker
    public boolean isEnabled() {
        return !this.abilitySources.isEmpty();
    }
}
