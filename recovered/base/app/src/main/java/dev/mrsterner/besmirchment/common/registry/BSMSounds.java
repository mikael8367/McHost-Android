package dev.mrsterner.besmirchment.common.registry;

import dev.mrsterner.besmirchment.common.Besmirchment;
import net.minecraft.class_3414;
import net.minecraft.class_7923;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:dev/mrsterner/besmirchment/common/registry/BSMSounds.class */
public class BSMSounds {
    public static final class_3414 ENTITY_GENERIC_SPIT = class_3414.method_47908(Besmirchment.id("entity.generic.spit"));
    public static final class_3414 LICH_REVIVE = class_3414.method_47908(Besmirchment.id("entity.lich.revive"));
    public static final class_3414 BEELZEBUB_AMBIENT = class_3414.method_47908(Besmirchment.id("entity.beelzebub.ambient"));
    public static final class_3414 BEELZEBUB_HURT = class_3414.method_47908(Besmirchment.id("entity.beelzebub.hurt"));
    public static final class_3414 BEELZEBUB_DEATH = class_3414.method_47908(Besmirchment.id("entity.beelzebub.death"));

    public static void init() {
        BSMUtil.register(class_7923.field_41172, "entity.generic.spit", ENTITY_GENERIC_SPIT);
        BSMUtil.register(class_7923.field_41172, "entity.beelzebub.ambient", BEELZEBUB_AMBIENT);
        BSMUtil.register(class_7923.field_41172, "entity.beelzebub.hurt", BEELZEBUB_HURT);
        BSMUtil.register(class_7923.field_41172, "entity.beelzebub.death", BEELZEBUB_DEATH);
    }
}
