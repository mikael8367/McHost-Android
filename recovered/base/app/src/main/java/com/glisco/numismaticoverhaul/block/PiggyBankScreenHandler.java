package com.glisco.numismaticoverhaul.block;

import com.glisco.numismaticoverhaul.NumismaticOverhaul;
import com.glisco.numismaticoverhaul.item.NumismaticOverhaulItems;
import io.wispforest.owo.client.screens.ScreenUtils;
import io.wispforest.owo.client.screens.SlotGenerator;
import io.wispforest.owo.client.screens.ValidatingSlot;
import net.minecraft.class_1263;
import net.minecraft.class_1277;
import net.minecraft.class_1657;
import net.minecraft.class_1661;
import net.minecraft.class_1703;
import net.minecraft.class_1799;
import net.minecraft.class_3914;

/* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/block/PiggyBankScreenHandler.class */
public class PiggyBankScreenHandler extends class_1703 {
    private final class_3914 context;

    public PiggyBankScreenHandler(int index, class_1661 playerInventory) {
        this(index, playerInventory, class_3914.field_17304, new class_1277(3));
    }

    public PiggyBankScreenHandler(int syncId, class_1661 playerInventory, class_3914 context, class_1263 piggyBankInventory) {
        super(NumismaticOverhaul.PIGGY_BANK_SCREEN_HANDLER_TYPE, syncId);
        this.context = context;
        method_7621(new ValidatingSlot(piggyBankInventory, 0, 62, 26, stack -> {
            return stack.method_31574(NumismaticOverhaulItems.BRONZE_COIN);
        }));
        method_7621(new ValidatingSlot(piggyBankInventory, 1, 80, 26, stack2 -> {
            return stack2.method_31574(NumismaticOverhaulItems.SILVER_COIN);
        }));
        method_7621(new ValidatingSlot(piggyBankInventory, 2, 98, 26, stack3 -> {
            return stack3.method_31574(NumismaticOverhaulItems.GOLD_COIN);
        }));
        SlotGenerator.begin(x$0 -> {
            this.method_7621(x$0);
        }, 8, 63).playerInventory(playerInventory);
    }

    public class_1799 method_7601(class_1657 player, int index) {
        return ScreenUtils.handleSlotTransfer(this, index, 3);
    }

    public boolean method_7597(class_1657 player) {
        return method_17695(this.context, player, NumismaticOverhaulBlocks.PIGGY_BANK);
    }
}
