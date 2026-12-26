package io.github.ladysnake.impersonate.impl.mixin;

import com.mojang.authlib.GameProfile;
import net.minecraft.class_2561;
import net.minecraft.class_2703;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:io/github/ladysnake/impersonate/impl/mixin/PlayerListS2CPacketEntryAccessor.class */
@Mixin({class_2703.class_2705.class})
public interface PlayerListS2CPacketEntryAccessor {
    @Accessor
    void setDisplayName(class_2561 class_2561Var);

    @Accessor
    void setProfile(GameProfile gameProfile);
}
