package dev.mrsterner.besmirchment.mixin;

import dev.mrsterner.besmirchment.common.registry.BSMTransformations;
import moriyashiine.bewitchment.common.block.util.BWCropBlock;
import moriyashiine.bewitchment.common.registry.BWDamageSources;
import moriyashiine.bewitchment.common.registry.BWObjects;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:dev/mrsterner/besmirchment/mixin/BWCropBlockMixin.class */
@Mixin({BWCropBlock.class})
public class BWCropBlockMixin {
    @Inject(method = {"onEntityCollision"}, at = {@At("TAIL")}, cancellable = true)
    private void onEntityCollision(class_2680 state, class_1937 world, class_2338 pos, class_1297 entity, CallbackInfo ci2) {
        if ((entity instanceof class_1309) && this == BWObjects.GARLIC_CROP && BSMTransformations.isWerepyre(entity, true)) {
            entity.method_5643(BWDamageSources.create(world, BWDamageSources.MAGIC_COPY), (((class_1309) entity).method_6063() * 1.0f) / 4.0f);
        }
    }
}
