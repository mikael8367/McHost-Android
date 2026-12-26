package com.terraformersmc.terraform.wood.block;

import java.util.function.Supplier;
import net.fabricmc.fabric.api.registry.StrippableBlockRegistry;
import net.minecraft.class_1750;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_2465;
import net.minecraft.class_2498;
import net.minecraft.class_2680;
import net.minecraft.class_2689;
import net.minecraft.class_2754;
import net.minecraft.class_2769;
import net.minecraft.class_3542;
import net.minecraft.class_3620;
import net.minecraft.class_4970;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/terraform-wood-api-v1-7.0.1.jar:com/terraformersmc/terraform/wood/block/QuarterLogBlock.class */
public class QuarterLogBlock extends class_2465 {
    public static final class_2754<BarkSide> BARK_SIDE = class_2754.method_11850("bark_side", BarkSide.class);

    public QuarterLogBlock(class_4970.class_2251 settings) {
        super(settings);
        method_9590((class_2680) ((class_2680) this.field_10647.method_11664().method_11657(field_11459, class_2350.class_2351.field_11052)).method_11657(BARK_SIDE, BarkSide.NORTHEAST));
    }

    @Deprecated(forRemoval = true, since = "6.1.0")
    public QuarterLogBlock(Supplier<class_2248> stripped, class_3620 color, class_4970.class_2251 settings) {
        this(settings);
        if (stripped != null) {
            StrippableBlockRegistry.register(this, stripped.get());
        }
    }

    public static QuarterLogBlock of(class_3620 color) {
        return new QuarterLogBlock(class_4970.class_2251.method_9637().method_31710(color).method_9632(2.0f).method_9626(class_2498.field_11547).method_50013());
    }

    public static QuarterLogBlock of(class_3620 wood, class_3620 bark) {
        return new QuarterLogBlock(class_4970.class_2251.method_9637().method_51520(state -> {
            switch (AnonymousClass1.$SwitchMap$net$minecraft$util$math$Direction$Axis[state.method_11654(class_2465.field_11459).ordinal()]) {
                case 1:
                    return wood;
                case 2:
                    switch ((BarkSide) state.method_11654(BARK_SIDE)) {
                        case NORTHWEST:
                        case SOUTHWEST:
                            return bark;
                        case NORTHEAST:
                        case SOUTHEAST:
                            return wood;
                        default:
                            throw new IncompatibleClassChangeError();
                    }
                case 3:
                    switch ((BarkSide) state.method_11654(BARK_SIDE)) {
                        case NORTHWEST:
                        case NORTHEAST:
                            return wood;
                        case SOUTHWEST:
                        case SOUTHEAST:
                            return bark;
                        default:
                            throw new IncompatibleClassChangeError();
                    }
                default:
                    throw new IncompatibleClassChangeError();
            }
        }).method_9632(2.0f).method_9626(class_2498.field_11547).method_50013());
    }

    public static QuarterLogBlock ofNether(class_3620 color) {
        return new QuarterLogBlock(class_4970.class_2251.method_9637().method_31710(color).method_9632(2.0f).method_9626(class_2498.field_40315));
    }

    public static QuarterLogBlock ofNether(class_3620 wood, class_3620 bark) {
        return new QuarterLogBlock(class_4970.class_2251.method_9637().method_51520(state -> {
            switch (AnonymousClass1.$SwitchMap$net$minecraft$util$math$Direction$Axis[state.method_11654(class_2465.field_11459).ordinal()]) {
                case 1:
                    return wood;
                case 2:
                    switch ((BarkSide) state.method_11654(BARK_SIDE)) {
                        case NORTHWEST:
                        case SOUTHWEST:
                            return bark;
                        case NORTHEAST:
                        case SOUTHEAST:
                            return wood;
                        default:
                            throw new IncompatibleClassChangeError();
                    }
                case 3:
                    switch ((BarkSide) state.method_11654(BARK_SIDE)) {
                        case NORTHWEST:
                        case NORTHEAST:
                            return wood;
                        case SOUTHWEST:
                        case SOUTHEAST:
                            return bark;
                        default:
                            throw new IncompatibleClassChangeError();
                    }
                default:
                    throw new IncompatibleClassChangeError();
            }
        }).method_9632(2.0f).method_9626(class_2498.field_40315));
    }

    /* JADX INFO: renamed from: com.terraformersmc.terraform.wood.block.QuarterLogBlock$1, reason: invalid class name */
    /* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/terraform-wood-api-v1-7.0.1.jar:com/terraformersmc/terraform/wood/block/QuarterLogBlock$1.class */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$net$minecraft$util$math$Direction$Axis;

        static {
            try {
                $SwitchMap$com$terraformersmc$terraform$wood$block$QuarterLogBlock$BarkSide[BarkSide.NORTHWEST.ordinal()] = 1;
            } catch (NoSuchFieldError e10) {
            }
            try {
                $SwitchMap$com$terraformersmc$terraform$wood$block$QuarterLogBlock$BarkSide[BarkSide.SOUTHWEST.ordinal()] = 2;
            } catch (NoSuchFieldError e11) {
            }
            try {
                $SwitchMap$com$terraformersmc$terraform$wood$block$QuarterLogBlock$BarkSide[BarkSide.NORTHEAST.ordinal()] = 3;
            } catch (NoSuchFieldError e12) {
            }
            try {
                $SwitchMap$com$terraformersmc$terraform$wood$block$QuarterLogBlock$BarkSide[BarkSide.SOUTHEAST.ordinal()] = 4;
            } catch (NoSuchFieldError e13) {
            }
            $SwitchMap$net$minecraft$util$math$Direction$Axis = new int[class_2350.class_2351.values().length];
            try {
                $SwitchMap$net$minecraft$util$math$Direction$Axis[class_2350.class_2351.field_11052.ordinal()] = 1;
            } catch (NoSuchFieldError e14) {
            }
            try {
                $SwitchMap$net$minecraft$util$math$Direction$Axis[class_2350.class_2351.field_11048.ordinal()] = 2;
            } catch (NoSuchFieldError e15) {
            }
            try {
                $SwitchMap$net$minecraft$util$math$Direction$Axis[class_2350.class_2351.field_11051.ordinal()] = 3;
            } catch (NoSuchFieldError e16) {
            }
        }
    }

    protected void method_9515(class_2689.class_2690<class_2248, class_2680> builder) {
        super.method_9515(builder);
        builder.method_11667(new class_2769[]{BARK_SIDE});
    }

    public class_2680 method_9605(class_1750 context) {
        class_243 pos = context.method_17698();
        class_2338 blockPos = context.method_8037();
        float hitX = (float) (pos.method_10216() - ((double) blockPos.method_10263()));
        float hitY = (float) (pos.method_10214() - ((double) blockPos.method_10264()));
        float hitZ = (float) (pos.method_10215() - ((double) blockPos.method_10260()));
        BarkSide side = BarkSide.fromHit(context.method_8038().method_10166(), hitX, hitY, hitZ);
        return (class_2680) super.method_9605(context).method_11657(BARK_SIDE, side);
    }

    /* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/terraform-wood-api-v1-7.0.1.jar:com/terraformersmc/terraform/wood/block/QuarterLogBlock$BarkSide.class */
    public enum BarkSide implements class_3542 {
        SOUTHWEST("southwest"),
        NORTHWEST("northwest"),
        NORTHEAST("northeast"),
        SOUTHEAST("southeast");

        final String name;

        BarkSide(String name) {
            this.name = name;
        }

        public static BarkSide fromHit(class_2350.class_2351 axis, float hitX, float hitY, float hitZ) {
            boolean hitEast;
            boolean hitSouth;
            switch (AnonymousClass1.$SwitchMap$net$minecraft$util$math$Direction$Axis[axis.ordinal()]) {
                case 1:
                    hitEast = ((double) hitX) >= 0.5d;
                    hitSouth = ((double) hitZ) >= 0.5d;
                    break;
                case 2:
                    hitEast = ((double) hitY) <= 0.5d;
                    hitSouth = ((double) hitZ) >= 0.5d;
                    break;
                default:
                    hitEast = ((double) hitX) >= 0.5d;
                    hitSouth = ((double) hitY) >= 0.5d;
                    break;
            }
            return fromHalves(!hitEast, !hitSouth);
        }

        public static BarkSide fromHalves(boolean east, boolean south) {
            if (east) {
                if (south) {
                    return SOUTHEAST;
                }
                return NORTHEAST;
            }
            if (south) {
                return SOUTHWEST;
            }
            return NORTHWEST;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.name;
        }

        public String method_15434() {
            return this.name;
        }
    }
}
