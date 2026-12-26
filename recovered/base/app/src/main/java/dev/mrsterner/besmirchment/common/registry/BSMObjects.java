package dev.mrsterner.besmirchment.common.registry;

import dev.mrsterner.besmirchment.common.Besmirchment;
import dev.mrsterner.besmirchment.common.block.PhylacteryBlock;
import dev.mrsterner.besmirchment.common.entity.LichGemItem;
import dev.mrsterner.besmirchment.common.item.DemonicDeedItem;
import dev.mrsterner.besmirchment.common.item.ScrollOfTormentItem;
import dev.mrsterner.besmirchment.common.item.VampireSunscreenItem;
import dev.mrsterner.besmirchment.common.item.WitchyDyeItem;
import java.util.Objects;
import moriyashiine.bewitchment.api.item.BroomItem;
import moriyashiine.bewitchment.common.block.CoffinBlock;
import moriyashiine.bewitchment.common.registry.BWObjects;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.fabricmc.fabric.api.object.builder.v1.block.FabricBlockSettings;
import net.minecraft.class_1657;
import net.minecraft.class_1747;
import net.minecraft.class_1761;
import net.minecraft.class_1767;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1826;
import net.minecraft.class_1937;
import net.minecraft.class_2248;
import net.minecraft.class_2378;
import net.minecraft.class_2561;
import net.minecraft.class_7923;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:dev/mrsterner/besmirchment/common/registry/BSMObjects.class */
public class BSMObjects {
    public static class_1761 GROUP;
    public static final class_2248 ELITE_COFFIN = new CoffinBlock(class_1767.field_7955, FabricBlockSettings.copyOf(BWObjects.BLACK_COFFIN).nonOpaque().luminance(state -> {
        return ((Boolean) state.method_11654(CoffinBlock.field_9968)).booleanValue() ? 3 : 10;
    }));
    public static final class_2248 PHYLACTERY = new PhylacteryBlock();
    public static final class_1792 FINAL_BROOM = new BroomItem(new FabricItemSettings().maxCount(1), BSMEntityTypes.FINAL_BROOM);
    public static final WitchyDyeItem WITCHY_DYE = new WitchyDyeItem(new FabricItemSettings().maxCount(16));
    public static final class_1792 SCROLL_OF_TORMENT = new ScrollOfTormentItem();
    public static final class_1792 VAMPIRE_SUNSCREEN = new VampireSunscreenItem();
    public static final class_1792 DEMONIC_DEED = new DemonicDeedItem();
    public static final class_1792 LICH_GEM = new LichGemItem();
    public static final class_1792 WEREPYRE_SPAWN_EGG = new class_1826(BSMEntityTypes.WEREPYRE, 8668160, 8912896, new FabricItemSettings());
    public static final class_1792 BEELZEBUB_SPAWN_EGG = new class_1826(BSMEntityTypes.BEELZEBUB, 1966080, 15466496, new FabricItemSettings());

    public static void init() {
        BSMUtil.registerBlock("elite_coffin", ELITE_COFFIN);
        BSMUtil.register(class_7923.field_41175, "phylactery", PHYLACTERY);
        BSMUtil.register(class_7923.field_41178, "phylactery", new class_1747(PHYLACTERY, new FabricItemSettings()) { // from class: dev.mrsterner.besmirchment.common.registry.BSMObjects.1
            public void method_7843(class_1799 stack, class_1937 world, class_1657 player) {
                super.method_7843(stack, world, player);
                if (!world.field_9236 && !player.method_7270(new class_1799(BSMObjects.LICH_GEM))) {
                    player.method_7328(new class_1799(BSMObjects.LICH_GEM), false);
                }
            }
        });
        BSMUtil.register(class_7923.field_41178, "final_broom", FINAL_BROOM);
        BSMUtil.register(class_7923.field_41178, "witchy_dye", WITCHY_DYE);
        BSMUtil.register(class_7923.field_41178, "scroll_of_torment", SCROLL_OF_TORMENT);
        BSMUtil.register(class_7923.field_41178, "vampire_sunscreen", VAMPIRE_SUNSCREEN);
        BSMUtil.register(class_7923.field_41178, "demonic_deed", DEMONIC_DEED);
        BSMUtil.register(class_7923.field_41178, "lich_gem", LICH_GEM);
        BSMUtil.register(class_7923.field_41178, "werepyre_spawn_egg", WEREPYRE_SPAWN_EGG);
        BSMUtil.register(class_7923.field_41178, "beelzebub_spawn_egg", BEELZEBUB_SPAWN_EGG);
        class_1761.class_7913 class_7913VarMethod_47321 = FabricItemGroup.builder().method_47321(class_2561.method_43471("itemGroup.besmirchment"));
        class_1792 class_1792Var = FINAL_BROOM;
        Objects.requireNonNull(class_1792Var);
        GROUP = class_7913VarMethod_47321.method_47320(class_1792Var::method_7854).method_47317((displayContext, entries) -> {
            entries.method_45421(ELITE_COFFIN);
            entries.method_45421(PHYLACTERY);
            entries.method_45421(LICH_GEM);
            entries.method_45421(FINAL_BROOM);
            entries.method_45421(WITCHY_DYE);
            entries.method_45421(SCROLL_OF_TORMENT);
            entries.method_45421(VAMPIRE_SUNSCREEN);
            entries.method_45421(DEMONIC_DEED);
            entries.method_45421(WEREPYRE_SPAWN_EGG);
            entries.method_45421(BEELZEBUB_SPAWN_EGG);
        }).method_47324();
        class_2378.method_10230(class_7923.field_44687, Besmirchment.id(Besmirchment.MODID), GROUP);
    }
}
