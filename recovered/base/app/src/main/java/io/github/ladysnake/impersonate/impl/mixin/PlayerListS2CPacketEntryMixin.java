package io.github.ladysnake.impersonate.impl.mixin;

import com.mojang.authlib.GameProfile;
import net.minecraft.class_2561;
import net.minecraft.class_2703;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:io/github/ladysnake/impersonate/impl/mixin/PlayerListS2CPacketEntryMixin.class */
@Mixin({class_2703.class_2705.class})
public abstract class PlayerListS2CPacketEntryMixin {

    @Mutable
    @Shadow
    @Final
    private class_2561 comp_1111;

    @Mutable
    @Shadow
    @Final
    private GameProfile comp_1107;
}
