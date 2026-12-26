package dev.onyxstudios.cca.api.v3.component;

import dev.onyxstudios.cca.api.v3.component.sync.AutoSyncedComponent;
import dev.onyxstudios.cca.api.v3.component.sync.ComponentPacketWriter;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.class_2658;
import net.minecraft.class_3222;

/* JADX WARN: Classes with same name are omitted, all sources:
  base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-base-5.2.1.jar:dev/onyxstudios/cca/api/v3/component/ComponentProvider.class
  base.apk:mchost-compat/stacc-153-original-field-annotation.jar:META-INF/jars/cardinal-components-base-5.2.1.jar:dev/onyxstudios/cca/api/v3/component/ComponentProvider.class
 */
/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-base-5.2.1.jar:dev/onyxstudios/cca/api/v3/component/ComponentProvider.class */
public interface ComponentProvider extends ComponentAccess {
    ComponentContainer getComponentContainer();

    default Iterable<class_3222> getRecipientsForComponentSync() {
        return List.of();
    }

    @Nullable
    default <C extends AutoSyncedComponent> class_2658 toComponentPacket(ComponentKey<? super C> key, ComponentPacketWriter writer, class_3222 recipient) {
        return null;
    }
}
