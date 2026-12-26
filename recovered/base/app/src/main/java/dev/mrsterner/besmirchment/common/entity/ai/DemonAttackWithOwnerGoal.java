package dev.mrsterner.besmirchment.common.entity.ai;

import dev.mrsterner.besmirchment.common.entity.interfaces.TameableDemon;
import java.util.EnumSet;
import moriyashiine.bewitchment.common.entity.living.DemonEntity;
import net.minecraft.class_1309;
import net.minecraft.class_1352;
import net.minecraft.class_1405;
import net.minecraft.class_4051;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:dev/mrsterner/besmirchment/common/entity/ai/DemonAttackWithOwnerGoal.class */
public class DemonAttackWithOwnerGoal<T extends DemonEntity & TameableDemon> extends class_1405 {
    private final T demon;
    private class_1309 attacking;
    private int lastAttackTime;

    public DemonAttackWithOwnerGoal(T demon) {
        super(demon, false);
        this.demon = demon;
        method_6265(EnumSet.of(class_1352.class_4134.field_18408));
    }

    public boolean method_6264() {
        class_1309 livingEntity;
        if (!this.demon.isTamed() || this.demon.isSitting() || (livingEntity = this.demon.getOwner()) == null) {
            return false;
        }
        this.attacking = livingEntity.method_6052();
        int i4 = livingEntity.method_6083();
        return i4 != this.lastAttackTime && method_6328(this.attacking, class_4051.field_18092) && this.demon.canAttackWithOwner(this.attacking, livingEntity);
    }

    public void method_6269() {
        this.field_6660.method_5980(this.attacking);
        class_1309 livingEntity = this.demon.getOwner();
        if (livingEntity != null) {
            this.lastAttackTime = livingEntity.method_6083();
        }
        super.method_6269();
    }
}
