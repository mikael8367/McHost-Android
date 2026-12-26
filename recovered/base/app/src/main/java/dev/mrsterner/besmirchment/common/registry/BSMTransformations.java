package dev.mrsterner.besmirchment.common.registry;

import dev.mrsterner.besmirchment.common.entity.WerepyreEntity;
import dev.mrsterner.besmirchment.common.transformation.LichTransformation;
import dev.mrsterner.besmirchment.common.transformation.WerepyreTransformation;
import moriyashiine.bewitchment.api.BewitchmentAPI;
import moriyashiine.bewitchment.api.registry.Transformation;
import moriyashiine.bewitchment.common.registry.BWComponents;
import moriyashiine.bewitchment.common.registry.BWRegistries;
import net.minecraft.class_1297;
import net.minecraft.class_1657;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:dev/mrsterner/besmirchment/common/registry/BSMTransformations.class */
public class BSMTransformations {
    public static final Transformation WEREPYRE = new WerepyreTransformation();
    public static final Transformation LICH = new LichTransformation();

    public static void init() {
        BSMUtil.register(BWRegistries.TRANSFORMATION, "werepyre", WEREPYRE);
        BSMUtil.register(BWRegistries.TRANSFORMATION, "lich", LICH);
    }

    public static boolean isLich(class_1297 entity, boolean isGost) {
        if (!(entity instanceof class_1657)) {
            return false;
        }
        class_1657 player = (class_1657) entity;
        return BWComponents.TRANSFORMATION_COMPONENT.get(player).getTransformation() == LICH && (!isGost || BWComponents.TRANSFORMATION_COMPONENT.get((class_1657) entity).isAlternateForm());
    }

    public static boolean isWerepyre(class_1297 entity, boolean includeHumanForm) {
        if (entity instanceof class_1657) {
            class_1657 player = (class_1657) entity;
            if (BWComponents.TRANSFORMATION_COMPONENT.get(player).getTransformation() == WEREPYRE) {
                return includeHumanForm || BWComponents.TRANSFORMATION_COMPONENT.get(player).isAlternateForm();
            }
        }
        return entity instanceof WerepyreEntity;
    }

    public static boolean hasWerepyrePledge(class_1657 player) {
        return BewitchmentAPI.isPledged(player, BSMEntityTypes.BEELZEBUB_PLEDGE);
    }
}
