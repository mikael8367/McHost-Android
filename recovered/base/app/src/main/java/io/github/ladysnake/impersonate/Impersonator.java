package io.github.ladysnake.impersonate;

import com.mojang.authlib.GameProfile;
import dev.onyxstudios.cca.api.v3.component.Component;
import net.minecraft.class_1657;
import net.minecraft.class_2960;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:io/github/ladysnake/impersonate/Impersonator.class */
public interface Impersonator extends Component {
    void impersonate(@NotNull class_2960 class_2960Var, @NotNull GameProfile gameProfile);

    void stopImpersonations();

    @Nullable
    GameProfile stopImpersonation(@NotNull class_2960 class_2960Var);

    boolean isImpersonating();

    @Nullable
    GameProfile getImpersonatedProfile();

    @Nullable
    GameProfile getImpersonatedProfile(@NotNull class_2960 class_2960Var);

    @NotNull
    GameProfile getActualProfile();

    @NotNull
    GameProfile getEditedProfile();

    static Impersonator get(@NotNull class_1657 player) {
        return (Impersonator) Impersonate.IMPERSONATION.get(player);
    }
}
