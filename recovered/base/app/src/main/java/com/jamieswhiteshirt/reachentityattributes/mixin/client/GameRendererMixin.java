package com.jamieswhiteshirt.reachentityattributes.mixin.client;

import com.jamieswhiteshirt.reachentityattributes.ReachEntityAttributes;
import net.minecraft.class_310;
import net.minecraft.class_4013;
import net.minecraft.class_757;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/reach-entity-attributes-2.4.0.jar:com/jamieswhiteshirt/reachentityattributes/mixin/client/GameRendererMixin.class */
@Mixin({class_757.class})
abstract class GameRendererMixin implements class_4013 {

    @Shadow
    @Final
    class_310 field_4015;

    GameRendererMixin() {
    }

    @ModifyConstant(method = {"updateTargetedEntity(F)V"}, require = 1, allow = 1, constant = {@Constant(doubleValue = 6.0d)})
    private double getActualReachDistance(final double reachDistance) {
        if (this.field_4015.field_1724 != null) {
            return ReachEntityAttributes.getReachDistance(this.field_4015.field_1724, reachDistance);
        }
        return reachDistance;
    }

    @ModifyConstant(method = {"updateTargetedEntity(F)V"}, constant = {@Constant(doubleValue = 3.0d)})
    private double getActualAttackRange0(final double attackRange) {
        if (this.field_4015.field_1724 != null) {
            return ReachEntityAttributes.getAttackRange(this.field_4015.field_1724, attackRange);
        }
        return attackRange;
    }

    @ModifyConstant(method = {"updateTargetedEntity(F)V"}, constant = {@Constant(doubleValue = 9.0d)})
    private double getActualAttackRange1(final double attackRange) {
        if (this.field_4015.field_1724 != null) {
            return ReachEntityAttributes.getSquaredAttackRange(this.field_4015.field_1724, attackRange);
        }
        return attackRange;
    }
}
