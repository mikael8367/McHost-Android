package dev.mrsterner.besmirchment.mixin;

import java.util.List;
import moriyashiine.bewitchment.api.BewitchmentAPI;
import moriyashiine.bewitchment.common.registry.BWObjects;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1799;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2586;
import net.minecraft.class_2680;
import net.minecraft.class_3218;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:dev/mrsterner/besmirchment/mixin/BlockMixin.class */
@Mixin({class_2248.class})
public class BlockMixin {
    @Inject(method = {"getDroppedStacks(Lnet/minecraft/block/BlockState;Lnet/minecraft/server/world/ServerWorld;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/entity/BlockEntity;Lnet/minecraft/entity/Entity;Lnet/minecraft/item/ItemStack;)Ljava/util/List;"}, at = {@At("RETURN")})
    private static void getDroppedStacks(class_2680 state, class_3218 world, class_2338 pos, class_2586 blockEntity, class_1297 entity, class_1799 stack, CallbackInfoReturnable<List<class_1799>> cir) {
        if ((entity instanceof class_1309) && state.method_26204() == BWObjects.GARLIC_CROP && BewitchmentAPI.isVampire(entity, true)) {
            entity.method_5643(entity.method_37908().method_48963().method_48831(), (((class_1309) entity).method_6063() * 1.0f) / 2.0f);
        }
    }
}
