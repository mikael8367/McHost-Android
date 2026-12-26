package dev.onyxstudios.cca.mixin.entity.common;

import net.minecraft.class_1308;
import net.minecraft.class_1799;
import net.minecraft.class_2487;
import net.minecraft.class_5761;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/* JADX WARN: Classes with same name are omitted, all sources:
  base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-entity-5.2.1.jar:dev/onyxstudios/cca/mixin/entity/common/BucketableMixin.class
  base.apk:mchost-compat/stacc-153-original-field-annotation.jar:META-INF/jars/cardinal-components-entity-5.2.1.jar:dev/onyxstudios/cca/mixin/entity/common/BucketableMixin.class
 */
/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-entity-5.2.1.jar:dev/onyxstudios/cca/mixin/entity/common/BucketableMixin.class */
@Mixin({class_5761.class})
public interface BucketableMixin {
    @Inject(method = {"copyDataToStack(Lnet/minecraft/entity/mob/MobEntity;Lnet/minecraft/item/ItemStack;)V"}, at = {@At("RETURN")})
    private static void writeComponentsToStack(class_1308 entity, class_1799 stack, CallbackInfo ci2) {
        class_2487 nbt = stack.method_7969();
        if (nbt != null) {
            entity.asComponentProvider().getComponentContainer().toTag(nbt);
        }
    }

    @Inject(method = {"copyDataFromNbt(Lnet/minecraft/entity/mob/MobEntity;Lnet/minecraft/nbt/NbtCompound;)V"}, at = {@At("RETURN")})
    private static void readComponentsFromStack(class_1308 entity, class_2487 nbt, CallbackInfo ci2) {
        entity.asComponentProvider().getComponentContainer().fromTag(nbt);
    }
}
