package dev.mrsterner.besmirchment.common.entity.ai;

import dev.mrsterner.besmirchment.common.entity.interfaces.TameableDemon;
import java.util.EnumSet;
import moriyashiine.bewitchment.common.entity.living.DemonEntity;
import net.minecraft.class_1309;
import net.minecraft.class_1352;
import net.minecraft.class_1405;
import net.minecraft.class_4051;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:dev/mrsterner/besmirchment/common/entity/ai/DemonTrackAttackerGoal.class */
public class DemonTrackAttackerGoal<T extends DemonEntity & TameableDemon> extends class_1405 {
    private final T demon;
    private class_1309 attacker;
    private int lastAttackedTime;

    public DemonTrackAttackerGoal(T demon) {
        super(demon, false);
        this.demon = demon;
        method_6265(EnumSet.of(class_1352.class_4134.field_18408));
    }

    public boolean method_6264() {
        class_1309 livingEntity;
        if (!this.demon.isTamed() || this.demon.isSitting() || (livingEntity = this.demon.getOwner()) == null) {
            return false;
        }
        this.attacker = livingEntity.method_6065();
        int i4 = livingEntity.method_6117();
        return i4 != this.lastAttackedTime && method_6328(this.attacker, class_4051.field_18092) && this.demon.canAttackWithOwner(this.attacker, livingEntity);
    }

    public void method_6269() {
        this.field_6660.method_5980(this.attacker);
        class_1309 livingEntity = this.demon.getOwner();
        if (livingEntity != null) {
            this.lastAttackedTime = livingEntity.method_6117();
        }
        super.method_6269();
    }
}
