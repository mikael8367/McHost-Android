package com.jamieswhiteshirt.reachentityattributes.mixin;

import com.jamieswhiteshirt.reachentityattributes.ReachEntityAttributes;
import net.minecraft.class_1657;
import net.minecraft.class_1703;
import net.minecraft.class_2248;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/reach-entity-attributes-2.4.0.jar:com/jamieswhiteshirt/reachentityattributes/mixin/ScreenHandlerMixin.class */
@Mixin({class_1703.class})
abstract class ScreenHandlerMixin {
    ScreenHandlerMixin() {
    }

    @ModifyConstant(method = {"method_17696(Lnet/minecraft/block/Block;Lnet/minecraft/entity/player/PlayerEntity;Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;)Ljava/lang/Boolean;"}, require = 1, allow = 1, constant = {@Constant(doubleValue = 64.0d)})
    private static double getActualReachDistance(final double reachDistance, final class_2248 block, final class_1657 player) {
        return ReachEntityAttributes.getSquaredReachDistance(player, reachDistance);
    }
}
