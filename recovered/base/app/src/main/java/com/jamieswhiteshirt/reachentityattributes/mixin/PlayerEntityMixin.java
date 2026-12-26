package com.jamieswhiteshirt.reachentityattributes.mixin;

import com.jamieswhiteshirt.reachentityattributes.ReachEntityAttributes;
import net.minecraft.class_1299;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1937;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/reach-entity-attributes-2.4.0.jar:com/jamieswhiteshirt/reachentityattributes/mixin/PlayerEntityMixin.class */
@Mixin({class_1657.class})
abstract class PlayerEntityMixin extends class_1309 {
    PlayerEntityMixin(final class_1299<? extends class_1309> type, final class_1937 world) {
        super(type, world);
    }

    @ModifyConstant(method = {"attack(Lnet/minecraft/entity/Entity;)V"}, constant = {@Constant(doubleValue = 9.0d)})
    private double getActualAttackRange(final double attackRange) {
        return ReachEntityAttributes.getSquaredAttackRange(this, attackRange);
    }
}
