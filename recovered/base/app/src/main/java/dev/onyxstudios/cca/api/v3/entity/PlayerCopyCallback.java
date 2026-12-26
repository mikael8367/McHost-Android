package dev.onyxstudios.cca.api.v3.entity;

import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.minecraft.class_3222;

/* JADX WARN: Classes with same name are omitted, all sources:
  base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-entity-5.2.1.jar:dev/onyxstudios/cca/api/v3/entity/PlayerCopyCallback.class
  base.apk:mchost-compat/stacc-153-original-field-annotation.jar:META-INF/jars/cardinal-components-entity-5.2.1.jar:dev/onyxstudios/cca/api/v3/entity/PlayerCopyCallback.class
 */
/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-entity-5.2.1.jar:dev/onyxstudios/cca/api/v3/entity/PlayerCopyCallback.class */
@FunctionalInterface
public interface PlayerCopyCallback {
    public static final Event<PlayerCopyCallback> EVENT = EventFactory.createArrayBacked(PlayerCopyCallback.class, listeners -> {
        return (original, clone, lossless) -> {
            for (PlayerCopyCallback callback : listeners) {
                callback.copyData(original, clone, lossless);
            }
        };
    });

    void copyData(class_3222 class_3222Var, class_3222 class_3222Var2, boolean z2);
}
