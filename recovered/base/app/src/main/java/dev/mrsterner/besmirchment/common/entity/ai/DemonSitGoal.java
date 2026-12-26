package dev.mrsterner.besmirchment.common.entity.ai;

import dev.mrsterner.besmirchment.common.entity.interfaces.TameableDemon;
import java.util.EnumSet;
import moriyashiine.bewitchment.common.entity.living.DemonEntity;
import net.minecraft.class_1309;
import net.minecraft.class_1352;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:dev/mrsterner/besmirchment/common/entity/ai/DemonSitGoal.class */
public class DemonSitGoal<T extends DemonEntity & TameableDemon> extends class_1352 {
    private final T demon;

    public DemonSitGoal(T demon) {
        this.demon = demon;
        method_6265(EnumSet.of(class_1352.class_4134.field_18407, class_1352.class_4134.field_18405));
    }

    public boolean method_6266() {
        return this.demon.isSitting();
    }

    public boolean method_6264() {
        if (!this.demon.isTamed() || this.demon.method_5816() || !this.demon.method_24828()) {
            return false;
        }
        class_1309 livingEntity = this.demon.getOwner();
        if (livingEntity == null) {
            return true;
        }
        return (this.demon.method_5858(livingEntity) >= 144.0d || livingEntity.method_6065() == null) && this.demon.isSitting();
    }

    public void method_6269() {
        this.demon.method_5942().method_6340();
    }

    public void method_6270() {
    }
}
