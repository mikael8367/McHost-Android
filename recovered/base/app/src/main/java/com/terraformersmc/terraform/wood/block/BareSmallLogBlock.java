package com.terraformersmc.terraform.wood.block;

import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import java.util.function.Supplier;
import net.fabricmc.fabric.api.registry.StrippableBlockRegistry;
import net.minecraft.class_10;
import net.minecraft.class_1309;
import net.minecraft.class_1750;
import net.minecraft.class_1799;
import net.minecraft.class_1922;
import net.minecraft.class_1936;
import net.minecraft.class_1937;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2415;
import net.minecraft.class_2470;
import net.minecraft.class_2498;
import net.minecraft.class_259;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2689;
import net.minecraft.class_2741;
import net.minecraft.class_2746;
import net.minecraft.class_2754;
import net.minecraft.class_2769;
import net.minecraft.class_3610;
import net.minecraft.class_3612;
import net.minecraft.class_3620;
import net.minecraft.class_3726;
import net.minecraft.class_3737;
import net.minecraft.class_4970;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/terraform-wood-api-v1-7.0.1.jar:com/terraformersmc/terraform/wood/block/BareSmallLogBlock.class */
public class BareSmallLogBlock extends class_2248 implements class_3737 {
    public static final class_2754<class_2350.class_2351> AXIS = class_2741.field_12496;
    public static final class_2746 UP = class_2741.field_12519;
    public static final class_2746 DOWN = class_2741.field_12546;
    public static final class_2746 NORTH = class_2741.field_12489;
    public static final class_2746 EAST = class_2741.field_12487;
    public static final class_2746 SOUTH = class_2741.field_12540;
    public static final class_2746 WEST = class_2741.field_12527;
    public static final class_2746 WATERLOGGED = class_2741.field_12508;
    protected static final int UP_MASK = 1 << class_2350.field_11036.ordinal();
    protected static final int DOWN_MASK = 1 << class_2350.field_11033.ordinal();
    protected static final int NORTH_MASK = 1 << class_2350.field_11043.ordinal();
    protected static final int EAST_MASK = 1 << class_2350.field_11034.ordinal();
    protected static final int SOUTH_MASK = 1 << class_2350.field_11035.ordinal();
    protected static final int WEST_MASK = 1 << class_2350.field_11039.ordinal();
    protected final int LOG_RADIUS = 5;
    protected final class_265[] collisionShapes;
    protected final class_265[] boundingShapes;
    protected final Object2IntMap<class_2680> SHAPE_INDEX_CACHE;

    public BareSmallLogBlock(class_4970.class_2251 settings) {
        super(settings);
        this.LOG_RADIUS = 5;
        this.SHAPE_INDEX_CACHE = new Object2IntOpenHashMap();
        method_9590((class_2680) ((class_2680) ((class_2680) ((class_2680) ((class_2680) ((class_2680) ((class_2680) ((class_2680) this.field_10647.method_11664().method_11657(AXIS, class_2350.class_2351.field_11052)).method_11657(UP, false)).method_11657(DOWN, false)).method_11657(WEST, false)).method_11657(EAST, false)).method_11657(NORTH, false)).method_11657(SOUTH, false)).method_11657(WATERLOGGED, false));
        this.collisionShapes = createShapes(5.0d);
        this.boundingShapes = createShapes(5.0d);
    }

    @Deprecated(forRemoval = true, since = "6.1.0")
    public BareSmallLogBlock(Supplier<class_2248> stripped, class_4970.class_2251 settings) {
        this(settings);
        if (stripped != null) {
            StrippableBlockRegistry.register(this, stripped.get());
        }
    }

    public static BareSmallLogBlock of(class_3620 color) {
        return new BareSmallLogBlock(class_4970.class_2251.method_9637().method_31710(color).method_9632(2.0f).method_9626(class_2498.field_11547).method_50013());
    }

    public static BareSmallLogBlock of(class_3620 wood, class_3620 bark) {
        return new BareSmallLogBlock(class_4970.class_2251.method_9637().method_51520(state -> {
            return ((Boolean) state.method_11654(UP)).booleanValue() ? wood : bark;
        }).method_9632(2.0f).method_9626(class_2498.field_11547).method_50013());
    }

    protected int getShapeIndex(class_2680 requested) {
        return this.SHAPE_INDEX_CACHE.computeIntIfAbsent(requested, state -> {
            int mask = 0;
            if (((Boolean) state.method_11654(UP)).booleanValue()) {
                mask = 0 | UP_MASK;
            }
            if (((Boolean) state.method_11654(DOWN)).booleanValue()) {
                mask |= DOWN_MASK;
            }
            if (((Boolean) state.method_11654(NORTH)).booleanValue()) {
                mask |= NORTH_MASK;
            }
            if (((Boolean) state.method_11654(EAST)).booleanValue()) {
                mask |= EAST_MASK;
            }
            if (((Boolean) state.method_11654(SOUTH)).booleanValue()) {
                mask |= SOUTH_MASK;
            }
            if (((Boolean) state.method_11654(WEST)).booleanValue()) {
                mask |= WEST_MASK;
            }
            return mask;
        });
    }

    public class_265[] createShapes(double radius) {
        double lower = 8.0d - radius;
        double upper = 8.0d + radius;
        class_265 center = class_2248.method_9541(lower, lower, lower, upper, upper, upper);
        class_265 down = class_2248.method_9541(lower, 0.0d, lower, upper, lower, upper);
        class_265 up = class_2248.method_9541(lower, upper, lower, upper, 16.0d, upper);
        class_265 north = class_2248.method_9541(lower, lower, 0.0d, upper, upper, lower);
        class_265 south = class_2248.method_9541(lower, lower, upper, upper, upper, 16.0d);
        class_265 west = class_2248.method_9541(0.0d, lower, lower, lower, upper, upper);
        class_265 east = class_2248.method_9541(upper, lower, lower, 16.0d, upper, upper);
        class_265[] shapes = new class_265[64];
        for (int i4 = 0; i4 < 64; i4++) {
            class_265 shape = center;
            if ((i4 & DOWN_MASK) != 0) {
                shape = class_259.method_1084(shape, down);
            }
            if ((i4 & UP_MASK) != 0) {
                shape = class_259.method_1084(shape, up);
            }
            if ((i4 & NORTH_MASK) != 0) {
                shape = class_259.method_1084(shape, north);
            }
            if ((i4 & SOUTH_MASK) != 0) {
                shape = class_259.method_1084(shape, south);
            }
            if ((i4 & WEST_MASK) != 0) {
                shape = class_259.method_1084(shape, west);
            }
            if ((i4 & EAST_MASK) != 0) {
                shape = class_259.method_1084(shape, east);
            }
            shapes[i4] = shape;
        }
        return shapes;
    }

    protected void method_9515(class_2689.class_2690<class_2248, class_2680> builder) {
        super.method_9515(builder);
        builder.method_11667(new class_2769[]{AXIS, UP, DOWN, NORTH, SOUTH, EAST, WEST, WATERLOGGED});
    }

    private boolean shouldConnectTo(class_2680 state, boolean solid) {
        class_2248 block = state.method_26204();
        return solid || (block instanceof BareSmallLogBlock);
    }

    public void method_9567(class_1937 world, class_2338 pos, class_2680 state, class_1309 entity, class_1799 stack) {
        super.method_9567(world, pos, state, entity, stack);
        for (class_2350 direction : class_2350.values()) {
            class_2338 offsetPos = pos.method_10093(direction);
            class_2680 offsetState = world.method_8320(offsetPos);
            if (offsetState.method_26204() instanceof BareSmallLogBlock) {
                world.method_8501(offsetPos, getNeighborUpdateState(offsetState, direction.method_10153(), state, world, offsetPos, pos));
            }
        }
    }

    public class_2680 method_9605(class_1750 context) {
        class_1937 class_1937VarMethod_8045 = context.method_8045();
        class_2338 pos = context.method_8037();
        class_3610 fluid = context.method_8045().method_8316(context.method_8037());
        if (context.method_8036() == null) {
            return fluid.method_15772().equals(class_3612.field_15910) ? (class_2680) method_9564().method_11657(WATERLOGGED, true) : method_9564();
        }
        class_2338 upPos = pos.method_10084();
        class_2338 downPos = pos.method_10074();
        class_2338 northPos = pos.method_10095();
        class_2338 eastPos = pos.method_10078();
        class_2338 southPos = pos.method_10072();
        class_2338 westPos = pos.method_10067();
        class_2680 upState = class_1937VarMethod_8045.method_8320(upPos);
        class_2680 downState = class_1937VarMethod_8045.method_8320(downPos);
        class_2680 northState = class_1937VarMethod_8045.method_8320(northPos);
        class_2680 eastState = class_1937VarMethod_8045.method_8320(eastPos);
        class_2680 southState = class_1937VarMethod_8045.method_8320(southPos);
        class_2680 westState = class_1937VarMethod_8045.method_8320(westPos);
        boolean up = shouldConnectTo(upState, upState.method_26206(class_1937VarMethod_8045, upPos, class_2350.field_11036));
        boolean down = shouldConnectTo(downState, downState.method_26206(class_1937VarMethod_8045, downPos, class_2350.field_11033));
        boolean north = shouldConnectTo(northState, northState.method_26206(class_1937VarMethod_8045, northPos, class_2350.field_11035));
        boolean east = shouldConnectTo(eastState, eastState.method_26206(class_1937VarMethod_8045, eastPos, class_2350.field_11039));
        boolean south = shouldConnectTo(southState, southState.method_26206(class_1937VarMethod_8045, southPos, class_2350.field_11043));
        boolean west = shouldConnectTo(westState, westState.method_26206(class_1937VarMethod_8045, westPos, class_2350.field_11034));
        return (class_2680) ((class_2680) ((class_2680) ((class_2680) ((class_2680) ((class_2680) ((class_2680) method_9564().method_11657(UP, Boolean.valueOf(up))).method_11657(DOWN, Boolean.valueOf(down))).method_11657(NORTH, Boolean.valueOf(north))).method_11657(EAST, Boolean.valueOf(east))).method_11657(SOUTH, Boolean.valueOf(south))).method_11657(WEST, Boolean.valueOf(west))).method_11657(WATERLOGGED, Boolean.valueOf(fluid.method_15772() == class_3612.field_15910));
    }

    public class_3610 method_9545(class_2680 state) {
        return ((Boolean) state.method_11654(WATERLOGGED)).booleanValue() ? class_3612.field_15910.method_15729(false) : super.method_9545(state);
    }

    public class_2680 method_9598(class_2680 state, class_2470 rotation) {
        switch (AnonymousClass1.$SwitchMap$net$minecraft$util$BlockRotation[rotation.ordinal()]) {
            case 1:
                return (class_2680) ((class_2680) ((class_2680) ((class_2680) state.method_11657(NORTH, (Boolean) state.method_11654(SOUTH))).method_11657(EAST, (Boolean) state.method_11654(WEST))).method_11657(SOUTH, (Boolean) state.method_11654(NORTH))).method_11657(WEST, (Boolean) state.method_11654(EAST));
            case 2:
                return (class_2680) ((class_2680) ((class_2680) ((class_2680) state.method_11657(NORTH, (Boolean) state.method_11654(EAST))).method_11657(EAST, (Boolean) state.method_11654(SOUTH))).method_11657(SOUTH, (Boolean) state.method_11654(WEST))).method_11657(WEST, (Boolean) state.method_11654(NORTH));
            case 3:
                return (class_2680) ((class_2680) ((class_2680) ((class_2680) state.method_11657(NORTH, (Boolean) state.method_11654(WEST))).method_11657(EAST, (Boolean) state.method_11654(NORTH))).method_11657(SOUTH, (Boolean) state.method_11654(EAST))).method_11657(WEST, (Boolean) state.method_11654(SOUTH));
            default:
                return state;
        }
    }

    /* JADX INFO: renamed from: com.terraformersmc.terraform.wood.block.BareSmallLogBlock$1, reason: invalid class name */
    /* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/terraform-wood-api-v1-7.0.1.jar:com/terraformersmc/terraform/wood/block/BareSmallLogBlock$1.class */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$net$minecraft$util$BlockRotation;
        static final /* synthetic */ int[] $SwitchMap$net$minecraft$util$BlockMirror = new int[class_2415.values().length];

        static {
            try {
                $SwitchMap$net$minecraft$util$BlockMirror[class_2415.field_11300.ordinal()] = 1;
            } catch (NoSuchFieldError e10) {
            }
            try {
                $SwitchMap$net$minecraft$util$BlockMirror[class_2415.field_11301.ordinal()] = 2;
            } catch (NoSuchFieldError e11) {
            }
            $SwitchMap$net$minecraft$util$BlockRotation = new int[class_2470.values().length];
            try {
                $SwitchMap$net$minecraft$util$BlockRotation[class_2470.field_11464.ordinal()] = 1;
            } catch (NoSuchFieldError e12) {
            }
            try {
                $SwitchMap$net$minecraft$util$BlockRotation[class_2470.field_11465.ordinal()] = 2;
            } catch (NoSuchFieldError e13) {
            }
            try {
                $SwitchMap$net$minecraft$util$BlockRotation[class_2470.field_11463.ordinal()] = 3;
            } catch (NoSuchFieldError e14) {
            }
        }
    }

    public class_2680 method_9569(class_2680 state, class_2415 mirror) {
        switch (AnonymousClass1.$SwitchMap$net$minecraft$util$BlockMirror[mirror.ordinal()]) {
            case 1:
                return (class_2680) ((class_2680) state.method_11657(NORTH, (Boolean) state.method_11654(SOUTH))).method_11657(SOUTH, (Boolean) state.method_11654(NORTH));
            case 2:
                return (class_2680) ((class_2680) state.method_11657(EAST, (Boolean) state.method_11654(WEST))).method_11657(WEST, (Boolean) state.method_11654(EAST));
            default:
                return super.method_9569(state, mirror);
        }
    }

    public boolean method_9516(class_2680 state, class_1922 view, class_2338 pos, class_10 blockPlacementEnvironment_1) {
        return false;
    }

    public class_2680 getNeighborUpdateState(class_2680 state, class_2350 fromDirection, class_2680 neighbor, class_1936 world, class_2338 pos, class_2338 neighborPos) {
        if (((Boolean) state.method_11654(WATERLOGGED)).booleanValue()) {
            world.method_39281(pos, class_3612.field_15910, class_3612.field_15910.method_15789(world));
        }
        boolean up = (fromDirection == class_2350.field_11036 && shouldConnectTo(neighbor, neighbor.method_26206(world, neighborPos, class_2350.field_11033))) || ((Boolean) state.method_11654(UP)).booleanValue();
        boolean down = (fromDirection == class_2350.field_11033 && shouldConnectTo(neighbor, neighbor.method_26206(world, neighborPos, class_2350.field_11036))) || ((Boolean) state.method_11654(DOWN)).booleanValue();
        boolean north = (fromDirection == class_2350.field_11043 && shouldConnectTo(neighbor, neighbor.method_26206(world, neighborPos, class_2350.field_11035))) || ((Boolean) state.method_11654(NORTH)).booleanValue();
        boolean east = (fromDirection == class_2350.field_11034 && shouldConnectTo(neighbor, neighbor.method_26206(world, neighborPos, class_2350.field_11039))) || ((Boolean) state.method_11654(EAST)).booleanValue();
        boolean south = (fromDirection == class_2350.field_11035 && shouldConnectTo(neighbor, neighbor.method_26206(world, neighborPos, class_2350.field_11043))) || ((Boolean) state.method_11654(SOUTH)).booleanValue();
        boolean west = (fromDirection == class_2350.field_11039 && shouldConnectTo(neighbor, neighbor.method_26206(world, neighborPos, class_2350.field_11034))) || ((Boolean) state.method_11654(WEST)).booleanValue();
        return (class_2680) ((class_2680) ((class_2680) ((class_2680) ((class_2680) ((class_2680) state.method_11657(UP, Boolean.valueOf(up))).method_11657(DOWN, Boolean.valueOf(down))).method_11657(NORTH, Boolean.valueOf(north))).method_11657(EAST, Boolean.valueOf(east))).method_11657(SOUTH, Boolean.valueOf(south))).method_11657(WEST, Boolean.valueOf(west));
    }

    public boolean method_9579(class_2680 state, class_1922 world, class_2338 pos) {
        return !((Boolean) state.method_11654(WATERLOGGED)).booleanValue();
    }

    public class_265 method_9530(class_2680 state, class_1922 view, class_2338 pos, class_3726 context) {
        return this.boundingShapes[getShapeIndex(state)];
    }

    public class_265 method_9549(class_2680 state, class_1922 view, class_2338 pos, class_3726 context) {
        return this.collisionShapes[getShapeIndex(state)];
    }

    public int getLogRadius() {
        return 5;
    }
}
