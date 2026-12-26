package dev.onyxstudios.cca.internal.base;

import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.Preconditions;
import dev.onyxstudios.cca.api.v3.component.Component;
import dev.onyxstudios.cca.api.v3.component.ComponentKey;
import dev.onyxstudios.cca.api.v3.component.ComponentRegistryV3;
import dev.onyxstudios.cca.internal.base.asm.CcaBootstrap;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.stream.Stream;
import javax.annotation.Nullable;
import net.minecraft.class_2960;

/* JADX WARN: Classes with same name are omitted, all sources:
  base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-base-5.2.1.jar:dev/onyxstudios/cca/internal/base/ComponentRegistryImpl.class
  base.apk:mchost-compat/stacc-153-original-field-annotation.jar:META-INF/jars/cardinal-components-base-5.2.1.jar:dev/onyxstudios/cca/internal/base/ComponentRegistryImpl.class
 */
/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-base-5.2.1.jar:dev/onyxstudios/cca/internal/base/ComponentRegistryImpl.class */
public final class ComponentRegistryImpl implements ComponentRegistryV3 {
    public static final ComponentRegistryImpl INSTANCE = new ComponentRegistryImpl();
    private final Map<class_2960, ComponentKey<?>> keys = new HashMap();

    @Override // dev.onyxstudios.cca.api.v3.component.ComponentRegistryV3
    public synchronized <T extends Component> ComponentKey<T> getOrCreate(class_2960 class_2960Var, Class<T> cls) {
        Preconditions.checkArgument(Component.class.isAssignableFrom(cls), "Component interface must extend " + Component.class.getCanonicalName());
        ComponentKey<T> componentKey = (ComponentKey<T>) get(class_2960Var);
        if (componentKey != null) {
            if (componentKey.getComponentClass() != cls) {
                throw new IllegalStateException("Registered component " + class_2960Var + " twice with 2 different classes: " + componentKey.getComponentClass() + ", " + cls);
            }
            return componentKey;
        }
        Class<? extends ComponentKey<?>> generatedComponentTypeClass = CcaBootstrap.INSTANCE.getGeneratedComponentTypeClass(class_2960Var);
        if (generatedComponentTypeClass == null) {
            throw new IllegalStateException(class_2960Var + " was not registered through mod metadata or plugin");
        }
        ComponentKey<T> componentKeyInstantiateStaticType = instantiateStaticType(generatedComponentTypeClass, class_2960Var, cls);
        this.keys.put(class_2960Var, componentKeyInstantiateStaticType);
        return componentKeyInstantiateStaticType;
    }

    private <T extends Component> ComponentKey<T> instantiateStaticType(Class<? extends ComponentKey<?>> generated, class_2960 componentId, Class<T> componentClass) {
        try {
            ComponentKey<T> ret = (ComponentKey) generated.getConstructor(class_2960.class, Class.class).newInstance(componentId, componentClass);
            return ret;
        } catch (IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e10) {
            throw new IllegalStateException("Failed to create statically declared component type", e10);
        }
    }

    @Override // dev.onyxstudios.cca.api.v3.component.ComponentRegistryV3
    @Nullable
    public ComponentKey<?> get(class_2960 id2) {
        return this.keys.get(id2);
    }

    @Override // dev.onyxstudios.cca.api.v3.component.ComponentRegistryV3
    public Stream<ComponentKey<?>> stream() {
        return new HashSet(this.keys.values()).stream();
    }

    @VisibleForTesting
    void clear(class_2960 id2) {
        this.keys.remove(id2);
    }
}
