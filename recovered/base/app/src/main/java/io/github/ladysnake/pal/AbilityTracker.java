package io.github.ladysnake.pal;

import net.minecraft.class_2487;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/PlayerAbilityLib-1.8.0.jar:io/github/ladysnake/pal/AbilityTracker.class */
public interface AbilityTracker {
    @Contract(mutates = "this")
    void addSource(AbilitySource abilitySource);

    @Contract(mutates = "this")
    void removeSource(AbilitySource abilitySource);

    @Contract(pure = true)
    boolean isGrantedBy(AbilitySource abilitySource);

    @Nullable
    AbilitySource getActiveSource();

    @Contract(pure = true)
    boolean isEnabled();

    void refresh(boolean z2);

    @Contract(mutates = "param")
    void save(class_2487 class_2487Var);

    @Contract(mutates = "this")
    void load(class_2487 class_2487Var);
}
