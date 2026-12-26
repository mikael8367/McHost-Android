package io.github.ladysnake.impersonate.impl.mixin;

import com.mojang.authlib.GameProfile;
import io.github.ladysnake.impersonate.Impersonator;
import net.minecraft.class_1657;
import net.minecraft.class_2561;
import net.minecraft.class_3222;
import net.minecraft.class_3324;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:io/github/ladysnake/impersonate/impl/mixin/PlayerManagerMixin.class */
@Mixin({class_3324.class})
public class PlayerManagerMixin {
    @Redirect(method = {"loadPlayerData"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/server/network/ServerPlayerEntity;getGameProfile()Lcom/mojang/authlib/GameProfile;"))
    private GameProfile resolvePlayerName(class_3222 player) {
        return Impersonator.get(player).getActualProfile();
    }

    @Redirect(method = {"createStatHandler"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/player/PlayerEntity;getName()Lnet/minecraft/text/Text;"))
    private class_2561 resolvePlayerStatsName(class_1657 player) {
        return class_2561.method_43470(Impersonator.get(player).getActualProfile().getName());
    }
}
