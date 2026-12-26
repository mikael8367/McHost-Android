package dev.mrsterner.besmirchment.common.block;

import dev.mrsterner.besmirchment.common.block.entity.PhylacteryBlockEntity;
import dev.mrsterner.besmirchment.common.entity.LichGemItem;
import dev.mrsterner.besmirchment.common.transformation.LichAccessor;
import dev.mrsterner.besmirchment.common.transformation.LichLogic;
import dev.mrsterner.besmirchment.common.world.BSMWorldState;
import java.util.UUID;
import moriyashiine.bewitchment.common.registry.BWSoundEvents;
import net.fabricmc.fabric.api.networking.v1.PlayerLookup;
import net.fabricmc.fabric.api.object.builder.v1.block.FabricBlockSettings;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1750;
import net.minecraft.class_1799;
import net.minecraft.class_1922;
import net.minecraft.class_1936;
import net.minecraft.class_1937;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2343;
import net.minecraft.class_2350;
import net.minecraft.class_2561;
import net.minecraft.class_2586;
import net.minecraft.class_259;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2689;
import net.minecraft.class_2741;
import net.minecraft.class_2769;
import net.minecraft.class_3218;
import net.minecraft.class_3419;
import net.minecraft.class_3532;
import net.minecraft.class_3545;
import net.minecraft.class_3610;
import net.minecraft.class_3612;
import net.minecraft.class_3619;
import net.minecraft.class_3620;
import net.minecraft.class_3737;
import net.minecraft.class_3965;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:dev/mrsterner/besmirchment/common/block/PhylacteryBlock.class */
public class PhylacteryBlock extends class_2248 implements class_2343, class_3737 {
    public PhylacteryBlock() {
        super(FabricBlockSettings.copyOf(class_2246.field_22108).materialColor(class_3620.field_15995).luminance(10));
    }

    @Nullable
    public class_2586 method_10123(class_2338 pos, class_2680 state) {
        return new PhylacteryBlockEntity(pos, state);
    }

    public class_265 method_9571(class_2680 state, class_1922 world, class_2338 pos) {
        return class_259.method_1073();
    }

    public class_3619 getPistonBehavior(class_2680 state) {
        return class_3619.field_15972;
    }

    public class_1269 method_9534(class_2680 state, class_1937 world, class_2338 pos, class_1657 player, class_1268 hand, class_3965 hit) {
        boolean client = world.field_9236;
        class_2586 phylactery = world.method_8321(pos);
        if (!client && (phylactery instanceof PhylacteryBlockEntity)) {
            class_1799 stack = player.method_5998(hand);
            if (LichGemItem.isSouled(stack)) {
                if (((PhylacteryBlockEntity) phylactery).addSouls(1) > 0) {
                    if (!player.method_7337()) {
                        LichGemItem.setSouled(stack, false);
                    }
                    world.method_8396((class_1657) null, pos, BWSoundEvents.ENTITY_GENERIC_PLING, class_3419.field_15245, 0.8f, class_3532.method_15344(world.field_9229, 0.8f, 1.5f));
                }
            } else {
                int soulCount = ((PhylacteryBlockEntity) phylactery).souls;
                if (soulCount == 1) {
                    player.method_7353(class_2561.method_43469("message.besmirchment.phylactery_soul", new Object[]{Integer.valueOf(((PhylacteryBlockEntity) phylactery).souls)}), true);
                } else {
                    player.method_7353(class_2561.method_43469("message.besmirchment.phylactery_souls", new Object[]{Integer.valueOf(((PhylacteryBlockEntity) phylactery).souls)}), true);
                }
            }
            ((PhylacteryBlockEntity) phylactery).sync(world, pos);
        }
        return class_1269.method_29236(client);
    }

    @Nullable
    public class_2680 method_9605(class_1750 ctx) {
        return (class_2680) super.method_9605(ctx).method_11657(class_2741.field_12508, Boolean.valueOf(ctx.method_8045().method_8316(ctx.method_8037()).method_15772() == class_3612.field_15910));
    }

    public class_2680 method_9559(class_2680 state, class_2350 direction, class_2680 newState, class_1936 world, class_2338 pos, class_2338 posFrom) {
        if (((Boolean) state.method_11654(class_2741.field_12508)).booleanValue()) {
            world.method_39281(pos, class_3612.field_15910, class_3612.field_15910.method_15789(world));
        }
        return super.method_9559(state, direction, newState, world, pos, posFrom);
    }

    public class_3610 method_9545(class_2680 state) {
        return ((Boolean) state.method_11654(class_2741.field_12508)).booleanValue() ? class_3612.field_15910.method_15729(false) : super.method_9545(state);
    }

    public void method_9567(class_1937 world, class_2338 pos, class_2680 state, @Nullable class_1309 placer, class_1799 itemStack) {
        super.method_9567(world, pos, state, placer, itemStack);
        if (!world.field_9236 && (placer instanceof class_1657)) {
            BSMWorldState worldState = BSMWorldState.get(world);
            class_3545<class_3218, PhylacteryBlockEntity> existingPhylactery = LichLogic.getPhylactery(placer);
            int startSouls = 0;
            if (existingPhylactery != null) {
                startSouls = ((PhylacteryBlockEntity) existingPhylactery.method_15441()).souls;
                ((class_3218) existingPhylactery.method_15442()).method_8651(((PhylacteryBlockEntity) existingPhylactery.method_15441()).method_11016(), true, placer);
            }
            worldState.addPhylactery(placer.method_5667(), pos);
            if (world.method_8321(pos) instanceof PhylacteryBlockEntity) {
                ((PhylacteryBlockEntity) world.method_8321(pos)).addSouls(startSouls);
            }
        }
    }

    public void method_9536(class_2680 state, class_1937 world, class_2338 pos, class_2680 newState, boolean moved) {
        BSMWorldState worldState;
        UUID foundUUID;
        if (!world.field_9236 && state.method_26204() != newState.method_26204() && (foundUUID = LichLogic.getPlayerForPhylactery((worldState = BSMWorldState.get(world)), pos)) != null) {
            worldState.removePhylactery(foundUUID);
            for (LichAccessor lichAccessor : PlayerLookup.all(world.method_8503())) {
                if (lichAccessor.method_5667().equals(foundUUID)) {
                    lichAccessor.updateCachedSouls();
                }
            }
        }
        super.method_9536(state, world, pos, newState, moved);
    }

    protected void method_9515(class_2689.class_2690<class_2248, class_2680> builder) {
        builder.method_11667(new class_2769[]{class_2741.field_12508});
    }
}
