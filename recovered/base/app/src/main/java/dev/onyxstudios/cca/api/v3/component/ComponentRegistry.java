package dev.onyxstudios.cca.api.v3.component;

import dev.onyxstudios.cca.internal.base.ComponentRegistryImpl;
import java.util.stream.Stream;
import javax.annotation.Nullable;
import net.minecraft.class_2960;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Contract;

/* JADX WARN: Classes with same name are omitted, all sources:
  base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-base-5.2.1.jar:dev/onyxstudios/cca/api/v3/component/ComponentRegistry.class
  base.apk:mchost-compat/stacc-153-original-field-annotation.jar:META-INF/jars/cardinal-components-base-5.2.1.jar:dev/onyxstudios/cca/api/v3/component/ComponentRegistry.class
 */
/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-base-5.2.1.jar:dev/onyxstudios/cca/api/v3/component/ComponentRegistry.class */
@ApiStatus.NonExtendable
public final class ComponentRegistry {
    public static <C extends Component> ComponentKey<C> getOrCreate(class_2960 componentId, Class<C> componentClass) {
        return ComponentRegistryV3.INSTANCE.getOrCreate(componentId, componentClass);
    }

    @Contract(pure = true)
    @Nullable
    public static ComponentKey<?> get(class_2960 id2) {
        return ComponentRegistryImpl.INSTANCE.get(id2);
    }

    @Contract(pure = true)
    public static Stream<ComponentKey<?>> stream() {
        return ComponentRegistryV3.INSTANCE.stream();
    }
}
