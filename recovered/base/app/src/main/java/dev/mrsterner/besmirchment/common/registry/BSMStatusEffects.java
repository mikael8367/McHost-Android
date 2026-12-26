package dev.mrsterner.besmirchment.common.registry;

import dev.mrsterner.besmirchment.common.statuseffect.LoveStatusEffect;
import moriyashiine.bewitchment.common.statuseffect.EmptyStatusEffect;
import net.minecraft.class_1291;
import net.minecraft.class_4081;
import net.minecraft.class_7923;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:dev/mrsterner/besmirchment/common/registry/BSMStatusEffects.class */
public class BSMStatusEffects {
    public static final class_1291 LOVE = new LoveStatusEffect();
    public static final class_1291 SUNSCREEN = new EmptyStatusEffect(class_4081.field_18271, 16777103);

    public static void init() {
        BSMUtil.register(class_7923.field_41174, "love", LOVE);
        BSMUtil.register(class_7923.field_41174, "sunscreen", SUNSCREEN);
    }
}
