package net.devtech.stacc.mixin;

import java.util.Set;
import net.minecraft.class_1703;
import net.minecraft.class_1735;
import net.minecraft.class_1799;
import net.minecraft.class_3532;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:META-INF/jars/stacc-1.5.3-pre.1.jar:net/devtech/stacc/mixin/DesktopHandSplayedDuplicationFixin.class */
@Mixin({class_1703.class})
public class DesktopHandSplayedDuplicationFixin {
    @Redirect(method = {"calculateStackSize"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/util/math/MathHelper;floor(F)I"))
    private static int floor(float input, Set<class_1735> slots, int mode, class_1799 stack) {
        return class_3532.method_15357(((double) stack.method_7947()) / ((double) slots.size()));
    }
}
