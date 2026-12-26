package dev.mrsterner.besmirchment.client.packet;

import com.jamieswhiteshirt.reachentityattributes.ReachEntityAttributes;
import com.unity3d.services.UnityAdsConstants;
import dev.mrsterner.besmirchment.common.Besmirchment;
import dev.mrsterner.besmirchment.common.entity.InfectiousSpitEntity;
import dev.mrsterner.besmirchment.common.registry.BSMEntityTypes;
import dev.mrsterner.besmirchment.common.registry.BSMSounds;
import io.netty.buffer.Unpooled;
import java.util.Set;
import java.util.stream.Collectors;
import moriyashiine.bewitchment.api.BewitchmentAPI;
import moriyashiine.bewitchment.common.registry.BWComponents;
import moriyashiine.bewitchment.common.registry.BWStatusEffects;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketSender;
import net.minecraft.class_1268;
import net.minecraft.class_1293;
import net.minecraft.class_1299;
import net.minecraft.class_1657;
import net.minecraft.class_1675;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1937;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_2540;
import net.minecraft.class_2960;
import net.minecraft.class_3222;
import net.minecraft.class_3244;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_3966;
import net.minecraft.class_4081;
import net.minecraft.class_5328;
import net.minecraft.server.MinecraftServer;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:dev/mrsterner/besmirchment/client/packet/FamiliarAbilityPacket.class */
public class FamiliarAbilityPacket {
    public static final class_2960 ID = Besmirchment.id("familiar_ability");

    @Environment(EnvType.CLIENT)
    public static void send() {
        class_2540 buf = new class_2540(Unpooled.buffer());
        ClientPlayNetworking.send(ID, buf);
    }

    public static void handle(MinecraftServer server, class_3222 player, class_3244 network, class_2540 buf, PacketSender sender) {
        server.execute(() -> {
            if (canUseAbility(player)) {
                useAbility(player);
            }
        });
    }

    private static boolean canUseAbility(class_1657 player) {
        class_1299<?> familiar = BewitchmentAPI.getFamiliar(player);
        return familiar == class_1299.field_6115 || familiar == class_1299.field_6104 || familiar == class_1299.field_6085 || familiar == class_1299.field_6074 || familiar == class_1299.field_17714;
    }

    public static void useAbility(class_1657 player) {
        class_1299<?> familiar = BewitchmentAPI.getFamiliar(player);
        class_1937 world = player.method_37908();
        if (familiar == class_1299.field_6104 && !player.method_6059(BWStatusEffects.POLYMORPH)) {
            class_243 vec3d = player.method_5836(1.0f);
            class_243 vec3d2 = player.method_5828(1.0f);
            class_243 vec3d3 = vec3d.method_1031(vec3d2.field_1352 * 16.0d, vec3d2.field_1351 * 16.0d, vec3d2.field_1350 * 16.0d);
            double distance = class_3532.method_34954(16);
            class_3966 hit = class_1675.method_18077(world, player, vec3d, vec3d3, player.method_5829().method_18804(vec3d2.method_1021(distance)).method_1009(1.0d, 1.0d, 1.0d), target -> {
                return (target instanceof class_1657) && !target.method_7325() && player.method_6057(target);
            });
            if (hit != null && (hit.method_17782() instanceof class_1657) && BewitchmentAPI.drainMagic(player, 50, true)) {
                class_1657 polyMorphPlayer = hit.method_17782();
                BWComponents.POLYMORPH_COMPONENT.get(player).setUuid(polyMorphPlayer.method_5667());
                BWComponents.POLYMORPH_COMPONENT.get(player).setName(polyMorphPlayer.method_5476().getString());
                player.method_6092(new class_1293(BWStatusEffects.POLYMORPH, 2400, 0, true, false, false));
                BewitchmentAPI.drainMagic(player, 50, false);
            }
        } else if (class_1299.field_6085.equals(familiar) && player.method_24518(class_1802.field_8550)) {
            class_1268 hand = player.method_6047().method_7909() == class_1802.field_8550 ? class_1268.field_5808 : class_1268.field_5810;
            world.method_43128((class_1657) null, player.method_23317(), player.method_23318(), player.method_23321(), class_3417.field_14691, class_3419.field_15248, 1.0f, 1.0f);
            class_1799 milk = class_5328.method_30012(player.method_5998(hand), player, new class_1799(class_1802.field_8103));
            player.method_6122(hand, milk);
            player.method_6104(hand);
        } else if (class_1299.field_6074.equals(familiar) || class_1299.field_17714.equals(familiar)) {
            InfectiousSpitEntity spit = BSMEntityTypes.INFECTIOUS_SPIT.method_5883(world);
            spit.init(player, null, (Set) player.method_6026().stream().filter(instance -> {
                return instance.method_5579().method_18792() == class_4081.field_18272;
            }).map(instance2 -> {
                return new class_1293(instance2.method_5579(), 200, instance2.method_5578());
            }).collect(Collectors.toSet()));
            spit.method_24919(player, player.method_36455(), player.field_6241, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            if (!player.method_5701()) {
                player.method_37908().method_43128((class_1657) null, player.method_23317(), player.method_23318(), player.method_23321(), BSMSounds.ENTITY_GENERIC_SPIT, player.method_5634(), 1.0f, 1.0f + ((player.method_6051().method_43057() - player.method_6051().method_43057()) * 0.2f));
            }
            player.method_37908().method_8649(spit);
        }
        if (player.method_7294() && class_1299.field_6115.equals(familiar)) {
            if (player.method_7344().method_7587() || player.method_7337()) {
                class_243 startVec = player.method_5836(1.0f);
                class_243 rotationVec = player.method_5828(1.0f);
                double range = ReachEntityAttributes.getReachDistance(player, 4.0d);
                class_243 endVec = startVec.method_1031(rotationVec.field_1352 * range, rotationVec.field_1351 * range, rotationVec.field_1350 * range);
                class_3965 blockHit = world.method_17742(new class_3959(startVec, endVec, class_3959.class_3960.field_17558, class_3959.class_242.field_1348, player));
                if (blockHit.method_17777() != null) {
                    class_2338 grassPos = blockHit.method_17777();
                    if (world.method_8320(grassPos).method_27852(class_2246.field_10219)) {
                        world.method_20290(2001, grassPos, class_2248.method_9507(class_2246.field_10219.method_9564()));
                        world.method_8652(grassPos, class_2246.field_10566.method_9564(), 2);
                        player.method_6025(0.5f);
                        player.method_7344().method_7585(2, 0.5f);
                        BWComponents.MAGIC_COMPONENT.get(player).fillMagic(5, false);
                        world.method_43128((class_1657) null, player.method_23317(), player.method_23318(), player.method_23321(), class_3417.field_14691, class_3419.field_15248, 0.7f, 0.6f + (player.method_6051().method_43057() * 0.5f));
                    }
                }
            }
        }
    }
}
