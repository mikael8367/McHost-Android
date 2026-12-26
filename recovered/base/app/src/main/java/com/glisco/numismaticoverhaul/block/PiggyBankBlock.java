package com.glisco.numismaticoverhaul.block;

import com.glisco.numismaticoverhaul.NumismaticOverhaul;
import io.wispforest.owo.ops.WorldOps;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Stream;
import net.fabricmc.fabric.api.object.builder.v1.block.FabricBlockSettings;
import net.minecraft.class_1264;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1297;
import net.minecraft.class_1540;
import net.minecraft.class_1542;
import net.minecraft.class_1657;
import net.minecraft.class_1750;
import net.minecraft.class_1799;
import net.minecraft.class_181;
import net.minecraft.class_1922;
import net.minecraft.class_1937;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2343;
import net.minecraft.class_2350;
import net.minecraft.class_2383;
import net.minecraft.class_243;
import net.minecraft.class_2586;
import net.minecraft.class_259;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2689;
import net.minecraft.class_2769;
import net.minecraft.class_2960;
import net.minecraft.class_3419;
import net.minecraft.class_3726;
import net.minecraft.class_3908;
import net.minecraft.class_3965;
import net.minecraft.class_8567;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/block/PiggyBankBlock.class */
public class PiggyBankBlock extends class_2383 implements class_2343 {
    private static final class_265 NORTH_SHAPE = (class_265) Stream.of((Object[]) new class_265[]{class_2248.method_9541(7.0d, 2.0d, 4.0d, 9.0d, 4.0d, 5.0d), class_2248.method_9541(5.0d, 1.0d, 5.0d, 11.0d, 6.0d, 11.0d), class_2248.method_9541(5.0d, 0.0d, 5.0d, 6.0d, 1.0d, 7.0d), class_2248.method_9541(5.0d, 0.0d, 9.0d, 6.0d, 1.0d, 11.0d), class_2248.method_9541(10.0d, 0.0d, 9.0d, 11.0d, 1.0d, 11.0d), class_2248.method_9541(10.0d, 0.0d, 5.0d, 11.0d, 1.0d, 7.0d)}).reduce(class_259::method_1084).get();
    private static final class_265 SOUTH_SHAPE = (class_265) Stream.of((Object[]) new class_265[]{class_2248.method_9541(7.0d, 2.0d, 11.0d, 9.0d, 4.0d, 12.0d), class_2248.method_9541(5.0d, 1.0d, 5.0d, 11.0d, 6.0d, 11.0d), class_2248.method_9541(10.0d, 0.0d, 9.0d, 11.0d, 1.0d, 11.0d), class_2248.method_9541(10.0d, 0.0d, 5.0d, 11.0d, 1.0d, 7.0d), class_2248.method_9541(5.0d, 0.0d, 5.0d, 6.0d, 1.0d, 7.0d), class_2248.method_9541(5.0d, 0.0d, 9.0d, 6.0d, 1.0d, 11.0d)}).reduce(class_259::method_1084).get();
    private static final class_265 EAST_SHAPE = (class_265) Stream.of((Object[]) new class_265[]{class_2248.method_9541(11.0d, 2.0d, 7.0d, 12.0d, 4.0d, 9.0d), class_2248.method_9541(5.0d, 1.0d, 5.0d, 11.0d, 6.0d, 11.0d), class_2248.method_9541(9.0d, 0.0d, 5.0d, 11.0d, 1.0d, 6.0d), class_2248.method_9541(5.0d, 0.0d, 5.0d, 7.0d, 1.0d, 6.0d), class_2248.method_9541(5.0d, 0.0d, 10.0d, 7.0d, 1.0d, 11.0d), class_2248.method_9541(9.0d, 0.0d, 10.0d, 11.0d, 1.0d, 11.0d)}).reduce(class_259::method_1084).get();
    private static final class_265 WEST_SHAPE = (class_265) Stream.of((Object[]) new class_265[]{class_2248.method_9541(4.0d, 2.0d, 7.0d, 5.0d, 4.0d, 9.0d), class_2248.method_9541(5.0d, 1.0d, 5.0d, 11.0d, 6.0d, 11.0d), class_2248.method_9541(5.0d, 0.0d, 10.0d, 7.0d, 1.0d, 11.0d), class_2248.method_9541(9.0d, 0.0d, 10.0d, 11.0d, 1.0d, 11.0d), class_2248.method_9541(9.0d, 0.0d, 5.0d, 11.0d, 1.0d, 6.0d), class_2248.method_9541(5.0d, 0.0d, 5.0d, 7.0d, 1.0d, 6.0d)}).reduce(class_259::method_1084).get();

    public PiggyBankBlock() {
        super(FabricBlockSettings.create().strength(1.25f, 4.2f));
    }

    protected void method_9515(class_2689.class_2690<class_2248, class_2680> builder) {
        builder.method_11667(new class_2769[]{field_11177});
    }

    @Nullable
    public class_2680 method_9605(class_1750 ctx) {
        return (class_2680) method_9564().method_11657(field_11177, ctx.method_8042().method_10153());
    }

    /* JADX INFO: renamed from: com.glisco.numismaticoverhaul.block.PiggyBankBlock$1, reason: invalid class name */
    /* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/block/PiggyBankBlock$1.class */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$net$minecraft$util$math$Direction = new int[class_2350.values().length];

        static {
            try {
                $SwitchMap$net$minecraft$util$math$Direction[class_2350.field_11035.ordinal()] = 1;
            } catch (NoSuchFieldError e10) {
            }
            try {
                $SwitchMap$net$minecraft$util$math$Direction[class_2350.field_11039.ordinal()] = 2;
            } catch (NoSuchFieldError e11) {
            }
            try {
                $SwitchMap$net$minecraft$util$math$Direction[class_2350.field_11034.ordinal()] = 3;
            } catch (NoSuchFieldError e12) {
            }
        }
    }

    public class_265 method_9530(class_2680 state, class_1922 world, class_2338 pos, class_3726 context) {
        switch (AnonymousClass1.$SwitchMap$net$minecraft$util$math$Direction[state.method_11654(field_11177).ordinal()]) {
            case 1:
                return SOUTH_SHAPE;
            case 2:
                return WEST_SHAPE;
            case 3:
                return EAST_SHAPE;
            default:
                return NORTH_SHAPE;
        }
    }

    public class_1269 method_9534(class_2680 state, class_1937 world, class_2338 pos, class_1657 player, class_1268 hand, class_3965 hit) {
        if (!world.field_9236) {
            class_3908 class_3908VarMethod_8321 = world.method_8321(pos);
            if (class_3908VarMethod_8321 instanceof class_3908) {
                class_3908 factory = class_3908VarMethod_8321;
                player.method_17355(factory);
            }
        }
        return class_1269.field_5812;
    }

    public void method_9554(class_1937 world, class_2680 state, class_2338 pos, class_1297 entity, float fallDistance) {
        if (entity instanceof class_1540) {
            class_1540 fallingBlock = (class_1540) entity;
            if (fallingBlock.method_6962().method_26164(NumismaticOverhaul.VERY_HEAVY_BLOCKS) && !world.field_9236) {
                class_2586 class_2586VarMethod_8321 = world.method_8321(pos);
                if (class_2586VarMethod_8321 instanceof PiggyBankBlockEntity) {
                    PiggyBankBlockEntity piggyBank = (PiggyBankBlockEntity) class_2586VarMethod_8321;
                    class_1264.method_17349(world, pos.method_10093(world.method_8320(pos).method_11654(field_11177).method_10153()), piggyBank.inventory());
                }
                world.method_8650(pos, false);
                WorldOps.playSound(world, pos, NumismaticOverhaul.PIGGY_BANK_BREAK, class_3419.field_15245);
                NumismaticOverhaul.PIGGY_BANK_BROKEN.spawn(world, class_243.method_24954(pos), Integer.valueOf(Math.round(fallDistance)));
            }
        }
        super.method_9554(world, state, pos, entity, fallDistance);
    }

    public void method_9576(class_1937 world, class_2338 pos, class_2680 state, class_1657 player) {
        class_2586 class_2586VarMethod_8321 = world.method_8321(pos);
        if (class_2586VarMethod_8321 instanceof PiggyBankBlockEntity) {
            PiggyBankBlockEntity piggyBank = (PiggyBankBlockEntity) class_2586VarMethod_8321;
            if (player.method_7337() && !world.field_9236 && !piggyBank.inventory().stream().allMatch((v0) -> {
                return v0.method_7960();
            })) {
                class_1799 stack = new class_1799(NumismaticOverhaulBlocks.PIGGY_BANK);
                piggyBank.method_38240(stack);
                class_1542 var = new class_1542(world, ((double) pos.method_10263()) + 0.5d, ((double) pos.method_10264()) + 0.5d, ((double) pos.method_10260()) + 0.5d, stack);
                var.method_6988();
                world.method_8649(var);
            }
        }
        super.method_9576(world, pos, state, player);
    }

    public List<class_1799> method_9560(class_2680 state, class_8567.class_8568 builder) {
        Object objMethod_51876 = builder.method_51876(class_181.field_1228);
        if (objMethod_51876 instanceof PiggyBankBlockEntity) {
            PiggyBankBlockEntity piggyBank = (PiggyBankBlockEntity) objMethod_51876;
            class_1799 tool = (class_1799) builder.method_51876(class_181.field_1229);
            if (tool != null && tool.method_7938() && Objects.equals(tool.method_7964().getString(), "Hammer")) {
                WorldOps.playSound(piggyBank.method_10997(), piggyBank.method_11016(), NumismaticOverhaul.PIGGY_BANK_BREAK, class_3419.field_15245);
                NumismaticOverhaul.PIGGY_BANK_BROKEN.spawn(piggyBank.method_10997(), class_243.method_24954(piggyBank.method_11016()), 5);
                ArrayList<class_1799> drops = new ArrayList<>(super.method_9560(state, builder));
                Stream streamFilter = piggyBank.inventory().stream().filter(stack -> {
                    return !stack.method_7960();
                });
                Objects.requireNonNull(drops);
                streamFilter.forEach((v1) -> {
                    r1.add(v1);
                });
                return drops;
            }
            builder.method_51872(new class_2960("contents"), consumer -> {
                piggyBank.inventory().forEach(consumer);
            });
        }
        return super.method_9560(state, builder);
    }

    @Nullable
    public class_2586 method_10123(class_2338 pos, class_2680 state) {
        return new PiggyBankBlockEntity(pos, state);
    }
}
