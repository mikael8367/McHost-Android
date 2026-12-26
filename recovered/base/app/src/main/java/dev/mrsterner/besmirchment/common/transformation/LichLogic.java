package dev.mrsterner.besmirchment.common.transformation;

import dev.mrsterner.besmirchment.common.block.entity.PhylacteryBlockEntity;
import dev.mrsterner.besmirchment.common.packet.LichRevivePacket;
import dev.mrsterner.besmirchment.common.world.BSMWorldState;
import java.util.UUID;
import moriyashiine.bewitchment.api.BewitchmentAPI;
import moriyashiine.bewitchment.common.misc.BWUtil;
import moriyashiine.bewitchment.common.registry.BWComponents;
import moriyashiine.bewitchment.common.registry.BWStatusEffects;
import net.minecraft.class_1282;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_1309;
import net.minecraft.class_1322;
import net.minecraft.class_1324;
import net.minecraft.class_1657;
import net.minecraft.class_2338;
import net.minecraft.class_2586;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3545;
import net.minecraft.class_5134;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:dev/mrsterner/besmirchment/common/transformation/LichLogic.class */
public class LichLogic {
    public static final int STAGE_TWO_SOULS = 6;
    private static final class_1322 LICH_STRENGTH_MODIFIER_0 = new class_1322(UUID.fromString("d6684434-1358-49a9-8447-42407dd6644a"), "Transformation modifier", -2.0d, class_1322.class_1323.field_6328);
    private static final class_1322 LICH_STRENGTH_MODIFIER_1 = new class_1322(UUID.fromString("d6684434-1358-49a9-8447-42407dd6644a"), "Transformation modifier", 1.0d, class_1322.class_1323.field_6328);
    private static final class_1322 LICH_STRENGTH_MODIFIER_2 = new class_1322(UUID.fromString("d6684434-1358-49a9-8447-42407dd6644a"), "Transformation modifier", 2.0d, class_1322.class_1323.field_6328);
    private static final class_1322 LICH_MOVEMENT_SPEED_MODIFIER_0 = new class_1322(UUID.fromString("7412866d-2b9a-4498-9c60-b420ef8eb6ab"), "Transformation modifier", -0.04d, class_1322.class_1323.field_6328);
    private static final class_1322 LICH_MOVEMENT_SPEED_MODIFIER_1 = new class_1322(UUID.fromString("7412866d-2b9a-4498-9c60-b420ef8eb6ab"), "Transformation modifier", -0.02d, class_1322.class_1323.field_6328);
    private static final class_1322 LICH_MOVEMENT_SPEED_MODIFIER_2 = new class_1322(UUID.fromString("7412866d-2b9a-4498-9c60-b420ef8eb6ab"), "Transformation modifier", 0.04d, class_1322.class_1323.field_6328);
    private static final class_1322 LICH_HEALTH_MODIFIER_0 = new class_1322(UUID.fromString("2ee98b9b-7180-46ac-97ce-d8f7307bffb4"), "Transformation modifier", -10.0d, class_1322.class_1323.field_6328);
    private static final class_1322 LICH_HEALTH_MODIFIER_1 = new class_1322(UUID.fromString("2ee98b9b-7180-46ac-97ce-d8f7307bffb4"), "Transformation modifier", -6.0d, class_1322.class_1323.field_6328);
    private static final class_1322 LICH_HEALTH_MODIFIER_2 = new class_1322(UUID.fromString("2ee98b9b-7180-46ac-97ce-d8f7307bffb4"), "Transformation modifier", -1.0d, class_1322.class_1323.field_6328);
    private static final class_1322 LICH_ARMOR_MODIFIER = new class_1322(UUID.fromString("51884d70-fae3-4061-8731-9327b39287b8"), "Transformation modifier", 4.0d, class_1322.class_1323.field_6328);

    public static void addAttributes(class_1309 lich, int cachedSouls) {
        class_1324 attackDamageAttribute = lich.method_5996(class_5134.field_23721);
        class_1324 armorAttribute = lich.method_5996(class_5134.field_23724);
        class_1324 movementSpeedAttribute = lich.method_5996(class_5134.field_23719);
        class_1324 healthAttribute = lich.method_5996(class_5134.field_23716);
        if (attackDamageAttribute.method_6196(LICH_STRENGTH_MODIFIER_0)) {
            attackDamageAttribute.method_6202(LICH_STRENGTH_MODIFIER_0);
        }
        if (attackDamageAttribute.method_6196(LICH_STRENGTH_MODIFIER_1)) {
            attackDamageAttribute.method_6202(LICH_STRENGTH_MODIFIER_1);
        }
        if (attackDamageAttribute.method_6196(LICH_STRENGTH_MODIFIER_2)) {
            attackDamageAttribute.method_6202(LICH_STRENGTH_MODIFIER_2);
        }
        if (movementSpeedAttribute.method_6196(LICH_MOVEMENT_SPEED_MODIFIER_0)) {
            movementSpeedAttribute.method_6202(LICH_MOVEMENT_SPEED_MODIFIER_0);
        }
        if (movementSpeedAttribute.method_6196(LICH_MOVEMENT_SPEED_MODIFIER_1)) {
            movementSpeedAttribute.method_6202(LICH_MOVEMENT_SPEED_MODIFIER_1);
        }
        if (movementSpeedAttribute.method_6196(LICH_MOVEMENT_SPEED_MODIFIER_2)) {
            movementSpeedAttribute.method_6202(LICH_MOVEMENT_SPEED_MODIFIER_2);
        }
        if (healthAttribute.method_6196(LICH_HEALTH_MODIFIER_0)) {
            healthAttribute.method_6202(LICH_HEALTH_MODIFIER_0);
        }
        if (healthAttribute.method_6196(LICH_HEALTH_MODIFIER_1)) {
            healthAttribute.method_6202(LICH_HEALTH_MODIFIER_1);
        }
        if (healthAttribute.method_6196(LICH_HEALTH_MODIFIER_2)) {
            healthAttribute.method_6202(LICH_HEALTH_MODIFIER_2);
        }
        if (armorAttribute.method_6196(LICH_ARMOR_MODIFIER)) {
            armorAttribute.method_6202(LICH_ARMOR_MODIFIER);
        }
        if (cachedSouls < 0) {
        }
        switch (cachedSouls) {
            case 0:
                if (!attackDamageAttribute.method_6196(LICH_STRENGTH_MODIFIER_0)) {
                    attackDamageAttribute.method_26837(LICH_STRENGTH_MODIFIER_0);
                }
                if (!healthAttribute.method_6196(LICH_HEALTH_MODIFIER_0)) {
                    healthAttribute.method_26837(LICH_HEALTH_MODIFIER_0);
                }
                if (!movementSpeedAttribute.method_6196(LICH_MOVEMENT_SPEED_MODIFIER_0)) {
                    movementSpeedAttribute.method_26837(LICH_MOVEMENT_SPEED_MODIFIER_0);
                }
                break;
            case 1:
            case 2:
                if (!healthAttribute.method_6196(LICH_HEALTH_MODIFIER_1)) {
                    healthAttribute.method_26837(LICH_HEALTH_MODIFIER_1);
                }
                if (!movementSpeedAttribute.method_6196(LICH_MOVEMENT_SPEED_MODIFIER_1)) {
                    movementSpeedAttribute.method_26837(LICH_MOVEMENT_SPEED_MODIFIER_1);
                }
                break;
            case 3:
            case 4:
                if (!healthAttribute.method_6196(LICH_HEALTH_MODIFIER_2)) {
                    healthAttribute.method_26837(LICH_HEALTH_MODIFIER_2);
                }
                if (!attackDamageAttribute.method_6196(LICH_STRENGTH_MODIFIER_1)) {
                    attackDamageAttribute.method_26837(LICH_STRENGTH_MODIFIER_1);
                }
                if (!movementSpeedAttribute.method_6196(LICH_MOVEMENT_SPEED_MODIFIER_2)) {
                    movementSpeedAttribute.method_26837(LICH_MOVEMENT_SPEED_MODIFIER_2);
                }
                break;
            case 5:
                if (!attackDamageAttribute.method_6196(LICH_STRENGTH_MODIFIER_1)) {
                    attackDamageAttribute.method_26837(LICH_STRENGTH_MODIFIER_1);
                }
                if (!armorAttribute.method_6196(LICH_ARMOR_MODIFIER)) {
                    armorAttribute.method_26837(LICH_ARMOR_MODIFIER);
                }
                if (!movementSpeedAttribute.method_6196(LICH_MOVEMENT_SPEED_MODIFIER_2)) {
                    movementSpeedAttribute.method_26837(LICH_MOVEMENT_SPEED_MODIFIER_2);
                }
                break;
            case 6:
            case 7:
            case 8:
                if (!attackDamageAttribute.method_6196(LICH_STRENGTH_MODIFIER_2)) {
                    attackDamageAttribute.method_26837(LICH_STRENGTH_MODIFIER_2);
                }
                if (!armorAttribute.method_6196(LICH_ARMOR_MODIFIER)) {
                    armorAttribute.method_26837(LICH_ARMOR_MODIFIER);
                }
                if (!movementSpeedAttribute.method_6196(LICH_MOVEMENT_SPEED_MODIFIER_2)) {
                    movementSpeedAttribute.method_26837(LICH_MOVEMENT_SPEED_MODIFIER_2);
                }
                break;
        }
    }

    public static boolean revive(class_1309 lich, class_1282 source, int lastRevive) {
        class_3545<class_3218, PhylacteryBlockEntity> phylactery = getPhylactery(lich);
        boolean silver = BewitchmentAPI.isSourceFromSilver(source);
        if (phylactery == null) {
            return false;
        }
        if (((PhylacteryBlockEntity) phylactery.method_15441()).drainSoul(silver ? 2 : 1)) {
            lich.method_6033(lich.method_6063());
            lich.method_6012();
            lich.method_6092(new class_1293(class_1294.field_5898, 100, 1));
            lich.method_6092(new class_1293(class_1294.field_5918, 200, 0));
            lich.method_6092(new class_1293(BWStatusEffects.ETHEREAL, 200, 0));
            LichRevivePacket.send(lich);
            if (lich instanceof class_1657) {
                class_1657 player = (class_1657) lich;
                if (BWComponents.TRANSFORMATION_COMPONENT.get(player).isAlternateForm()) {
                    BWComponents.TRANSFORMATION_COMPONENT.get(player).setAlternateForm(false);
                }
            }
            if ((lich instanceof class_3222) && (silver || lich.method_37908().method_48963().method_48829() == source || (lastRevive < 600 && lich.method_5715()))) {
                if (!((class_3218) phylactery.method_15442()).equals(lich.method_37908())) {
                    ((class_3222) lich).method_14251((class_3218) phylactery.method_15442(), lich.method_23317(), lich.method_23318(), lich.method_23321(), lich.method_36454(), lich.method_36455());
                }
                BWUtil.attemptTeleport(lich, ((PhylacteryBlockEntity) phylactery.method_15441()).method_11016(), 2, false);
                LichRevivePacket.send(lich);
            }
            return !silver;
        }
        return false;
    }

    public static class_3545<class_3218, PhylacteryBlockEntity> getPhylactery(class_1309 player) {
        if (player.method_37908() instanceof class_3218) {
            for (class_3218 serverWorld : player.method_37908().method_8503().method_3738()) {
                BSMWorldState worldState = BSMWorldState.get(serverWorld);
                if (BSMWorldState.phylacteries.containsKey(player.method_5667())) {
                    class_2586 entity = serverWorld.method_8321(BSMWorldState.phylacteries.get(player.method_5667()));
                    if (entity instanceof PhylacteryBlockEntity) {
                        return new class_3545<>(serverWorld, (PhylacteryBlockEntity) entity);
                    }
                    worldState.removePhylactery(player.method_5667());
                }
            }
            return null;
        }
        return null;
    }

    public static UUID getPlayerForPhylactery(BSMWorldState worldState, class_2338 pos) {
        for (UUID uuid : BSMWorldState.phylacteries.keySet()) {
            if (BSMWorldState.phylacteries.get(uuid).equals(pos)) {
                return uuid;
            }
        }
        return null;
    }
}
