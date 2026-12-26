package dev.mrsterner.besmirchment.common.item;

import dev.mrsterner.besmirchment.common.registry.BSMStatusEffects;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.minecraft.class_1268;
import net.minecraft.class_1271;
import net.minecraft.class_1293;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_174;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1839;
import net.minecraft.class_1937;
import net.minecraft.class_3222;
import net.minecraft.class_3468;
import net.minecraft.class_5328;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:dev/mrsterner/besmirchment/common/item/VampireSunscreenItem.class */
public class VampireSunscreenItem extends class_1792 {
    public VampireSunscreenItem() {
        super(new FabricItemSettings().maxCount(16));
    }

    public class_1799 method_7861(class_1799 stack, class_1937 world, class_1309 user) {
        super.method_7861(stack, world, user);
        if (user instanceof class_3222) {
            class_3222 serverPlayerEntity = (class_3222) user;
            class_174.field_1198.method_8821(serverPlayerEntity, stack);
            serverPlayerEntity.method_7259(class_3468.field_15372.method_14956(this));
        }
        if (!world.field_9236) {
            user.method_6092(new class_1293(BSMStatusEffects.SUNSCREEN, 3600, 0, true, true));
        }
        stack.method_7934(1);
        if (stack.method_7960()) {
            return new class_1799(class_1802.field_8469);
        }
        if ((user instanceof class_1657) && !((class_1657) user).method_31549().field_7477) {
            class_1799 itemStack = new class_1799(class_1802.field_8469);
            class_1657 playerEntity = (class_1657) user;
            if (!playerEntity.method_31548().method_7394(itemStack)) {
                playerEntity.method_7328(itemStack, false);
            }
        }
        return stack;
    }

    public int method_7881(class_1799 stack) {
        return 40;
    }

    public class_1839 method_7853(class_1799 stack) {
        return class_1839.field_8946;
    }

    public class_1271<class_1799> method_7836(class_1937 world, class_1657 user, class_1268 hand) {
        return class_5328.method_29282(world, user, hand);
    }
}
