package com.glisco.numismaticoverhaul.block;

import com.glisco.numismaticoverhaul.NumismaticOverhaul;
import com.glisco.numismaticoverhaul.item.CurrencyTooltipData;
import io.wispforest.owo.itemgroup.OwoItemSettings;
import io.wispforest.owo.registration.reflect.BlockEntityRegistryContainer;
import io.wispforest.owo.registration.reflect.BlockRegistryContainer;
import java.util.List;
import java.util.Optional;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.class_124;
import net.minecraft.class_1262;
import net.minecraft.class_1304;
import net.minecraft.class_1747;
import net.minecraft.class_1799;
import net.minecraft.class_1814;
import net.minecraft.class_1836;
import net.minecraft.class_1937;
import net.minecraft.class_2248;
import net.minecraft.class_2371;
import net.minecraft.class_2561;
import net.minecraft.class_2591;
import net.minecraft.class_5632;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/block/NumismaticOverhaulBlocks.class */
public class NumismaticOverhaulBlocks implements BlockRegistryContainer {
    public static final class_2248 SHOP = new ShopBlock(false);
    public static final class_2248 INEXHAUSTIBLE_SHOP = new ShopBlock(true);
    public static final class_2248 PIGGY_BANK = new PiggyBankBlock();

    /* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/block/NumismaticOverhaulBlocks$Entities.class */
    public static final class Entities implements BlockEntityRegistryContainer {
        public static final class_2591<ShopBlockEntity> SHOP = FabricBlockEntityTypeBuilder.create(ShopBlockEntity::new, new class_2248[]{NumismaticOverhaulBlocks.SHOP, NumismaticOverhaulBlocks.INEXHAUSTIBLE_SHOP}).build();
        public static final class_2591<PiggyBankBlockEntity> PIGGY_BANK = FabricBlockEntityTypeBuilder.create(PiggyBankBlockEntity::new, new class_2248[]{NumismaticOverhaulBlocks.PIGGY_BANK}).build();
    }

    public class_1747 createBlockItem(class_2248 block, String identifier) {
        if (block == INEXHAUSTIBLE_SHOP) {
            return new class_1747(block, new OwoItemSettings().group(NumismaticOverhaul.NUMISMATIC_GROUP).rarity(class_1814.field_8904)) { // from class: com.glisco.numismaticoverhaul.block.NumismaticOverhaulBlocks.1
                public void method_7851(class_1799 stack, @Nullable class_1937 world, List<class_2561> tooltip, class_1836 context) {
                    tooltip.add(class_2561.method_43471(stack.method_7922() + ".tooltip").method_27692(class_124.field_1080));
                }
            };
        }
        if (block == PIGGY_BANK) {
            return new class_1747(block, new OwoItemSettings().group(NumismaticOverhaul.NUMISMATIC_GROUP).equipmentSlot(stack -> {
                return class_1304.field_6169;
            })) { // from class: com.glisco.numismaticoverhaul.block.NumismaticOverhaulBlocks.2
                public Optional<class_5632> method_32346(class_1799 stack2) {
                    if (stack2.method_7985() && stack2.method_7969().method_10545("BlockEntityTag")) {
                        class_2371<class_1799> items = class_2371.method_10213(3, class_1799.field_8037);
                        class_1262.method_5429(stack2.method_7941("BlockEntityTag"), items);
                        long[] values = {((class_1799) items.get(0)).method_7947(), ((class_1799) items.get(1)).method_7947(), ((class_1799) items.get(2)).method_7947()};
                        return Optional.of(new CurrencyTooltipData(values, new long[]{-1}));
                    }
                    return Optional.empty();
                }
            };
        }
        return new class_1747(block, new OwoItemSettings().group(NumismaticOverhaul.NUMISMATIC_GROUP));
    }
}
