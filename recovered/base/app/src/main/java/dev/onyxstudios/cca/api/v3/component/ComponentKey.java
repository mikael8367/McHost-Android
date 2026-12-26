package dev.onyxstudios.cca.api.v3.component;

import dev.onyxstudios.cca.api.v3.component.Component;
import dev.onyxstudios.cca.api.v3.component.sync.AutoSyncedComponent;
import dev.onyxstudios.cca.api.v3.component.sync.ComponentPacketWriter;
import dev.onyxstudios.cca.api.v3.component.sync.PlayerSyncPredicate;
import dev.onyxstudios.cca.internal.base.asm.CcaBootstrap;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Optional;
import net.minecraft.class_2658;
import net.minecraft.class_2960;
import net.minecraft.class_3222;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.Nullable;

/* JADX WARN: Classes with same name are omitted, all sources:
  base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-base-5.2.1.jar:dev/onyxstudios/cca/api/v3/component/ComponentKey.class
  base.apk:mchost-compat/stacc-153-original-field-annotation.jar:META-INF/jars/cardinal-components-base-5.2.1.jar:dev/onyxstudios/cca/api/v3/component/ComponentKey.class
 */
/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-base-5.2.1.jar:dev/onyxstudios/cca/api/v3/component/ComponentKey.class */
@ApiStatus.NonExtendable
public abstract class ComponentKey<C extends Component> {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private final class_2960 f19732id;
    private final Class<C> componentClass;
    static final /* synthetic */ boolean $assertionsDisabled;

    @Contract(pure = true)
    @ApiStatus.Internal
    @Nullable
    public abstract C getInternal(ComponentContainer componentContainer);

    static {
        $assertionsDisabled = !ComponentKey.class.desiredAssertionStatus();
    }

    public final class_2960 getId() {
        return this.f19732id;
    }

    public final Class<C> getComponentClass() {
        return this.componentClass;
    }

    @Contract(pure = true)
    @Nullable
    public C getNullable(Object obj) {
        return (C) getInternal(((ComponentProvider) obj).getComponentContainer());
    }

    public final C get(Object obj) {
        C c10 = (C) getInternal(((ComponentProvider) obj).getComponentContainer());
        if (!$assertionsDisabled && c10 != null && !getComponentClass().isInstance(c10)) {
            throw new AssertionError();
        }
        if (c10 == null) {
            try {
                throw new NoSuchElementException(obj + " provides no component of type " + getId());
            } catch (NullPointerException e10) {
                NoSuchElementException noSuchElementException = new NoSuchElementException(getId() + " not available");
                noSuchElementException.addSuppressed(e10);
                throw noSuchElementException;
            }
        }
        return c10;
    }

    public final Optional<C> maybeGet(@Nullable Object provider) {
        if (provider instanceof ComponentProvider) {
            ComponentProvider p10 = (ComponentProvider) provider;
            return Optional.ofNullable(getInternal(p10.getComponentContainer()));
        }
        return Optional.empty();
    }

    @Contract(pure = true)
    public boolean isProvidedBy(Object provider) {
        return getNullable(provider) != null;
    }

    public void sync(Object provider) {
        Component component = get(provider);
        if (component instanceof AutoSyncedComponent) {
            AutoSyncedComponent synced = (AutoSyncedComponent) component;
            sync(provider, synced, synced);
        }
    }

    public void sync(Object provider, ComponentPacketWriter packetWriter) {
        Component component = get(provider);
        if (component instanceof AutoSyncedComponent) {
            AutoSyncedComponent synced = (AutoSyncedComponent) component;
            sync(provider, packetWriter, synced);
        }
    }

    public void sync(Object provider, ComponentPacketWriter packetWriter, PlayerSyncPredicate predicate) {
        for (class_3222 player : ((ComponentProvider) provider).getRecipientsForComponentSync()) {
            syncWith(player, (ComponentProvider) provider, packetWriter, predicate);
        }
    }

    @ApiStatus.Experimental
    public void syncWith(class_3222 player, ComponentProvider provider) {
        Component component = get(provider);
        if (component instanceof AutoSyncedComponent) {
            AutoSyncedComponent synced = (AutoSyncedComponent) component;
            syncWith(player, provider, synced, synced);
        }
    }

    @ApiStatus.Experimental
    public void syncWith(class_3222 player, ComponentProvider provider, ComponentPacketWriter writer, PlayerSyncPredicate predicate) {
        class_2658 componentPacket;
        if (predicate.shouldSyncWith(player) && (componentPacket = provider.toComponentPacket(this, writer, player)) != null) {
            player.field_13987.method_14364(componentPacket);
        }
    }

    public final String toString() {
        return getClass().getSimpleName() + "[\"" + this.f19732id + "\"]";
    }

    @ApiStatus.Internal
    protected ComponentKey(class_2960 id2, Class<C> componentClass) {
        if (!CcaBootstrap.INSTANCE.isGenerated(getClass())) {
            throw new IllegalStateException();
        }
        this.componentClass = componentClass;
        this.f19732id = id2;
    }

    @ApiStatus.Internal
    public C getFromContainer(ComponentContainer container) {
        return (C) Objects.requireNonNull(getInternal(container));
    }
}
