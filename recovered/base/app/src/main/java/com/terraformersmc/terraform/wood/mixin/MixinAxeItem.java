package com.terraformersmc.terraform.wood.mixin;

import com.terraformersmc.terraform.wood.block.BareSmallLogBlock;
import com.terraformersmc.terraform.wood.block.QuarterLogBlock;
import java.util.Optional;
import net.minecraft.class_1743;
import net.minecraft.class_2248;
import net.minecraft.class_2680;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/terraform-wood-api-v1-7.0.1.jar:com/terraformersmc/terraform/wood/mixin/MixinAxeItem.class */
@Mixin({class_1743.class})
public class MixinAxeItem {
    @Inject(method = {"getStrippedState"}, at = {@At("TAIL")}, cancellable = true)
    private void terraform$getStrippedState(class_2680 oldState, CallbackInfoReturnable<Optional<class_2680>> cir) {
        ((Optional) cir.getReturnValue()).ifPresent(newState -> {
            class_2248 newBlock = newState.method_26204();
            if ((newBlock instanceof BareSmallLogBlock) || (newBlock instanceof QuarterLogBlock)) {
                cir.setReturnValue(Optional.of(newBlock.method_34725(oldState)));
            }
        });
    }
}
