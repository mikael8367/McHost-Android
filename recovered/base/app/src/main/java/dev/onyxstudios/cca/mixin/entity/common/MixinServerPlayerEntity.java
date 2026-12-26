package dev.onyxstudios.cca.mixin.entity.common;

import dev.onyxstudios.cca.api.v3.entity.PlayerCopyCallback;
import dev.onyxstudios.cca.internal.entity.SwitchablePlayerEntity;
import net.minecraft.class_3222;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/* JADX WARN: Classes with same name are omitted, all sources:
  base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-entity-5.2.1.jar:dev/onyxstudios/cca/mixin/entity/common/MixinServerPlayerEntity.class
  base.apk:mchost-compat/stacc-153-original-field-annotation.jar:META-INF/jars/cardinal-components-entity-5.2.1.jar:dev/onyxstudios/cca/mixin/entity/common/MixinServerPlayerEntity.class
 */
/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-entity-5.2.1.jar:dev/onyxstudios/cca/mixin/entity/common/MixinServerPlayerEntity.class */
@Mixin({class_3222.class})
public abstract class MixinServerPlayerEntity implements SwitchablePlayerEntity {
    private transient boolean switchingCharacter = false;

    @Override // dev.onyxstudios.cca.internal.entity.SwitchablePlayerEntity
    public void cca$markAsSwitchingCharacter() {
        this.switchingCharacter = true;
    }

    @Override // dev.onyxstudios.cca.internal.entity.SwitchablePlayerEntity
    public boolean cca$isSwitchingCharacter() {
        return this.switchingCharacter;
    }

    @Inject(method = {"copyFrom"}, at = {@At("RETURN")})
    private void copyDataFrom(class_3222 original, boolean lossless, CallbackInfo ci2) {
        ((PlayerCopyCallback) PlayerCopyCallback.EVENT.invoker()).copyData(original, (class_3222) this, lossless);
    }
}
