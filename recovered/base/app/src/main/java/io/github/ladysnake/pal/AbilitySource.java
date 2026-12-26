package io.github.ladysnake.pal;

import net.minecraft.class_1657;
import net.minecraft.class_2960;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/PlayerAbilityLib-1.8.0.jar:io/github/ladysnake/pal/AbilitySource.class */
public final class AbilitySource implements Comparable<AbilitySource> {
    public static final int FREE = 2000;
    public static final int RENEWABLE = 1000;
    public static final int DEFAULT = 0;
    public static final int CONSUMABLE = -1000;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private final class_2960 f23899id;
    private final int priority;

    AbilitySource(class_2960 id2, int priority) {
        this.f23899id = id2;
        this.priority = priority;
    }

    public class_2960 getId() {
        return this.f23899id;
    }

    public int getPriority() {
        return this.priority;
    }

    public void grantTo(class_1657 player, PlayerAbility ability) {
        ability.getTracker(player).addSource(this);
    }

    public void revokeFrom(class_1657 player, PlayerAbility ability) {
        ability.getTracker(player).removeSource(this);
    }

    public boolean grants(class_1657 player, PlayerAbility ability) {
        return ability.getTracker(player).isGrantedBy(this);
    }

    public boolean isActivelyGranting(class_1657 player, PlayerAbility ability) {
        return ability.getTracker(player).getActiveSource() == this;
    }

    @Override // java.lang.Comparable
    public int compareTo(@NotNull AbilitySource o2) {
        int priorityOrder = Integer.compare(this.priority, o2.priority);
        return priorityOrder != 0 ? priorityOrder : this.f23899id.method_12833(o2.f23899id);
    }

    public String toString() {
        return "AbilitySource@" + this.f23899id + "+" + this.priority;
    }
}
