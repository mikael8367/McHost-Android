package net.devtech.stacc.mixin;

import net.minecraft.class_1661;
import net.minecraft.class_1799;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:META-INF/jars/stacc-1.5.3-pre.1.jar:net/devtech/stacc/mixin/PlayerInventoryMixin.class */
@Mixin({class_1661.class})
public class PlayerInventoryMixin {
    @Redirect(method = {"addStack(ILnet/minecraft/item/ItemStack;)I"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/item/ItemStack;getMaxCount()I"))
    public int addStack(class_1799 stack, int slot, class_1799 realStack) {
        if (stack.method_7960()) {
            return realStack.method_7914();
        }
        return stack.method_7914();
    }
}
