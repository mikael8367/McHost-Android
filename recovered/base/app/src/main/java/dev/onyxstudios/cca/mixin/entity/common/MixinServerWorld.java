package dev.onyxstudios.cca.mixin.entity.common;

import dev.onyxstudios.cca.api.v3.component.ComponentProvider;
import net.minecraft.class_1297;
import net.minecraft.class_3218;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/* JADX WARN: Classes with same name are omitted, all sources:
  base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-entity-5.2.1.jar:dev/onyxstudios/cca/mixin/entity/common/MixinServerWorld.class
  base.apk:mchost-compat/stacc-153-original-field-annotation.jar:META-INF/jars/cardinal-components-entity-5.2.1.jar:dev/onyxstudios/cca/mixin/entity/common/MixinServerWorld.class
 */
/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-entity-5.2.1.jar:dev/onyxstudios/cca/mixin/entity/common/MixinServerWorld.class */
@Mixin({class_3218.class})
public abstract class MixinServerWorld {
    @Inject(method = {"tickEntity"}, at = {@At(value = "INVOKE", target = "Lnet/minecraft/entity/Entity;tick()V", shift = At.Shift.AFTER)})
    private void tick(class_1297 entity, CallbackInfo ci2) {
        ((ComponentProvider) entity).getComponentContainer().tickServerComponents();
    }

    @Inject(method = {"tickPassenger"}, at = {@At(value = "INVOKE", target = "Lnet/minecraft/entity/Entity;tickRiding()V", shift = At.Shift.AFTER)})
    private void tickRiding(class_1297 vehicle, class_1297 passenger, CallbackInfo ci2) {
        ((ComponentProvider) passenger).getComponentContainer().tickServerComponents();
    }
}
