package dev.mrsterner.besmirchment.common.statuseffect;

import net.minecraft.class_1291;
import net.minecraft.class_1309;
import net.minecraft.class_1429;
import net.minecraft.class_4081;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:dev/mrsterner/besmirchment/common/statuseffect/LoveStatusEffect.class */
public class LoveStatusEffect extends class_1291 {
    public LoveStatusEffect() {
        super(class_4081.field_18273, 16724571);
    }

    public boolean method_5552(int duration, int amplifier) {
        return true;
    }

    public void method_5572(class_1309 entity, int amplifier) {
        if ((entity instanceof class_1429) && !entity.method_6109() && ((class_1429) entity).method_29270() <= 0) {
            ((class_1429) entity).method_6476(80);
        }
        super.method_5572(entity, amplifier);
    }
}
