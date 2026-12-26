package dev.mrsterner.besmirchment.common.packet;

import dev.mrsterner.besmirchment.common.Besmirchment;
import io.netty.buffer.Unpooled;
import net.fabricmc.fabric.api.networking.v1.PacketSender;
import net.fabricmc.fabric.api.networking.v1.PlayerLookup;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_2398;
import net.minecraft.class_2540;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3222;
import net.minecraft.class_634;
import net.minecraft.class_638;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:dev/mrsterner/besmirchment/common/packet/SparklePacket.class */
public class SparklePacket {
    public static final class_2960 ID = Besmirchment.id("familiar_ability");

    public static void send(class_1309 entity) {
        class_2540 buf = new class_2540(Unpooled.buffer());
        buf.writeInt(entity.method_5628());
        if (entity instanceof class_3222) {
            ServerPlayNetworking.send((class_3222) entity, ID, buf);
        }
        PlayerLookup.tracking(entity).forEach(player -> {
            ServerPlayNetworking.send(player, ID, buf);
        });
    }

    public static void handle(class_310 client, class_634 networkHandler, class_2540 buf, PacketSender sender) {
        int id2 = buf.readInt();
        client.execute(() -> {
            class_1297 entity;
            class_638 world = client.field_1687;
            if (world != null && (entity = world.method_8469(id2)) != null) {
                entity.method_37908().method_8406(class_2398.field_11207, entity.method_23322(1.0d), entity.method_23319(), entity.method_23325(1.0d), 0.0d, 0.0d, 0.0d);
            }
        });
    }
}
