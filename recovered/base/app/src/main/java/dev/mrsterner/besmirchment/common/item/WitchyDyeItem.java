package dev.mrsterner.besmirchment.common.item;

import com.unity3d.services.UnityAdsConstants;
import dev.mrsterner.besmirchment.common.entity.WitchyDyeEntity;
import net.minecraft.class_1268;
import net.minecraft.class_1271;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1761;
import net.minecraft.class_1768;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1937;
import net.minecraft.class_2371;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_3468;
import net.minecraft.class_3532;
import net.minecraft.class_3857;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:dev/mrsterner/besmirchment/common/item/WitchyDyeItem.class */
public class WitchyDyeItem extends class_1792 implements class_1768 {
    public static final int FUNNI_NUMBER = -69;

    public WitchyDyeItem(class_1792.class_1793 settings) {
        super(settings);
    }

    public class_1271<class_1799> method_7836(class_1937 world, class_1657 user, class_1268 hand) {
        class_1799 itemStack = user.method_5998(hand);
        world.method_43128((class_1657) null, user.method_23317(), user.method_23318(), user.method_23321(), class_3417.field_14910, class_3419.field_15254, 0.5f, 0.4f / ((class_3532.method_15344(world.field_9229, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f) * 0.4f) + 0.8f));
        if (!world.field_9236) {
            class_3857 potion = new WitchyDyeEntity(world, (class_1309) user);
            potion.method_16940(itemStack);
            potion.method_24919(user, user.method_36455(), user.method_36454(), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.8f, 1.0f);
            world.method_8649(potion);
        }
        user.method_7259(class_3468.field_15372.method_14956(this));
        if (!user.method_31549().field_7477) {
            itemStack.method_7934(1);
        }
        return class_1271.method_29237(itemStack, world.method_8608());
    }

    public int method_7800(class_1799 stack) {
        if (stack.method_7985() && stack.method_7969().method_10545("Color")) {
            return stack.method_7969().method_10550("Color");
        }
        return 16777215;
    }

    public String method_7866(class_1799 stack) {
        return (stack.method_7985() && stack.method_7969().method_10545("Color")) ? super.method_7866(stack) : "item.besmirchment.witchy_bleach";
    }

    public void method_7799(class_1799 stack, int color) {
        stack.method_7948().method_10569("Color", color);
    }

    public boolean method_7801(class_1799 stack) {
        return stack.method_7985() && stack.method_7969().method_10545("Color");
    }

    public void method_7798(class_1799 stack) {
        if (stack.method_7985() && stack.method_7969().method_10545("Color")) {
            stack.method_7969().method_10551("color");
        }
    }

    public void appendStacks(class_1761 group, class_2371<class_1799> stacks) {
    }
}
