package com.terraformersmc.terraform.leaves.block;

import net.minecraft.class_1750;
import net.minecraft.class_1922;
import net.minecraft.class_1936;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2397;
import net.minecraft.class_2680;
import net.minecraft.class_3218;
import net.minecraft.class_3481;
import net.minecraft.class_3610;
import net.minecraft.class_3612;
import net.minecraft.class_4970;
import net.minecraft.class_5819;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/terraform-wood-api-v1-7.0.1.jar:com/terraformersmc/terraform/leaves/block/ExtendedLeavesBlock.class */
public class ExtendedLeavesBlock extends class_2397 {
    public static final int MAX_DISTANCE = 14;

    public ExtendedLeavesBlock(class_4970.class_2251 settings) {
        super(settings);
        method_9590((class_2680) ((class_2680) ((class_2680) this.field_10647.method_11664().method_11657(field_11199, 14)).method_11657(field_11200, false)).method_11657(field_38227, false));
    }

    public boolean method_9542(class_2680 state) {
        return ((Integer) state.method_11654(field_11199)).intValue() == 14 && !((Boolean) state.method_11654(field_11200)).booleanValue();
    }

    public void method_9514(class_2680 state, class_3218 world, class_2338 pos, class_5819 random) {
        if (method_42311(state)) {
            method_9497(state, world, pos);
            world.method_8650(pos, false);
        }
    }

    protected boolean method_42311(class_2680 state) {
        return !((Boolean) state.method_11654(field_11200)).booleanValue() && ((Integer) state.method_11654(field_11199)).intValue() == 14;
    }

    public void method_9588(class_2680 state, class_3218 world, class_2338 pos, class_5819 random) {
        world.method_8652(pos, updateDistanceFromLogs(state, world, pos), 3);
    }

    public int method_9505(class_2680 state, class_1922 view, class_2338 pos) {
        return 0;
    }

    public class_2680 method_9559(class_2680 state, class_2350 direction, class_2680 neighborState, class_1936 world, class_2338 pos, class_2338 neighborPos) {
        if (((Boolean) state.method_11654(field_38227)).booleanValue()) {
            world.method_39281(pos, class_3612.field_15910, class_3612.field_15910.method_15789(world));
        }
        int distance = getDistanceFromLog(neighborState) + 1;
        if (distance != 1 || ((Integer) state.method_11654(field_11199)).intValue() != distance) {
            world.method_39279(pos, this, 1);
        }
        return state;
    }

    private static class_2680 updateDistanceFromLogs(class_2680 state, class_1936 world, class_2338 pos) {
        int distance = 14;
        class_2338.class_2339 mutable = new class_2338.class_2339();
        for (class_2350 direction : class_2350.values()) {
            mutable.method_25505(pos, direction);
            distance = Math.min(distance, getDistanceFromLog(world.method_8320(mutable)) + 1);
            if (distance == 1) {
                break;
            }
        }
        return (class_2680) state.method_11657(field_11199, Integer.valueOf(distance));
    }

    private static int getDistanceFromLog(class_2680 state) {
        int distance;
        if (state.method_26164(class_3481.field_15475)) {
            return 0;
        }
        class_2248 block = state.method_26204();
        if (block instanceof ExtendedLeavesBlock) {
            return ((Integer) state.method_11654(field_11199)).intValue();
        }
        if (!(block instanceof class_2397) || (distance = ((Integer) state.method_11654(field_11199)).intValue()) >= 7) {
            return 14;
        }
        return distance;
    }

    public class_2680 method_9605(class_1750 context) {
        class_3610 fluidState = context.method_8045().method_8316(context.method_8037());
        class_2680 blockState = (class_2680) ((class_2680) method_9564().method_11657(field_11200, true)).method_11657(field_38227, Boolean.valueOf(fluidState.method_15772() == class_3612.field_15910));
        return updateDistanceFromLogs(blockState, context.method_8045(), context.method_8037());
    }

    public boolean method_9522(class_2680 state, class_2680 neighborState, class_2350 offset) {
        return neighborState.method_26204() instanceof ExtendedLeavesBlock;
    }
}
