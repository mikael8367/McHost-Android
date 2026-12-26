package dev.mrsterner.besmirchment.mixin;

import dev.mrsterner.besmirchment.common.registry.BSMTransformations;
import moriyashiine.bewitchment.common.item.BottleOfBloodItem;
import moriyashiine.bewitchment.common.registry.BWComponents;
import net.minecraft.class_1309;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1937;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:dev/mrsterner/besmirchment/mixin/BottleOfBloodItemMixin.class */
@Mixin({BottleOfBloodItem.class})
public class BottleOfBloodItemMixin {
    @Inject(method = {"finishUsing"}, at = {@At("HEAD")}, cancellable = true)
    private void finishUsing(class_1799 stack, class_1937 world, class_1309 user, CallbackInfoReturnable<class_1799> cir) {
        if (BSMTransformations.isWerepyre(user, true)) {
            BWComponents.BLOOD_COMPONENT.get(user).fillBlood(20, false);
            cir.setReturnValue(class_1802.field_8574.method_7861(stack, world, user));
        }
    }
}
