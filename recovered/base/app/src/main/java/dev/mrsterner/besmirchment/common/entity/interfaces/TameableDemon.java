package dev.mrsterner.besmirchment.common.entity.interfaces;

import java.util.UUID;
import net.minecraft.class_1309;
import net.minecraft.class_1321;
import net.minecraft.class_1496;
import net.minecraft.class_1548;
import net.minecraft.class_1571;
import net.minecraft.class_1657;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:dev/mrsterner/besmirchment/common/entity/interfaces/TameableDemon.class */
public interface TameableDemon {
    UUID getOwnerUuid();

    void setOwnerUuid(@Nullable UUID uuid);

    void setOwner(class_1657 class_1657Var);

    class_1309 getOwner();

    boolean isOwner(class_1309 class_1309Var);

    boolean isSitting();

    void setSitting(boolean z2);

    boolean isTamed();

    void setTamed(boolean z2);

    void showEmoteParticle(boolean z2);

    default void onTamedChanged() {
    }

    default boolean canAttackWithOwner(class_1309 target, class_1309 owner) {
        if (!(target instanceof class_1548) && !(target instanceof class_1571)) {
            if (target instanceof TameableDemon) {
                TameableDemon demon = (TameableDemon) target;
                return (demon.isTamed() && demon.getOwner() == owner) ? false : true;
            }
            if ((target instanceof class_1657) && (owner instanceof class_1657) && !((class_1657) owner).method_7256((class_1657) target)) {
                return false;
            }
            if ((target instanceof class_1496) && ((class_1496) target).method_6727()) {
                return false;
            }
            return ((target instanceof class_1321) && ((class_1321) target).method_6181()) ? false : true;
        }
        return false;
    }
}
