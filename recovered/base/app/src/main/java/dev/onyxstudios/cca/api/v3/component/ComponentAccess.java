package dev.onyxstudios.cca.api.v3.component;

import dev.onyxstudios.cca.api.v3.component.sync.ComponentPacketWriter;
import dev.onyxstudios.cca.api.v3.component.sync.PlayerSyncPredicate;

/* JADX WARN: Classes with same name are omitted, all sources:
  base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-base-5.2.1.jar:dev/onyxstudios/cca/api/v3/component/ComponentAccess.class
  base.apk:mchost-compat/stacc-153-original-field-annotation.jar:META-INF/jars/cardinal-components-base-5.2.1.jar:dev/onyxstudios/cca/api/v3/component/ComponentAccess.class
 */
/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-base-5.2.1.jar:dev/onyxstudios/cca/api/v3/component/ComponentAccess.class */
public interface ComponentAccess {
    default <C extends Component> C getComponent(ComponentKey<C> componentKey) {
        return (C) componentKey.get(asComponentProvider());
    }

    default void syncComponent(ComponentKey<?> key) {
        key.sync(asComponentProvider());
    }

    default void syncComponent(ComponentKey<?> key, ComponentPacketWriter packetWriter) {
        key.sync(asComponentProvider(), packetWriter);
    }

    default void syncComponent(ComponentKey<?> key, ComponentPacketWriter packetWriter, PlayerSyncPredicate predicate) {
        key.sync(asComponentProvider(), packetWriter, predicate);
    }

    default ComponentProvider asComponentProvider() {
        return (ComponentProvider) this;
    }
}
