package com.jamieswhiteshirt.reachentityattributes.mixin;

import com.jamieswhiteshirt.reachentityattributes.ReachEntityAttributes;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1309;
import net.minecraft.class_1937;
import net.minecraft.class_5132;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/reach-entity-attributes-2.4.0.jar:com/jamieswhiteshirt/reachentityattributes/mixin/LivingEntityMixin.class */
@Mixin({class_1309.class})
abstract class LivingEntityMixin extends class_1297 {
    LivingEntityMixin(final class_1299<?> type, final class_1937 world) {
        super(type, world);
    }

    @Inject(method = {"createLivingAttributes()Lnet/minecraft/entity/attribute/DefaultAttributeContainer$Builder;"}, require = 1, allow = 1, at = {@At("RETURN")})
    private static void addAttributes(final CallbackInfoReturnable<class_5132.class_5133> info) {
        ((class_5132.class_5133) info.getReturnValue()).method_26867(ReachEntityAttributes.REACH).method_26867(ReachEntityAttributes.ATTACK_RANGE);
    }
}
