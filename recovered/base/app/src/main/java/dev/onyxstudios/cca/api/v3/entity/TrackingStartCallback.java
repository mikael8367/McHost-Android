package dev.onyxstudios.cca.api.v3.entity;

import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.minecraft.class_1297;
import net.minecraft.class_3222;

/* JADX WARN: Classes with same name are omitted, all sources:
  base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-entity-5.2.1.jar:dev/onyxstudios/cca/api/v3/entity/TrackingStartCallback.class
  base.apk:mchost-compat/stacc-153-original-field-annotation.jar:META-INF/jars/cardinal-components-entity-5.2.1.jar:dev/onyxstudios/cca/api/v3/entity/TrackingStartCallback.class
 */
/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-entity-5.2.1.jar:dev/onyxstudios/cca/api/v3/entity/TrackingStartCallback.class */
@FunctionalInterface
public interface TrackingStartCallback {
    public static final Event<TrackingStartCallback> EVENT = EventFactory.createArrayBacked(TrackingStartCallback.class, (p10, e10) -> {
    }, listeners -> {
        return (player, entity) -> {
            for (TrackingStartCallback callback : listeners) {
                callback.onPlayerStartTracking(player, entity);
            }
        };
    });

    void onPlayerStartTracking(class_3222 class_3222Var, class_1297 class_1297Var);
}
