package com.jamieswhiteshirt.reachentityattributes.mixin;

import com.jamieswhiteshirt.reachentityattributes.ReachEntityAttributes;
import net.minecraft.class_1657;
import net.minecraft.class_7265;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/reach-entity-attributes-2.4.0.jar:com/jamieswhiteshirt/reachentityattributes/mixin/VehicleInventoryValidationMixin.class */
@Mixin({class_7265.class})
interface VehicleInventoryValidationMixin {
    @ModifyConstant(method = {"canPlayerAccess(Lnet/minecraft/entity/player/PlayerEntity;)Z"}, require = 1, allow = 1, constant = {@Constant(doubleValue = 8.0d)})
    private static double getActualReachDistance(final double reachDistance, final class_1657 player) {
        return ReachEntityAttributes.getReachDistance(player, reachDistance);
    }
}
