package dev.onyxstudios.cca.api.v3.component;

import java.util.Collection;
import java.util.Collections;
import net.minecraft.class_2960;

/* JADX WARN: Classes with same name are omitted, all sources:
  base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-base-5.2.1.jar:dev/onyxstudios/cca/api/v3/component/StaticComponentInitializer.class
  base.apk:mchost-compat/stacc-153-original-field-annotation.jar:META-INF/jars/cardinal-components-base-5.2.1.jar:dev/onyxstudios/cca/api/v3/component/StaticComponentInitializer.class
 */
/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-base-5.2.1.jar:dev/onyxstudios/cca/api/v3/component/StaticComponentInitializer.class */
public interface StaticComponentInitializer {
    default Collection<class_2960> getSupportedComponentKeys() {
        return Collections.emptySet();
    }

    default void finalizeStaticBootstrap() {
    }
}
