package dev.onyxstudios.cca.mixin.entity.common;

import dev.onyxstudios.cca.api.v3.entity.TrackingStartCallback;
import net.minecraft.class_1297;
import net.minecraft.class_3222;
import net.minecraft.class_3231;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/* JADX WARN: Classes with same name are omitted, all sources:
  base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-entity-5.2.1.jar:dev/onyxstudios/cca/mixin/entity/common/MixinEntityTrackerEntry.class
  base.apk:mchost-compat/stacc-153-original-field-annotation.jar:META-INF/jars/cardinal-components-entity-5.2.1.jar:dev/onyxstudios/cca/mixin/entity/common/MixinEntityTrackerEntry.class
 */
/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-entity-5.2.1.jar:dev/onyxstudios/cca/mixin/entity/common/MixinEntityTrackerEntry.class */
@Mixin({class_3231.class})
public abstract class MixinEntityTrackerEntry {

    @Shadow
    @Final
    private class_1297 field_14049;

    @Inject(method = {"startTracking"}, at = {@At("RETURN")})
    private void onStartedTracking(class_3222 player, CallbackInfo ci2) {
        ((TrackingStartCallback) TrackingStartCallback.EVENT.invoker()).onPlayerStartTracking(player, this.field_14049);
    }
}
