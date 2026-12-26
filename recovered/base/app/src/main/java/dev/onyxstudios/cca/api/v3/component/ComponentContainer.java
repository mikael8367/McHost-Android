package dev.onyxstudios.cca.api.v3.component;

import com.demonwav.mcdev.annotations.CheckEnv;
import com.demonwav.mcdev.annotations.Env;
import dev.onyxstudios.cca.api.v3.util.NbtSerializable;
import dev.onyxstudios.cca.internal.base.GenericContainerBuilder;
import dev.onyxstudios.cca.internal.base.asm.StaticComponentPluginBase;
import java.util.List;
import java.util.Set;
import net.minecraft.class_2487;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.Nullable;

/* JADX WARN: Classes with same name are omitted, all sources:
  base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-base-5.2.1.jar:dev/onyxstudios/cca/api/v3/component/ComponentContainer.class
  base.apk:mchost-compat/stacc-153-original-field-annotation.jar:META-INF/jars/cardinal-components-base-5.2.1.jar:dev/onyxstudios/cca/api/v3/component/ComponentContainer.class
 */
/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-base-5.2.1.jar:dev/onyxstudios/cca/api/v3/component/ComponentContainer.class */
@ApiStatus.NonExtendable
public interface ComponentContainer extends NbtSerializable {
    public static final ComponentContainer EMPTY = StaticComponentPluginBase.createEmptyContainer();

    @Contract(pure = true)
    Set<ComponentKey<?>> keys();

    @Contract(pure = true)
    boolean hasComponents();

    @Contract(mutates = "this")
    void copyFrom(ComponentContainer componentContainer);

    void tickServerComponents();

    @CheckEnv(Env.CLIENT)
    void tickClientComponents();

    @Override // dev.onyxstudios.cca.api.v3.util.NbtSerializable
    @Contract(mutates = "this")
    void fromTag(class_2487 class_2487Var);

    @Override // dev.onyxstudios.cca.api.v3.util.NbtSerializable
    @Contract(mutates = "param")
    class_2487 toTag(class_2487 class_2487Var);

    /* JADX WARN: Classes with same name are omitted, all sources:
      base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-base-5.2.1.jar:dev/onyxstudios/cca/api/v3/component/ComponentContainer$Factory.class
      base.apk:mchost-compat/stacc-153-original-field-annotation.jar:META-INF/jars/cardinal-components-base-5.2.1.jar:dev/onyxstudios/cca/api/v3/component/ComponentContainer$Factory.class
     */
    /* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-base-5.2.1.jar:dev/onyxstudios/cca/api/v3/component/ComponentContainer$Factory.class */
    @ApiStatus.NonExtendable
    public interface Factory<T> {
        @Contract("_ -> new")
        ComponentContainer createContainer(@Nullable T t10);

        @Contract(value = "-> new", pure = true)
        static Builder<Void> builder() {
            return new Builder<>(Void.class);
        }

        @Contract(value = "_ -> new", pure = true)
        static <T> Builder<T> builder(Class<T> singleArgClass) {
            return new Builder<>(singleArgClass);
        }

        /* JADX WARN: Classes with same name are omitted, all sources:
          base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-base-5.2.1.jar:dev/onyxstudios/cca/api/v3/component/ComponentContainer$Factory$Builder.class
          base.apk:mchost-compat/stacc-153-original-field-annotation.jar:META-INF/jars/cardinal-components-base-5.2.1.jar:dev/onyxstudios/cca/api/v3/component/ComponentContainer$Factory$Builder.class
         */
        /* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-base-5.2.1.jar:dev/onyxstudios/cca/api/v3/component/ComponentContainer$Factory$Builder.class */
        public static final class Builder<T> extends GenericContainerBuilder<ComponentFactory<T, ?>, Factory<T>> {
            Builder(Class<T> argClass) {
                super(ComponentFactory.class, Factory.class, List.of(argClass), t10 -> {
                    return ComponentContainer.EMPTY;
                });
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Contract(mutates = "this")
            public <C extends Component> Builder<T> component(ComponentKey<C> key, ComponentFactory<T, ? extends C> factory) {
                return component(key, key.getComponentClass(), factory);
            }

            @Contract(mutates = "this")
            public <C extends Component> Builder<T> component(ComponentKey<? super C> key, Class<C> implClass, ComponentFactory<T, ? extends C> factory) {
                return component((ComponentKey) key, (Class) implClass, (ComponentFactory) factory, Set.of());
            }

            @Contract(mutates = "this")
            @ApiStatus.Experimental
            public <C extends Component> Builder<T> component(ComponentKey<? super C> key, Class<C> implClass, ComponentFactory<T, ? extends C> factory, Set<ComponentKey<?>> dependencies) {
                super.component((ComponentKey) key, (Class) implClass, factory, dependencies);
                return this;
            }

            @Override // dev.onyxstudios.cca.internal.base.GenericContainerBuilder
            public Builder<T> factoryNameSuffix(String factoryNameSuffix) {
                super.factoryNameSuffix(factoryNameSuffix);
                return this;
            }

            @Override // dev.onyxstudios.cca.internal.base.GenericContainerBuilder
            public Factory<T> build() {
                return (Factory) super.build();
            }

            @Deprecated(forRemoval = true)
            public Factory<T> build(@Nullable String factoryNameSuffix) {
                if (factoryNameSuffix != null) {
                    factoryNameSuffix(factoryNameSuffix);
                }
                return build();
            }
        }
    }
}
