package dev.mrsterner.besmirchment.common.transformation;

import dev.mrsterner.besmirchment.common.entity.WerepyreEntity;
import java.util.UUID;
import moriyashiine.bewitchment.api.registry.Transformation;
import net.minecraft.class_1322;
import net.minecraft.class_1324;
import net.minecraft.class_1657;
import net.minecraft.class_5134;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:dev/mrsterner/besmirchment/common/transformation/WerepyreTransformation.class */
public class WerepyreTransformation extends Transformation {
    private static final class_1322 WEREPYRE_ATTACK_DAMAGE_MODIFIER_1 = new class_1322(UUID.fromString("37afd151-f4a0-4a0d-af20-38347f497ece"), "Transformation modifier", 14.0d, class_1322.class_1323.field_6328);
    private static final class_1322 WEREPYRE_ARMOR_TOUGHNESS_MODIFIER_1 = new class_1322(UUID.fromString("ece66a59-7131-410f-9e96-f6854dfc0d32"), "Transformation modifier", 20.0d, class_1322.class_1323.field_6328);
    private static final class_1322 WEREPYRE_MOVEMENT_SPEED_MODIFIER_1 = new class_1322(UUID.fromString("90299a19-b09f-4a03-a125-fa0af17bc591"), "Transformation modifier", 0.16d, class_1322.class_1323.field_6328);

    public void onAdded(class_1657 entity) {
        if (entity instanceof WerepyreAccessor) {
            int variant = 0;
            if (entity.method_6051().method_43048(8192) != 0) {
                variant = 1 + entity.method_6051().method_43048(WerepyreEntity.getVariantsStatic() - 1);
            }
            ((WerepyreAccessor) entity).setWerepyreVariant(variant);
        }
    }

    public static void handleStats(class_1657 player, boolean alternateForm, boolean hasWerepyrePledge) {
        class_1324 attackDamageAttribute = player.method_5996(class_5134.field_23721);
        class_1324 armorToughnessAttribute = player.method_5996(class_5134.field_23725);
        class_1324 movementSpeedAttribute = player.method_5996(class_5134.field_23719);
        boolean shouldHave = alternateForm && hasWerepyrePledge;
        if (shouldHave && !attackDamageAttribute.method_6196(WEREPYRE_ATTACK_DAMAGE_MODIFIER_1)) {
            attackDamageAttribute.method_26837(WEREPYRE_ATTACK_DAMAGE_MODIFIER_1);
            armorToughnessAttribute.method_26837(WEREPYRE_ARMOR_TOUGHNESS_MODIFIER_1);
            movementSpeedAttribute.method_26837(WEREPYRE_MOVEMENT_SPEED_MODIFIER_1);
        } else if (!shouldHave && attackDamageAttribute.method_6196(WEREPYRE_ATTACK_DAMAGE_MODIFIER_1)) {
            attackDamageAttribute.method_6202(WEREPYRE_ATTACK_DAMAGE_MODIFIER_1);
            armorToughnessAttribute.method_6202(WEREPYRE_ARMOR_TOUGHNESS_MODIFIER_1);
            movementSpeedAttribute.method_6202(WEREPYRE_MOVEMENT_SPEED_MODIFIER_1);
        }
    }
}
