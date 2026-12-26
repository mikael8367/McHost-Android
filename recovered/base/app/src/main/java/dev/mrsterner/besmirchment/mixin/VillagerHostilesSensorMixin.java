package dev.mrsterner.besmirchment.mixin;

import dev.mrsterner.besmirchment.common.registry.BSMTransformations;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_4150;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:dev/mrsterner/besmirchment/mixin/VillagerHostilesSensorMixin.class */
@Mixin({class_4150.class})
public class VillagerHostilesSensorMixin {
    @Inject(at = {@At("HEAD")}, method = {"isHostile"}, cancellable = true)
    private void watchOut(class_1309 entity, CallbackInfoReturnable<Boolean> cir) {
        if (entity instanceof class_1657) {
            class_1657 player = (class_1657) entity;
            if (BSMTransformations.isLich(player, false)) {
                cir.setReturnValue(true);
            }
        }
    }

    @Inject(method = {"isCloseEnoughForDanger"}, at = {@At("HEAD")}, cancellable = true)
    private void getNearestHostile(class_1309 villager, class_1309 target, CallbackInfoReturnable<Boolean> cir) {
        if (target instanceof class_1657) {
            class_1657 player = (class_1657) target;
            if (BSMTransformations.isLich(player, false)) {
                cir.setReturnValue(Boolean.valueOf(target.method_5858(villager) <= 144.0d));
            }
        }
    }
}
