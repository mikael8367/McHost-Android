package dev.mrsterner.besmirchment.mixin;

import dev.mrsterner.besmirchment.common.BSMConfig;
import dev.mrsterner.besmirchment.common.block.NoClipContext;
import dev.mrsterner.besmirchment.common.registry.BSMTags;
import net.minecraft.class_1922;
import net.minecraft.class_2338;
import net.minecraft.class_259;
import net.minecraft.class_265;
import net.minecraft.class_3726;
import net.minecraft.class_4970;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:dev/mrsterner/besmirchment/mixin/AbstractBlockStateMixin.class */
@Mixin({class_4970.class_4971.class})
public class AbstractBlockStateMixin {
    @Inject(method = {"getCollisionShape(Lnet/minecraft/world/BlockView;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/ShapeContext;)Lnet/minecraft/util/shape/VoxelShape;"}, at = {@At("HEAD")}, cancellable = true)
    private void getCollisionShape(class_1922 world, class_2338 pos, class_3726 context, CallbackInfoReturnable<class_265> cir) {
        if ((context instanceof NoClipContext) && ((NoClipContext) context).bsm_isNoClipping() && !world.method_8320(pos).method_26164(BSMTags.GHOST_IMPASSABLE)) {
            if (BSMConfig.enablePhasingWhitelist) {
                if (world.method_8320(pos).method_26164(BSMTags.GHOST_WHITELIST)) {
                    cir.setReturnValue(class_259.method_1073());
                    return;
                }
                return;
            }
            cir.setReturnValue(class_259.method_1073());
        }
    }
}
