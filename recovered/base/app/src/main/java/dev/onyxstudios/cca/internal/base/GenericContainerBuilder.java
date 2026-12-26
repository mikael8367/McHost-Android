package dev.onyxstudios.cca.internal.base;

import com.google.common.base.Preconditions;
import dev.onyxstudios.cca.api.v3.component.Component;
import dev.onyxstudios.cca.api.v3.component.ComponentKey;
import dev.onyxstudios.cca.internal.base.asm.CcaAsmHelper;
import dev.onyxstudios.cca.internal.base.asm.StaticComponentLoadingException;
import dev.onyxstudios.cca.internal.base.asm.StaticComponentPluginBase;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Contract;

/* JADX WARN: Classes with same name are omitted, all sources:
  base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-base-5.2.1.jar:dev/onyxstudios/cca/internal/base/GenericContainerBuilder.class
  base.apk:mchost-compat/stacc-153-original-field-annotation.jar:META-INF/jars/cardinal-components-base-5.2.1.jar:dev/onyxstudios/cca/internal/base/GenericContainerBuilder.class
 */
/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-base-5.2.1.jar:dev/onyxstudios/cca/internal/base/GenericContainerBuilder.class */
public class GenericContainerBuilder<I, R> {
    private static final AtomicInteger nextId = new AtomicInteger();
    private boolean built;
    private String factoryNameSuffix;
    private final Map<ComponentKey<?>, QualifiedComponentFactory<I>> factories = new LinkedHashMap();
    private final List<Class<?>> argClasses;
    private final R emptyFactory;
    private final Class<? super I> componentFactoryClass;
    private final Class<? super R> containerFactoryType;

    public GenericContainerBuilder(Class<? super I> componentFactoryClass, Class<? super R> containerFactoryType, List<Class<?>> argClasses, R emptyFactory) {
        this.argClasses = argClasses;
        this.emptyFactory = emptyFactory;
        this.componentFactoryClass = componentFactoryClass;
        this.containerFactoryType = containerFactoryType;
    }

    @ApiStatus.Experimental
    public void checkDuplicate(ComponentKey<?> key, Function<I, String> msgFactory) {
        if (this.factories.containsKey(key)) {
            throw new StaticComponentLoadingException(msgFactory.apply(this.factories.get(key).factory()));
        }
    }

    public GenericContainerBuilder<I, R> factoryNameSuffix(String factoryNameSuffix) {
        Preconditions.checkState(this.factoryNameSuffix == null);
        this.factoryNameSuffix = factoryNameSuffix;
        return this;
    }

    @Contract(mutates = "this")
    public <C extends Component> GenericContainerBuilder<I, R> component(ComponentKey<? super C> key, Class<C> implClass, I factory, Set<ComponentKey<?>> dependencies) {
        addComponent(key, new QualifiedComponentFactory<>(factory, implClass, dependencies));
        return this;
    }

    protected <C extends Component> void addComponent(ComponentKey<? super C> key, QualifiedComponentFactory<I> value) {
        this.factories.put(key, value);
    }

    public R build() {
        if (this.built) {
            throw new IllegalStateException("Cannot build more than one container factory with the same builder");
        }
        try {
            this.built = true;
            if (this.factories.isEmpty()) {
                return this.emptyFactory;
            }
            String string = this.factoryNameSuffix != null ? this.factoryNameSuffix : Integer.toString(nextId.getAndIncrement());
            return (R) ComponentsInternals.createFactory(StaticComponentPluginBase.spinContainerFactory(string, this.containerFactoryType, CcaAsmHelper.spinComponentContainer(this.componentFactoryClass, this.factories, string), this.argClasses));
        } catch (IOException e10) {
            throw new UncheckedIOException(e10);
        }
    }
}
