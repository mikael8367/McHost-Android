package net.devtech.stacc.mixin;

import net.minecraft.class_1799;
import net.minecraft.class_5537;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:META-INF/jars/stacc-1.5.3-pre.1.jar:net/devtech/stacc/mixin/BundleItemMixin.class */
@Mixin({class_5537.class})
public class BundleItemMixin {
    @Inject(at = {@At("RETURN")}, method = {"getItemOccupancy"}, cancellable = true)
    private static void getItemOccupancyFix(class_1799 stack, CallbackInfoReturnable<Integer> c10) {
        if (((Integer) c10.getReturnValue()).intValue() <= 0) {
            c10.setReturnValue(1);
        }
    }
}
