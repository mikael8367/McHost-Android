package dev.mrsterner.besmirchment.client.packet;

import com.unity3d.services.UnityAdsConstants;
import dev.mrsterner.besmirchment.common.Besmirchment;
import dev.mrsterner.besmirchment.common.transformation.WerepyreAccessor;
import io.netty.buffer.Unpooled;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketSender;
import net.minecraft.class_2540;
import net.minecraft.class_2960;
import net.minecraft.class_3222;
import net.minecraft.class_3244;
import net.minecraft.server.MinecraftServer;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:dev/mrsterner/besmirchment/client/packet/WerepyreJumpPacket.class */
public class WerepyreJumpPacket {
    public static final class_2960 ID = Besmirchment.id("werepyre_jump");

    @Environment(EnvType.CLIENT)
    public static void send() {
        class_2540 buf = new class_2540(Unpooled.buffer());
        ClientPlayNetworking.send(ID, buf);
    }

    public static void handle(MinecraftServer server, class_3222 player, class_3244 network, class_2540 buf, PacketSender sender) {
        server.execute(() -> {
            player.field_6017 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            player.method_6043();
            ((WerepyreAccessor) player).setLastJumpTicks(0);
        });
    }
}
