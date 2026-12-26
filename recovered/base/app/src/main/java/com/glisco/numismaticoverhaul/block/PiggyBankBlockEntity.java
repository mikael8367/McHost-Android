package com.glisco.numismaticoverhaul.block;

import net.minecraft.class_1262;
import net.minecraft.class_1657;
import net.minecraft.class_1661;
import net.minecraft.class_1703;
import net.minecraft.class_1799;
import net.minecraft.class_2338;
import net.minecraft.class_2371;
import net.minecraft.class_2487;
import net.minecraft.class_2561;
import net.minecraft.class_2586;
import net.minecraft.class_2680;
import net.minecraft.class_3908;
import net.minecraft.class_3914;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/block/PiggyBankBlockEntity.class */
public class PiggyBankBlockEntity extends class_2586 implements class_3908 {
    private final class_2371<class_1799> inventory;

    public PiggyBankBlockEntity(class_2338 pos, class_2680 state) {
        super(NumismaticOverhaulBlocks.Entities.PIGGY_BANK, pos, state);
        this.inventory = class_2371.method_10213(3, class_1799.field_8037);
    }

    public void method_11014(class_2487 nbt) {
        super.method_11014(nbt);
        this.inventory.clear();
        class_1262.method_5429(nbt, this.inventory);
    }

    protected void method_11007(class_2487 nbt) {
        super.method_11007(nbt);
        class_1262.method_5426(nbt, this.inventory);
    }

    public class_2561 method_5476() {
        return method_11010().method_26204().method_9518();
    }

    public class_2371<class_1799> inventory() {
        return this.inventory;
    }

    @Nullable
    public class_1703 createMenu(int syncId, class_1661 inv, class_1657 player) {
        return new PiggyBankScreenHandler(syncId, player.method_31548(), class_3914.method_17392(this.field_11863, this.field_11867), () -> {
            return this.inventory;
        });
    }
}
