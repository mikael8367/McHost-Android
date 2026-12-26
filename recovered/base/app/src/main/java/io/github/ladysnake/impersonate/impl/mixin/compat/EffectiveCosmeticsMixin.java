package io.github.ladysnake.impersonate.impl.mixin.compat;

import com.mojang.authlib.GameProfile;
import io.github.ladysnake.impersonate.Impersonator;
import java.util.Map;
import java.util.UUID;
import ladysnake.effective.cosmetics.EffectiveCosmetics;
import ladysnake.effective.cosmetics.data.PlayerCosmeticData;
import net.minecraft.class_1657;
import net.minecraft.class_1664;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:io/github/ladysnake/impersonate/impl/mixin/compat/EffectiveCosmeticsMixin.class */
@Mixin({EffectiveCosmetics.class})
public abstract class EffectiveCosmeticsMixin {

    @Shadow
    private static Map<UUID, PlayerCosmeticData> PLAYER_COSMETICS;

    @Inject(method = {"getCosmeticData"}, at = {@At(value = "INVOKE", target = "Lnet/minecraft/entity/player/PlayerEntity;getUuid()Ljava/util/UUID;")}, cancellable = true, require = 0)
    private static void spoofUuid(class_1657 player, CallbackInfoReturnable<PlayerCosmeticData> cir) {
        GameProfile impersonatedProfile = Impersonator.get(player).getImpersonatedProfile();
        if (impersonatedProfile != null) {
            if (player.method_7348(class_1664.field_7559)) {
                cir.setReturnValue(PLAYER_COSMETICS.get(impersonatedProfile.getId()));
            } else {
                cir.setReturnValue((Object) null);
            }
        }
    }
}
