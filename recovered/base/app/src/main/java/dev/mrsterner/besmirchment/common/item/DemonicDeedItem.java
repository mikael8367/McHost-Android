package dev.mrsterner.besmirchment.common.item;

import java.util.List;
import moriyashiine.bewitchment.common.item.TaglockItem;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.minecraft.class_124;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1814;
import net.minecraft.class_1836;
import net.minecraft.class_1937;
import net.minecraft.class_2561;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:dev/mrsterner/besmirchment/common/item/DemonicDeedItem.class */
public class DemonicDeedItem extends class_1792 {
    public DemonicDeedItem() {
        super(new FabricItemSettings().maxCount(1).rarity(class_1814.field_8903).fireproof().maxDamage(20));
    }

    public boolean method_7870(class_1799 stack) {
        return false;
    }

    public void method_7851(class_1799 stack, @Nullable class_1937 world, List<class_2561> tooltip, class_1836 context) {
        if (TaglockItem.hasTaglock(stack)) {
            tooltip.add(class_2561.method_43471(TaglockItem.getTaglockName(stack)).method_27692(class_124.field_1080));
        }
    }
}
