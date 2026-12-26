package io.github.ladysnake.impersonate.impl;

import io.github.ladysnake.impersonate.Impersonate;
import io.github.ladysnake.impersonate.Impersonator;
import io.github.ladysnake.impersonate.impl.mixin.PlayerListS2CPacketEntryAccessor;
import java.util.Optional;
import java.util.function.Function;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.class_2540;
import net.minecraft.class_2556;
import net.minecraft.class_2561;
import net.minecraft.class_2596;
import net.minecraft.class_2703;
import net.minecraft.class_3222;
import net.minecraft.class_5250;
import net.minecraft.class_7438;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:io/github/ladysnake/impersonate/impl/PacketMeddling.class */
public final class PacketMeddling {
    public static void resolvePlayerListEntries(class_2703 packet, class_3222 player) {
        boolean reveal = ImpersonateTextContent.shouldBeRevealedBy(player);
        for (PlayerListS2CPacketEntryAccessor playerListS2CPacketEntryAccessor : packet.method_46329()) {
            class_3222 class_3222VarMethod_14602 = player.field_13995.method_3760().method_14602(playerListS2CPacketEntryAccessor.comp_1106());
            if (class_3222VarMethod_14602 != null) {
                Impersonator impersonator = (Impersonator) Impersonate.IMPERSONATION.get(class_3222VarMethod_14602);
                if (impersonator.isImpersonating()) {
                    PlayerListS2CPacketEntryAccessor accessibleEntry = playerListS2CPacketEntryAccessor;
                    if (reveal) {
                        accessibleEntry.setDisplayName(class_5250.method_43477(ImpersonateTextContent.get(class_3222VarMethod_14602, true)));
                    } else {
                        accessibleEntry.setProfile(impersonator.getEditedProfile());
                    }
                }
            }
        }
    }

    public static <P extends class_2596<?>> P copyPacket(P packet, Function<class_2540, P> factory) {
        class_2540 buf = PacketByteBufs.create();
        try {
            packet.method_11052(buf);
            return factory.apply(buf);
        } finally {
            buf.release();
        }
    }

    public static class_7438 resolveChatMessage(class_7438 chatPacket, class_3222 player) {
        class_2561 class_2561VarImpersonateResolveAll;
        class_2561 unsignedContent = (class_2561) Optional.ofNullable(chatPacket.comp_1103()).map(t10 -> {
            return ((RecipientAwareText) t10).impersonateResolveAll(player);
        }).orElse(null);
        class_2561 name = chatPacket.comp_943().comp_923().impersonateResolveAll(player);
        RecipientAwareText recipientAwareTextComp_924 = chatPacket.comp_943().comp_924();
        if (recipientAwareTextComp_924 instanceof RecipientAwareText) {
            RecipientAwareText t11 = recipientAwareTextComp_924;
            class_2561VarImpersonateResolveAll = t11.impersonateResolveAll(player);
        } else {
            class_2561VarImpersonateResolveAll = null;
        }
        class_2561 targetName = class_2561VarImpersonateResolveAll;
        return copyPacket(new class_7438(chatPacket.comp_1099(), chatPacket.comp_1100(), chatPacket.comp_1101(), chatPacket.comp_1102(), unsignedContent, chatPacket.comp_1104(), new class_2556.class_7603(chatPacket.comp_943().comp_922(), name, targetName)), class_7438::new);
    }
}
