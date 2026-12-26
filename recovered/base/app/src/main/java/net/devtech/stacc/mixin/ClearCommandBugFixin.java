package net.devtech.stacc.mixin;

import java.util.Collection;
import java.util.function.Predicate;
import net.devtech.stacc.StaccGlobals;
import net.minecraft.class_1262;
import net.minecraft.class_1799;
import net.minecraft.class_2168;
import net.minecraft.class_3020;
import net.minecraft.class_3222;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:META-INF/jars/stacc-1.5.3-pre.1.jar:net/devtech/stacc/mixin/ClearCommandBugFixin.class */
@Mixin({class_3020.class})
public class ClearCommandBugFixin {
    @Inject(method = {"execute"}, at = {@At("HEAD")})
    private static void clearCommand(class_2168 source, Collection<class_3222> targets, Predicate<class_1799> item, int maxCount, CallbackInfoReturnable<Integer> cir) {
        StaccGlobals.COUNT.set(0L);
    }

    @ModifyArg(method = {"method_51936", "method_51937", "method_51938", "method_51939"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/text/Text;translatable(Ljava/lang/String;[Ljava/lang/Object;)Lnet/minecraft/text/MutableText;"), index = 1)
    private static Object[] exec(Object[] arr) {
        arr[0] = StaccGlobals.COUNT.get();
        return arr;
    }

    /* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:META-INF/jars/stacc-1.5.3-pre.1.jar:net/devtech/stacc/mixin/ClearCommandBugFixin$InventoriesFixin.class */
    @Mixin({class_1262.class})
    private static class InventoriesFixin {
        private InventoriesFixin() {
        }

        @Inject(method = {"remove(Lnet/minecraft/item/ItemStack;Ljava/util/function/Predicate;IZ)I"}, at = {@At("RETURN")})
        private static void total(class_1799 itemStack, Predicate<class_1799> predicate, int i4, boolean bl, CallbackInfoReturnable<Integer> cir) {
            StaccGlobals.COUNT.set(Long.valueOf(StaccGlobals.COUNT.get().longValue() + ((long) ((Integer) cir.getReturnValue()).intValue())));
        }
    }
}
