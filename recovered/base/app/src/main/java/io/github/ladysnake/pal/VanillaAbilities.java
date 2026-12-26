package io.github.ladysnake.pal;

import io.github.ladysnake.pal.impl.VanillaAbilityTracker;
import net.minecraft.class_1934;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/PlayerAbilityLib-1.8.0.jar:io/github/ladysnake/pal/VanillaAbilities.class */
public final class VanillaAbilities {
    public static final PlayerAbility INVULNERABLE = Pal.registerAbility("minecraft", "invulnerable", (ability, player) -> {
        return new VanillaAbilityTracker(ability, player, (g3, a10, e10) -> {
            a10.field_7480 = e10 || !g3.method_8388();
        }, a11 -> {
            return a11.field_7480;
        });
    });
    public static final PlayerAbility FLYING = Pal.registerAbility("minecraft", "flying", (ability, player) -> {
        return new VanillaAbilityTracker(ability, player, (g3, a10, e10) -> {
            a10.field_7479 = e10 || g3 == class_1934.field_9219;
        }, a11 -> {
            return a11.field_7479;
        });
    });
    public static final PlayerAbility ALLOW_FLYING = Pal.registerAbility("minecraft", "mayfly", (ability, player) -> {
        return new VanillaAbilityTracker(ability, player, (g3, a10, e10) -> {
            a10.field_7478 = e10 || !g3.method_8388();
            a10.field_7479 &= a10.field_7478;
        }, a11 -> {
            return a11.field_7478;
        });
    });
    public static final PlayerAbility CREATIVE_MODE = Pal.registerAbility("minecraft", "instabuild", (ability, player) -> {
        return new VanillaAbilityTracker(ability, player, (g3, a10, e10) -> {
            a10.field_7477 = e10 || g3.method_8386();
        }, a11 -> {
            return a11.field_7477;
        });
    });
    public static final PlayerAbility LIMIT_WORLD_MODIFICATIONS = Pal.registerAbility("minecraft", "maynotbuild", (ability, player) -> {
        return new VanillaAbilityTracker(ability, player, (g3, a10, e10) -> {
            a10.field_7476 = (e10 || g3.method_8387()) ? false : true;
        }, a11 -> {
            return !a11.field_7476;
        });
    });

    VanillaAbilities() {
    }
}
