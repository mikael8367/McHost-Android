package dev.onyxstudios.cca.api.v3.component;

import dev.onyxstudios.cca.internal.base.ComponentRegistryImpl;
import java.util.stream.Stream;
import javax.annotation.Nullable;
import net.minecraft.class_2960;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Contract;

/* JADX WARN: Classes with same name are omitted, all sources:
  base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-base-5.2.1.jar:dev/onyxstudios/cca/api/v3/component/ComponentRegistryV3.class
  base.apk:mchost-compat/stacc-153-original-field-annotation.jar:META-INF/jars/cardinal-components-base-5.2.1.jar:dev/onyxstudios/cca/api/v3/component/ComponentRegistryV3.class
 */
/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-base-5.2.1.jar:dev/onyxstudios/cca/api/v3/component/ComponentRegistryV3.class */
@ApiStatus.NonExtendable
public interface ComponentRegistryV3 {
    public static final ComponentRegistryV3 INSTANCE = ComponentRegistryImpl.INSTANCE;

    <C extends Component> ComponentKey<C> getOrCreate(class_2960 class_2960Var, Class<C> cls);

    @Contract(pure = true)
    @Nullable
    ComponentKey<?> get(class_2960 class_2960Var);

    Stream<ComponentKey<?>> stream();
}
