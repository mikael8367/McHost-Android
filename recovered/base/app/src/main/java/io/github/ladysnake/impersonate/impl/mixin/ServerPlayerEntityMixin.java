package io.github.ladysnake.impersonate.impl.mixin;

import com.mojang.authlib.GameProfile;
import io.github.ladysnake.impersonate.Impersonator;
import io.github.ladysnake.impersonate.impl.ImpersonateGamerules;
import io.github.ladysnake.impersonate.impl.PlayerEntityExtensions;
import net.minecraft.class_1657;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2803;
import net.minecraft.class_3222;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:io/github/ladysnake/impersonate/impl/mixin/ServerPlayerEntityMixin.class */
@Mixin({class_3222.class})
public abstract class ServerPlayerEntityMixin extends class_1657 implements PlayerEntityExtensions {
    public ServerPlayerEntityMixin(class_1937 world, class_2338 pos, float yaw, GameProfile profile) {
        super(world, pos, yaw, profile);
    }

    @Inject(method = {"setClientSettings"}, at = {@At("RETURN")})
    private void removeCapeIfDisallowed(class_2803 clientSettingsC2SPacket, CallbackInfo ci2) {
        if (Impersonator.get(this).isImpersonating() && !method_37908().method_8450().method_8355(ImpersonateGamerules.FAKE_CAPES)) {
            impersonate_disableCape();
        }
    }
}
