package dev.onyxstudios.cca.internal.entity;

import dev.onyxstudios.cca.api.v3.component.Component;
import dev.onyxstudios.cca.api.v3.component.ComponentContainer;
import dev.onyxstudios.cca.api.v3.component.ComponentFactory;
import dev.onyxstudios.cca.api.v3.component.ComponentKey;
import dev.onyxstudios.cca.api.v3.entity.EntityComponentFactoryRegistry;
import dev.onyxstudios.cca.api.v3.entity.EntityComponentInitializer;
import dev.onyxstudios.cca.api.v3.entity.PlayerComponent;
import dev.onyxstudios.cca.api.v3.entity.RespawnCopyStrategy;
import dev.onyxstudios.cca.internal.base.LazyDispatcher;
import dev.onyxstudios.cca.internal.base.QualifiedComponentFactory;
import dev.onyxstudios.cca.internal.base.asm.StaticComponentLoadingException;
import dev.onyxstudios.cca.internal.base.asm.StaticComponentPluginBase;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Predicate;
import net.minecraft.class_1297;
import net.minecraft.class_1657;

/* JADX WARN: Classes with same name are omitted, all sources:
  base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-entity-5.2.1.jar:dev/onyxstudios/cca/internal/entity/StaticEntityComponentPlugin.class
  base.apk:mchost-compat/stacc-153-original-field-annotation.jar:META-INF/jars/cardinal-components-entity-5.2.1.jar:dev/onyxstudios/cca/internal/entity/StaticEntityComponentPlugin.class
 */
/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-entity-5.2.1.jar:dev/onyxstudios/cca/internal/entity/StaticEntityComponentPlugin.class */
public final class StaticEntityComponentPlugin extends LazyDispatcher implements EntityComponentFactoryRegistry {
    public static final StaticEntityComponentPlugin INSTANCE = new StaticEntityComponentPlugin();
    private final List<PredicatedComponentFactory<?>> dynamicFactories;
    private final Map<Class<? extends class_1297>, Map<ComponentKey<?>, QualifiedComponentFactory<ComponentFactory<? extends class_1297, ?>>>> componentFactories;

    private StaticEntityComponentPlugin() {
        super("instantiating an entity");
        this.dynamicFactories = new ArrayList();
        this.componentFactories = new HashMap();
    }

    private static String getSuffix(Class<?> entityClass) {
        String simpleName = entityClass.getSimpleName();
        return String.format("EntityImpl_%s_%s", simpleName, Integer.toHexString(entityClass.getName().hashCode()));
    }

    public boolean requiresStaticFactory(Class<? extends class_1297> entityClass) {
        ensureInitialized();
        for (PredicatedComponentFactory<?> dynamicFactory : this.dynamicFactories) {
            dynamicFactory.tryRegister(entityClass);
        }
        return entityClass == class_1297.class || this.componentFactories.containsKey(entityClass);
    }

    public ComponentContainer.Factory<class_1297> buildDedicatedFactory(Class<? extends class_1297> entityClass) {
        ensureInitialized();
        LinkedHashMap<ComponentKey<?>, QualifiedComponentFactory<ComponentFactory<? extends class_1297, ?>>> compiled = new LinkedHashMap<>(this.componentFactories.getOrDefault(entityClass, Collections.emptyMap()));
        Class<?> type = entityClass;
        while (type != class_1297.class) {
            type = type.getSuperclass();
            Map<ComponentKey<?>, QualifiedComponentFactory<ComponentFactory<? extends class_1297, ?>>> orDefault = this.componentFactories.getOrDefault(type, Collections.emptyMap());
            Objects.requireNonNull(compiled);
            orDefault.forEach((v1, v2) -> {
                r1.putIfAbsent(v1, v2);
            });
        }
        ComponentContainer.Factory.Builder<class_1297> builder = ComponentContainer.Factory.builder(class_1297.class).factoryNameSuffix(getSuffix(entityClass));
        for (Map.Entry<ComponentKey<?>, QualifiedComponentFactory<ComponentFactory<? extends class_1297, ?>>> entry : compiled.entrySet()) {
            addToBuilder(builder, entry);
        }
        return builder.build();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <C extends Component> void addToBuilder(ComponentContainer.Factory.Builder<class_1297> builder, Map.Entry<ComponentKey<?>, QualifiedComponentFactory<ComponentFactory<? extends class_1297, ?>>> entry) {
        builder.component((ComponentKey) entry.getKey(), (Class) entry.getValue().impl(), (ComponentFactory<class_1297, ? extends C>) entry.getValue().factory(), entry.getValue().dependencies());
    }

    @Override // dev.onyxstudios.cca.internal.base.LazyDispatcher
    protected void init() {
        StaticComponentPluginBase.processInitializers(StaticComponentPluginBase.getComponentEntrypoints("cardinal-components-entity", EntityComponentInitializer.class), initializer -> {
            initializer.registerEntityComponentFactories(this);
        });
    }

    @Override // dev.onyxstudios.cca.api.v3.entity.EntityComponentFactoryRegistry
    public <C extends Component, E extends class_1297> void registerFor(Class<E> target, ComponentKey<C> type, ComponentFactory<E, ? extends C> factory) {
        checkLoading(EntityComponentFactoryRegistry.class, "register");
        register0(target, type, new QualifiedComponentFactory(factory, type.getComponentClass(), Set.of()));
    }

    @Override // dev.onyxstudios.cca.api.v3.entity.EntityComponentFactoryRegistry
    public <C extends Component> void registerFor(Predicate<Class<? extends class_1297>> test, ComponentKey<C> type, ComponentFactory<class_1297, C> factory) {
        this.dynamicFactories.add(new PredicatedComponentFactory<>(test, type, new QualifiedComponentFactory(factory, type.getComponentClass(), Set.of())));
    }

    @Override // dev.onyxstudios.cca.api.v3.entity.EntityComponentFactoryRegistry
    public <C extends Component, E extends class_1297> EntityComponentFactoryRegistry.Registration<C, E> beginRegistration(Class<E> target, ComponentKey<C> key) {
        return new RegistrationImpl(target, key);
    }

    @Override // dev.onyxstudios.cca.api.v3.entity.EntityComponentFactoryRegistry
    public <C extends PlayerComponent<? super C>> void registerForPlayers(ComponentKey<? super C> key, ComponentFactory<class_1657, C> factory) {
        registerForPlayers(key, factory, CardinalEntityInternals.DEFAULT_COPY_STRATEGY);
    }

    @Override // dev.onyxstudios.cca.api.v3.entity.EntityComponentFactoryRegistry
    public <C extends Component, P extends C> void registerForPlayers(ComponentKey<C> key, ComponentFactory<class_1657, P> factory, RespawnCopyStrategy<? super P> respawnStrategy) {
        registerFor(class_1657.class, key, factory);
        CardinalEntityInternals.registerRespawnCopyStrat(key, respawnStrategy);
    }

    private <C extends Component, F extends C, E extends class_1297> void register0(Class<? extends E> target, ComponentKey<? super C> key, QualifiedComponentFactory<ComponentFactory<E, F>> factory) {
        Map<ComponentKey<?>, QualifiedComponentFactory<ComponentFactory<? extends class_1297, ?>>> specializedMap = this.componentFactories.computeIfAbsent(target, t10 -> {
            return new LinkedHashMap();
        });
        QualifiedComponentFactory<ComponentFactory<? extends class_1297, ?>> previousFactory = specializedMap.get(key);
        if (previousFactory != null) {
            throw new StaticComponentLoadingException("Duplicate factory declarations for " + key.getId() + " on " + target + ": " + factory + " and " + previousFactory);
        }
        specializedMap.put(key, factory);
        QualifiedComponentFactory.checkNoDependencyCycles(specializedMap);
    }

    /* JADX WARN: Classes with same name are omitted, all sources:
      base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-entity-5.2.1.jar:dev/onyxstudios/cca/internal/entity/StaticEntityComponentPlugin$PredicatedComponentFactory.class
      base.apk:mchost-compat/stacc-153-original-field-annotation.jar:META-INF/jars/cardinal-components-entity-5.2.1.jar:dev/onyxstudios/cca/internal/entity/StaticEntityComponentPlugin$PredicatedComponentFactory.class
     */
    /* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-entity-5.2.1.jar:dev/onyxstudios/cca/internal/entity/StaticEntityComponentPlugin$PredicatedComponentFactory.class */
    private final class PredicatedComponentFactory<C extends Component> {
        private final Predicate<Class<? extends class_1297>> predicate;
        private final ComponentKey<? super C> type;
        private final QualifiedComponentFactory<ComponentFactory<class_1297, C>> factory;

        public PredicatedComponentFactory(Predicate<Class<? extends class_1297>> predicate, ComponentKey<? super C> type, QualifiedComponentFactory<ComponentFactory<class_1297, C>> factory) {
            this.type = type;
            this.factory = factory;
            this.predicate = predicate;
        }

        public void tryRegister(Class<? extends class_1297> clazz) {
            if (this.predicate.test(clazz)) {
                StaticEntityComponentPlugin.this.register0(clazz, this.type, this.factory);
            }
        }
    }

    /* JADX WARN: Classes with same name are omitted, all sources:
      base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-entity-5.2.1.jar:dev/onyxstudios/cca/internal/entity/StaticEntityComponentPlugin$RegistrationImpl.class
      base.apk:mchost-compat/stacc-153-original-field-annotation.jar:META-INF/jars/cardinal-components-entity-5.2.1.jar:dev/onyxstudios/cca/internal/entity/StaticEntityComponentPlugin$RegistrationImpl.class
     */
    /* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-entity-5.2.1.jar:dev/onyxstudios/cca/internal/entity/StaticEntityComponentPlugin$RegistrationImpl.class */
    private final class RegistrationImpl<C extends Component, E extends class_1297> implements EntityComponentFactoryRegistry.Registration<C, E> {
        private final Class<E> target;
        private final ComponentKey<? super C> key;
        private Class<C> componentClass;
        private final Set<ComponentKey<?>> dependencies = new LinkedHashSet();
        private Predicate<Class<? extends E>> test = null;

        /* JADX WARN: Multi-variable type inference failed */
        RegistrationImpl(Class<E> target, ComponentKey<C> componentKey) {
            this.target = target;
            this.componentClass = componentKey.getComponentClass();
            this.key = componentKey;
        }

        @Override // dev.onyxstudios.cca.api.v3.entity.EntityComponentFactoryRegistry.Registration
        public EntityComponentFactoryRegistry.Registration<C, E> filter(Predicate<Class<? extends E>> test) {
            this.test = this.test == null ? test : this.test.and(test);
            return this;
        }

        @Override // dev.onyxstudios.cca.api.v3.entity.EntityComponentFactoryRegistry.Registration
        public EntityComponentFactoryRegistry.Registration<C, E> after(ComponentKey<?> dependency) {
            this.dependencies.add(dependency);
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // dev.onyxstudios.cca.api.v3.entity.EntityComponentFactoryRegistry.Registration
        public <I extends C> EntityComponentFactoryRegistry.Registration<I, E> impl(Class<I> impl) {
            this.componentClass = impl;
            return this;
        }

        @Override // dev.onyxstudios.cca.api.v3.entity.EntityComponentFactoryRegistry.Registration
        public EntityComponentFactoryRegistry.Registration<C, E> respawnStrategy(RespawnCopyStrategy<? super C> strategy) {
            CardinalEntityInternals.registerRespawnCopyStrat(this.key, strategy);
            return this;
        }

        @Override // dev.onyxstudios.cca.api.v3.entity.EntityComponentFactoryRegistry.Registration
        public void end(ComponentFactory<E, C> factory) {
            StaticEntityComponentPlugin.this.checkLoading(EntityComponentFactoryRegistry.Registration.class, "end");
            if (this.test == null) {
                StaticEntityComponentPlugin.this.register0(this.target, this.key, new QualifiedComponentFactory(factory, this.componentClass, this.dependencies));
            } else {
                StaticEntityComponentPlugin.this.dynamicFactories.add(StaticEntityComponentPlugin.this.new PredicatedComponentFactory<>(c10 -> {
                    return this.target.isAssignableFrom(c10) && this.test.test(c10.asSubclass(this.target));
                }, this.key, new QualifiedComponentFactory(entity -> {
                    return factory.createComponent(this.target.cast(entity));
                }, this.componentClass, this.dependencies)));
            }
        }
    }
}
