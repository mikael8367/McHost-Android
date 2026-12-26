package com.terraformersmc.terraform.wood.block;

import java.util.function.Supplier;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.registry.StrippableBlockRegistry;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1657;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1922;
import net.minecraft.class_1936;
import net.minecraft.class_1937;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2397;
import net.minecraft.class_2398;
import net.minecraft.class_2498;
import net.minecraft.class_259;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2689;
import net.minecraft.class_2746;
import net.minecraft.class_2769;
import net.minecraft.class_3419;
import net.minecraft.class_3612;
import net.minecraft.class_3620;
import net.minecraft.class_3726;
import net.minecraft.class_3965;
import net.minecraft.class_4970;
import net.minecraft.class_5819;
import net.minecraft.class_5945;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/terraform-wood-api-v1-7.0.1.jar:com/terraformersmc/terraform/wood/block/SmallLogBlock.class */
public class SmallLogBlock extends BareSmallLogBlock {
    public static final class_2746 HAS_LEAVES = class_2746.method_11825("has_leaves");
    private final class_2248 leaves;

    public SmallLogBlock(class_2248 leaves, class_4970.class_2251 settings) {
        super(settings);
        method_9590((class_2680) ((class_2680) ((class_2680) ((class_2680) ((class_2680) ((class_2680) ((class_2680) ((class_2680) ((class_2680) this.field_10647.method_11664().method_11657(AXIS, class_2350.class_2351.field_11052)).method_11657(UP, false)).method_11657(DOWN, false)).method_11657(WEST, false)).method_11657(EAST, false)).method_11657(NORTH, false)).method_11657(SOUTH, false)).method_11657(WATERLOGGED, false)).method_11657(HAS_LEAVES, false));
        this.leaves = leaves;
    }

    @Deprecated(forRemoval = true, since = "6.1.0")
    public SmallLogBlock(class_2248 leaves, Supplier<class_2248> stripped, class_4970.class_2251 settings) {
        this(leaves, settings);
        if (stripped != null) {
            StrippableBlockRegistry.register(this, stripped.get());
        }
    }

    public static SmallLogBlock of(class_2248 leaves, class_3620 color) {
        return new SmallLogBlock(leaves, class_4970.class_2251.method_9637().method_51520(state -> {
            return ((Boolean) state.method_11654(HAS_LEAVES)).booleanValue() ? leaves.method_26403() : color;
        }).method_9632(2.0f).method_9626(class_2498.field_11547).method_50013());
    }

    public static SmallLogBlock of(class_2248 leaves, class_3620 wood, class_3620 bark) {
        return new SmallLogBlock(leaves, class_4970.class_2251.method_9637().method_51520(state -> {
            if (((Boolean) state.method_11654(HAS_LEAVES)).booleanValue()) {
                return leaves.method_26403();
            }
            return ((Boolean) state.method_11654(UP)).booleanValue() ? wood : bark;
        }).method_9632(2.0f).method_9626(class_2498.field_11547).method_50013());
    }

    @Environment(EnvType.CLIENT)
    public void method_9496(class_2680 state, class_1937 world, class_2338 pos, class_5819 random) {
        if (!((Boolean) state.method_11654(HAS_LEAVES)).booleanValue() || !world.method_8520(pos.method_10084()) || random.method_43048(15) != 1) {
            return;
        }
        class_2338 lv = pos.method_10074();
        class_2680 lv2 = world.method_8320(lv);
        if (lv2.method_26225() && lv2.method_26206(world, lv, class_2350.field_11036)) {
            return;
        }
        class_5945.method_49099(world, pos, random, class_2398.field_11232);
    }

    public class_1269 method_9534(class_2680 state, class_1937 world, class_2338 pos, class_1657 player, class_1268 hand, class_3965 result) {
        class_1799 held = player.method_5998(hand);
        if (held.method_7947() >= 1 && held.method_7909() == class_1792.field_8003.get(this.leaves) && !((Boolean) state.method_11654(HAS_LEAVES)).booleanValue()) {
            if (!player.method_7337()) {
                held.method_7934(1);
            }
            class_2498 sounds = this.leaves.method_9564().method_26231();
            world.method_8396(player, pos, sounds.method_10598(), class_3419.field_15245, (sounds.method_10597() + 1.0f) / 2.0f, sounds.method_10599() * 0.8f);
            class_2680 state2 = (class_2680) state.method_11657(HAS_LEAVES, true);
            if (((Boolean) state2.method_11654(UP)).booleanValue() && (world.method_8320(pos.method_10084()).method_26204() instanceof class_2397)) {
                state2 = (class_2680) state2.method_11657(UP, false);
            }
            if (((Boolean) state2.method_11654(DOWN)).booleanValue() && (world.method_8320(pos.method_10074()).method_26204() instanceof class_2397)) {
                state2 = (class_2680) state2.method_11657(DOWN, false);
            }
            if (((Boolean) state2.method_11654(WEST)).booleanValue() && (world.method_8320(pos.method_10067()).method_26204() instanceof class_2397)) {
                state2 = (class_2680) state2.method_11657(WEST, false);
            }
            if (((Boolean) state2.method_11654(EAST)).booleanValue() && (world.method_8320(pos.method_10078()).method_26204() instanceof class_2397)) {
                state2 = (class_2680) state2.method_11657(EAST, false);
            }
            if (((Boolean) state2.method_11654(NORTH)).booleanValue() && (world.method_8320(pos.method_10095()).method_26204() instanceof class_2397)) {
                state2 = (class_2680) state2.method_11657(NORTH, false);
            }
            if (((Boolean) state2.method_11654(SOUTH)).booleanValue() && (world.method_8320(pos.method_10072()).method_26204() instanceof class_2397)) {
                state2 = (class_2680) state2.method_11657(SOUTH, false);
            }
            world.method_8501(pos, method_9582(state, state2, world, pos));
            return class_1269.field_5812;
        }
        return class_1269.field_5814;
    }

    @Override // com.terraformersmc.terraform.wood.block.BareSmallLogBlock
    protected void method_9515(class_2689.class_2690<class_2248, class_2680> builder) {
        super.method_9515(builder);
        builder.method_11667(new class_2769[]{HAS_LEAVES});
    }

    protected boolean shouldConnectTo(class_2680 state, boolean solid, boolean leaves) {
        class_2248 block = state.method_26204();
        return solid || (!leaves && (block instanceof class_2397)) || (block instanceof BareSmallLogBlock);
    }

    @Override // com.terraformersmc.terraform.wood.block.BareSmallLogBlock
    public class_2680 getNeighborUpdateState(class_2680 state, class_2350 fromDirection, class_2680 neighbor, class_1936 world, class_2338 pos, class_2338 neighborPos) {
        if (((Boolean) state.method_11654(WATERLOGGED)).booleanValue()) {
            world.method_39281(pos, class_3612.field_15910, class_3612.field_15910.method_15789(world));
        }
        boolean leaves = ((Boolean) state.method_11654(HAS_LEAVES)).booleanValue();
        boolean up = (fromDirection == class_2350.field_11036 && shouldConnectTo(neighbor, neighbor.method_26206(world, neighborPos, class_2350.field_11033), leaves)) || ((Boolean) state.method_11654(UP)).booleanValue();
        boolean down = (fromDirection == class_2350.field_11033 && shouldConnectTo(neighbor, neighbor.method_26206(world, neighborPos, class_2350.field_11036), leaves)) || ((Boolean) state.method_11654(DOWN)).booleanValue();
        boolean north = (fromDirection == class_2350.field_11043 && shouldConnectTo(neighbor, neighbor.method_26206(world, neighborPos, class_2350.field_11035), leaves)) || ((Boolean) state.method_11654(NORTH)).booleanValue();
        boolean east = (fromDirection == class_2350.field_11034 && shouldConnectTo(neighbor, neighbor.method_26206(world, neighborPos, class_2350.field_11039), leaves)) || ((Boolean) state.method_11654(EAST)).booleanValue();
        boolean south = (fromDirection == class_2350.field_11035 && shouldConnectTo(neighbor, neighbor.method_26206(world, neighborPos, class_2350.field_11043), leaves)) || ((Boolean) state.method_11654(SOUTH)).booleanValue();
        boolean west = (fromDirection == class_2350.field_11039 && shouldConnectTo(neighbor, neighbor.method_26206(world, neighborPos, class_2350.field_11034), leaves)) || ((Boolean) state.method_11654(WEST)).booleanValue();
        return (class_2680) ((class_2680) ((class_2680) ((class_2680) ((class_2680) ((class_2680) state.method_11657(UP, Boolean.valueOf(up))).method_11657(DOWN, Boolean.valueOf(down))).method_11657(NORTH, Boolean.valueOf(north))).method_11657(EAST, Boolean.valueOf(east))).method_11657(SOUTH, Boolean.valueOf(south))).method_11657(WEST, Boolean.valueOf(west));
    }

    @Override // com.terraformersmc.terraform.wood.block.BareSmallLogBlock
    public class_265 method_9530(class_2680 state, class_1922 view, class_2338 pos, class_3726 context) {
        return ((Boolean) state.method_11654(HAS_LEAVES)).booleanValue() ? class_259.method_1077() : this.boundingShapes[getShapeIndex(state)];
    }

    @Override // com.terraformersmc.terraform.wood.block.BareSmallLogBlock
    public class_265 method_9549(class_2680 state, class_1922 view, class_2338 pos, class_3726 context) {
        return ((Boolean) state.method_11654(HAS_LEAVES)).booleanValue() ? class_259.method_1077() : this.collisionShapes[getShapeIndex(state)];
    }

    public class_265 method_9571(class_2680 state, class_1922 world, class_2338 pos) {
        return this.collisionShapes[getShapeIndex(state)];
    }

    public class_265 method_26159(class_2680 state, class_1922 world, class_2338 pos, class_3726 context) {
        return this.collisionShapes[getShapeIndex(state)];
    }
}
