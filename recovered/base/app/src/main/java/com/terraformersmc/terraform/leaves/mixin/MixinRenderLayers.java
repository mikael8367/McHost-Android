package com.terraformersmc.terraform.leaves.mixin;

import com.terraformersmc.terraform.leaves.block.ExtendedLeavesBlock;
import com.terraformersmc.terraform.wood.block.SmallLogBlock;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1921;
import net.minecraft.class_2680;
import net.minecraft.class_4696;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/terraform-wood-api-v1-7.0.1.jar:com/terraformersmc/terraform/leaves/mixin/MixinRenderLayers.class */
@Mixin({class_4696.class})
@Environment(EnvType.CLIENT)
public class MixinRenderLayers {

    @Shadow
    private static boolean field_21472;

    @Inject(method = {"getBlockLayer"}, at = {@At("HEAD")}, cancellable = true)
    private static void onGetBlockRenderLayer(class_2680 state, CallbackInfoReturnable<class_1921> info) {
        if ((state.method_26204() instanceof ExtendedLeavesBlock) || ((state.method_26204() instanceof SmallLogBlock) && ((Boolean) state.method_11654(SmallLogBlock.HAS_LEAVES)).booleanValue())) {
            info.setReturnValue(field_21472 ? class_1921.method_23579() : class_1921.method_23577());
        }
    }
}
