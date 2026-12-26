package io.github.ladysnake.impersonate.impl.mixin;

import io.github.ladysnake.impersonate.Impersonator;
import io.github.ladysnake.impersonate.impl.PacketMeddling;
import net.minecraft.class_2561;
import net.minecraft.class_2596;
import net.minecraft.class_2703;
import net.minecraft.class_3222;
import net.minecraft.class_3244;
import net.minecraft.class_7438;
import net.minecraft.class_7439;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:io/github/ladysnake/impersonate/impl/mixin/ServerPlayNetworkHandlerMixin.class */
@Mixin({class_3244.class})
public abstract class ServerPlayNetworkHandlerMixin {

    @Shadow
    public class_3222 field_14140;

    @ModifyArg(method = {"sendPacket(Lnet/minecraft/network/packet/Packet;Lnet/minecraft/network/PacketCallbacks;)V"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/network/ClientConnection;send(Lnet/minecraft/network/packet/Packet;Lnet/minecraft/network/PacketCallbacks;)V"))
    private class_2596<?> resolveFakeTextsInPackets(class_2596<?> packet) {
        if (packet instanceof class_7438) {
            class_7438 chatPacket = (class_7438) packet;
            if (existsImpersonator()) {
                return PacketMeddling.resolveChatMessage(chatPacket, this.field_14140);
            }
        } else if (packet instanceof class_7439) {
            class_7439 gamePacket = (class_7439) packet;
            if (existsImpersonator()) {
                class_2561 resolvedText = gamePacket.comp_763().impersonateResolveAll(this.field_14140);
                return new class_7439(resolvedText, gamePacket.comp_906());
            }
        } else if (packet instanceof class_2703) {
            class_2703 listPacket = (class_2703) packet;
            if (existsImpersonator()) {
                class_2703 copy = PacketMeddling.copyPacket(listPacket, class_2703::new);
                PacketMeddling.resolvePlayerListEntries(copy, this.field_14140);
                return copy;
            }
        }
        return packet;
    }

    @Unique
    private boolean existsImpersonator() {
        for (class_3222 player : this.field_14140.field_13995.method_3760().method_14571()) {
            if (Impersonator.get(player).isImpersonating()) {
                return true;
            }
        }
        return false;
    }
}
