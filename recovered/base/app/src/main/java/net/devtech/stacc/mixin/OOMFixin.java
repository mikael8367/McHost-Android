package net.devtech.stacc.mixin;

import net.minecraft.class_1264;
import net.minecraft.class_1799;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:META-INF/jars/stacc-1.5.3-pre.1.jar:net/devtech/stacc/mixin/OOMFixin.class */
@Mixin({class_1264.class})
public class OOMFixin {
    @Redirect(method = {"spawn(Lnet/minecraft/world/World;DDDLnet/minecraft/item/ItemStack;)V"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/item/ItemStack;split(I)Lnet/minecraft/item/ItemStack;"))
    private static class_1799 noSplit(class_1799 stack, int amount) {
        class_1799 copy = stack.method_7972();
        stack.method_7939(0);
        return copy;
    }
}
