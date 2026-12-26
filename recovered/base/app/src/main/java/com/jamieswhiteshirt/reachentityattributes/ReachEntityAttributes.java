package com.jamieswhiteshirt.reachentityattributes;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import javax.annotation.ParametersAreNonnullByDefault;
import net.fabricmc.api.ModInitializer;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1320;
import net.minecraft.class_1324;
import net.minecraft.class_1329;
import net.minecraft.class_1657;
import net.minecraft.class_1937;
import net.minecraft.class_2378;
import net.minecraft.class_2960;
import net.minecraft.class_7923;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/reach-entity-attributes-2.4.0.jar:com/jamieswhiteshirt/reachentityattributes/ReachEntityAttributes.class */
@ParametersAreNonnullByDefault
public final class ReachEntityAttributes implements ModInitializer {
    public static final String MOD_ID = "reach-entity-attributes";
    public static final class_1320 REACH = make("reach", 0.0d, -1024.0d, 1024.0d);
    public static final class_1320 ATTACK_RANGE = make("attack_range", 0.0d, -1024.0d, 1024.0d);

    public static double getReachDistance(final class_1309 entity, final double baseReachDistance) {
        class_1324 reachDistance = entity.method_5996(REACH);
        return reachDistance != null ? baseReachDistance + reachDistance.method_6194() : baseReachDistance;
    }

    public static double getSquaredReachDistance(final class_1309 entity, final double sqBaseReachDistance) {
        double reachDistance = getReachDistance(entity, Math.sqrt(sqBaseReachDistance));
        return reachDistance * reachDistance;
    }

    public static double getAttackRange(final class_1309 entity, final double baseAttackRange) {
        class_1324 attackRange = entity.method_5996(ATTACK_RANGE);
        return attackRange != null ? baseAttackRange + attackRange.method_6194() : baseAttackRange;
    }

    public static double getSquaredAttackRange(final class_1309 entity, final double sqBaseAttackRange) {
        double attackRange = getAttackRange(entity, Math.sqrt(sqBaseAttackRange));
        return attackRange * attackRange;
    }

    public static List<class_1657> getPlayersWithinReach(final class_1937 world, final int x3, final int y2, final int z2, final double baseReachDistance) {
        return getPlayersWithinReach(player -> {
            return true;
        }, world, x3, y2, z2, baseReachDistance);
    }

    public static List<class_1657> getPlayersWithinReach(final Predicate<class_1657> viewerPredicate, final class_1937 world, final int x3, final int y2, final int z2, final double baseReachDistance) {
        List<class_1657> playersWithinReach = new ArrayList<>(0);
        for (class_1657 player : world.method_18456()) {
            if (viewerPredicate.test(player)) {
                double reach = getReachDistance(player, baseReachDistance);
                double dx = (((double) x3) + 0.5d) - player.method_23317();
                double dy = (((double) y2) + 0.5d) - player.method_23320();
                double dz = (((double) z2) + 0.5d) - player.method_23321();
                if ((dx * dx) + (dy * dy) + (dz * dz) <= reach * reach) {
                    playersWithinReach.add(player);
                }
            }
        }
        return playersWithinReach;
    }

    public static boolean isWithinAttackRange(final class_1657 player, final class_1297 entity) {
        return player.method_5858(entity) <= getSquaredAttackRange(player, 64.0d);
    }

    private static class_1320 make(final String name, final double base, final double min, final double max) {
        return new class_1329("attribute.name.generic.reach-entity-attributes." + name, base, min, max).method_26829(true);
    }

    public void onInitialize() {
        class_2378.method_10230(class_7923.field_41190, new class_2960(MOD_ID, "reach"), REACH);
        class_2378.method_10230(class_7923.field_41190, new class_2960(MOD_ID, "attack_range"), ATTACK_RANGE);
    }
}
