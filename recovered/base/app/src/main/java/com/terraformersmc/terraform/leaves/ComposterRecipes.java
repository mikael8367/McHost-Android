package com.terraformersmc.terraform.leaves;

import com.terraformersmc.terraform.leaves.block.ExtendedLeavesBlock;
import com.terraformersmc.terraform.leaves.block.LeafPileBlock;
import net.minecraft.class_1802;
import net.minecraft.class_1935;
import net.minecraft.class_2248;
import net.minecraft.class_2356;
import net.minecraft.class_2397;
import net.minecraft.class_2473;
import net.minecraft.class_2476;
import net.minecraft.class_2526;
import net.minecraft.class_3962;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/terraform-wood-api-v1-7.0.1.jar:com/terraformersmc/terraform/leaves/ComposterRecipes.class */
public class ComposterRecipes {
    private static void registerCompostableItem(class_1935 item, float chance) {
        if (item.method_8389() != class_1802.field_8162) {
            class_3962.field_17566.put(item.method_8389(), chance);
        }
    }

    public static void registerCompostableBlock(class_2248 block) {
        if ((block instanceof ExtendedLeavesBlock) || (block instanceof class_2397) || (block instanceof LeafPileBlock) || (block instanceof class_2473) || (block instanceof class_2476)) {
            registerCompostableItem(block, 0.3f);
        } else if ((block instanceof class_2526) || (block instanceof class_2356)) {
            registerCompostableItem(block, 0.65f);
        }
    }
}
