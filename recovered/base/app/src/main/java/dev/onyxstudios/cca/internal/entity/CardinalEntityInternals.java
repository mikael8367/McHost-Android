package dev.onyxstudios.cca.internal.entity;

import dev.onyxstudios.cca.api.v3.component.Component;
import dev.onyxstudios.cca.api.v3.component.ComponentContainer;
import dev.onyxstudios.cca.api.v3.component.ComponentKey;
import dev.onyxstudios.cca.api.v3.component.CopyableComponent;
import dev.onyxstudios.cca.api.v3.entity.PlayerComponent;
import dev.onyxstudios.cca.api.v3.entity.RespawnCopyStrategy;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import net.minecraft.class_1297;

/* JADX WARN: Classes with same name are omitted, all sources:
  base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-entity-5.2.1.jar:dev/onyxstudios/cca/internal/entity/CardinalEntityInternals.class
  base.apk:mchost-compat/stacc-153-original-field-annotation.jar:META-INF/jars/cardinal-components-entity-5.2.1.jar:dev/onyxstudios/cca/internal/entity/CardinalEntityInternals.class
 */
/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-entity-5.2.1.jar:dev/onyxstudios/cca/internal/entity/CardinalEntityInternals.class */
public final class CardinalEntityInternals {
    public static final RespawnCopyStrategy<Component> DEFAULT_COPY_STRATEGY;
    private static final Map<Class<? extends class_1297>, ComponentContainer.Factory<class_1297>> entityContainerFactories;
    private static final Map<ComponentKey<?>, RespawnCopyStrategy<?>> respawnCopyStrategies;
    private static final Object factoryMutex;
    static final /* synthetic */ boolean $assertionsDisabled;

    static {
        $assertionsDisabled = !CardinalEntityInternals.class.desiredAssertionStatus();
        DEFAULT_COPY_STRATEGY = CardinalEntityInternals::defaultCopyStrategy;
        entityContainerFactories = new HashMap();
        respawnCopyStrategies = new HashMap();
        factoryMutex = new Object();
    }

    private CardinalEntityInternals() {
        throw new AssertionError();
    }

    public static ComponentContainer createEntityComponentContainer(class_1297 entity) {
        Class<?> cls = entity.getClass();
        return ((ComponentContainer.Factory) Objects.requireNonNullElseGet(entityContainerFactories.get(cls), () -> {
            return getEntityFactory(cls);
        })).createContainer(entity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static synchronized ComponentContainer.Factory<class_1297> getEntityFactory(Class<? extends class_1297> entityClass) {
        ComponentContainer.Factory<class_1297> factory;
        ComponentContainer.Factory<class_1297> existing = entityContainerFactories.get(entityClass);
        if (existing != null) {
            return existing;
        }
        if (StaticEntityComponentPlugin.INSTANCE.requiresStaticFactory(entityClass)) {
            factory = StaticEntityComponentPlugin.INSTANCE.buildDedicatedFactory(entityClass);
        } else {
            Class<? super Object> superclass = entityClass.getSuperclass();
            if (!$assertionsDisabled && !class_1297.class.isAssignableFrom(superclass)) {
                throw new AssertionError("requiresStaticFactory returned false on Entity?");
            }
            factory = getEntityFactory(superclass);
        }
        entityContainerFactories.put(entityClass, factory);
        return factory;
    }

    public static <C extends Component> void registerRespawnCopyStrat(ComponentKey<? super C> type, RespawnCopyStrategy<? super C> strategy) {
        respawnCopyStrategies.put(type, strategy);
    }

    public static <C extends Component> RespawnCopyStrategy<? super C> getRespawnCopyStrategy(ComponentKey<C> type) {
        return (RespawnCopyStrategy) respawnCopyStrategies.getOrDefault(type, DEFAULT_COPY_STRATEGY);
    }

    private static void defaultCopyStrategy(Component from, Component to, boolean lossless, boolean keepInventory, boolean sameCharacter) {
        if (to instanceof PlayerComponent) {
            playerComponentCopy(from, (PlayerComponent) to, lossless, keepInventory, sameCharacter);
        } else {
            RespawnCopyStrategy.LOSSLESS_ONLY.copyForRespawn(from, to, lossless, keepInventory, sameCharacter);
        }
    }

    private static <C extends Component> void playerComponentCopy(Component from, PlayerComponent<C> to, boolean lossless, boolean keepInventory, boolean sameCharacter) {
        if (to.shouldCopyForRespawn(lossless, keepInventory, sameCharacter)) {
            to.copyForRespawn(from, lossless, keepInventory, sameCharacter);
        }
    }

    public static <C extends Component> void copyAsCopyable(Component from, CopyableComponent<C> to) {
        to.copyFrom(from);
    }
}
