package dev.mrsterner.besmirchment.common.entity;

import java.util.List;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.minecraft.class_124;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1814;
import net.minecraft.class_1836;
import net.minecraft.class_1937;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_5251;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:dev/mrsterner/besmirchment/common/entity/LichGemItem.class */
public class LichGemItem extends class_1792 {
    public LichGemItem() {
        super(new FabricItemSettings().maxCount(1).rarity(class_1814.field_8907));
    }

    public void method_7851(class_1799 stack, @Nullable class_1937 world, List<class_2561> tooltip, class_1836 context) {
        if (isSouled(stack)) {
            tooltip.add(class_2561.method_43471("tooltip.besmirchment.souled").method_27696(class_2583.field_24360.method_27703(class_5251.method_27717(9366878))));
        } else {
            tooltip.add(class_2561.method_43471("tooltip.besmirchment.empty").method_27696(class_2583.field_24360.method_27703(class_5251.method_27718(class_124.field_1080))));
        }
        super.method_7851(stack, world, tooltip, context);
    }

    public static boolean isSouled(class_1799 stack) {
        return stack.method_7985() && stack.method_7969().method_10577("Souled");
    }

    public static void setSouled(class_1799 stack, boolean souled) {
        stack.method_7948().method_10556("Souled", souled);
    }

    public boolean method_7886(class_1799 stack) {
        return isSouled(stack);
    }
}
