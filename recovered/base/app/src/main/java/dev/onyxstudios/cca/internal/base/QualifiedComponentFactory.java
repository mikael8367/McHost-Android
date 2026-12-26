package dev.onyxstudios.cca.internal.base;

import com.google.common.collect.Lists;
import dev.onyxstudios.cca.api.v3.component.Component;
import dev.onyxstudios.cca.api.v3.component.ComponentKey;
import dev.onyxstudios.cca.internal.base.asm.StaticComponentLoadingException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

/* JADX WARN: Classes with same name are omitted, all sources:
  base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-base-5.2.1.jar:dev/onyxstudios/cca/internal/base/QualifiedComponentFactory.class
  base.apk:mchost-compat/stacc-153-original-field-annotation.jar:META-INF/jars/cardinal-components-base-5.2.1.jar:dev/onyxstudios/cca/internal/base/QualifiedComponentFactory.class
 */
/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-base-5.2.1.jar:dev/onyxstudios/cca/internal/base/QualifiedComponentFactory.class */
public final class QualifiedComponentFactory<I> {
    private static final boolean DEV = Boolean.getBoolean("fabric.development");
    private final I factory;
    private final Class<? extends Component> impl;
    private final Set<ComponentKey<?>> dependencies;
    private SortingState sortingState = SortingState.UNSORTED;

    /* JADX WARN: Classes with same name are omitted, all sources:
      base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-base-5.2.1.jar:dev/onyxstudios/cca/internal/base/QualifiedComponentFactory$SortingState.class
      base.apk:mchost-compat/stacc-153-original-field-annotation.jar:META-INF/jars/cardinal-components-base-5.2.1.jar:dev/onyxstudios/cca/internal/base/QualifiedComponentFactory$SortingState.class
     */
    /* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-base-5.2.1.jar:dev/onyxstudios/cca/internal/base/QualifiedComponentFactory$SortingState.class */
    enum SortingState {
        UNSORTED,
        SORTING,
        SORTED
    }

    public QualifiedComponentFactory(I factory, Class<? extends Component> impl, Set<ComponentKey<?>> dependencies) {
        this.factory = factory;
        this.impl = impl;
        this.dependencies = dependencies;
    }

    public static <I> void checkNoDependencyCycles(Map<ComponentKey<?>, QualifiedComponentFactory<I>> factories) {
        if (DEV) {
            sort(factories);
        }
    }

    public static <I> Map<ComponentKey<?>, QualifiedComponentFactory<I>> sort(Map<ComponentKey<?>, QualifiedComponentFactory<I>> factories) {
        factories.values().forEach(f10 -> {
            f10.sortingState = SortingState.UNSORTED;
        });
        List<Map.Entry<ComponentKey<?>, QualifiedComponentFactory<I>>> in = Lists.reverse(new ArrayList(factories.entrySet()));
        Deque<Map.Entry<ComponentKey<?>, QualifiedComponentFactory<I>>> out = new ArrayDeque<>();
        while (!in.isEmpty()) {
            visitComponentNode(in, in.get(0), out);
        }
        return (Map) out.stream().collect(Collectors.toMap((v0) -> {
            return v0.getKey();
        }, (v0) -> {
            return v0.getValue();
        }, (c10, c11) -> {
            return c10;
        }, LinkedHashMap::new));
    }

    public static <I> void checkDependenciesSatisfied(Map<ComponentKey<?>, QualifiedComponentFactory<I>> factories) {
        RuntimeException ex = null;
        for (Map.Entry<ComponentKey<?>, QualifiedComponentFactory<I>> checked : factories.entrySet()) {
            for (ComponentKey<?> dependency : checked.getValue().dependencies()) {
                if (!factories.containsKey(dependency)) {
                    RuntimeException ex1 = new StaticComponentLoadingException("Unsatisfied dependency for " + checked.getKey() + ": " + dependency);
                    if (ex == null) {
                        ex = ex1;
                    } else {
                        ex.addSuppressed(ex1);
                    }
                }
            }
        }
        if (ex != null) {
            throw ex;
        }
    }

    private static <I> void visitComponentNode(List<Map.Entry<ComponentKey<?>, QualifiedComponentFactory<I>>> factories, Map.Entry<ComponentKey<?>, QualifiedComponentFactory<I>> node, Deque<Map.Entry<ComponentKey<?>, QualifiedComponentFactory<I>>> out) {
        switch (((QualifiedComponentFactory) node.getValue()).sortingState) {
            case SORTED:
            default:
                return;
            case SORTING:
                throw new StaticComponentLoadingException("Circular dependency detected: " + node.getKey());
            case UNSORTED:
                ((QualifiedComponentFactory) node.getValue()).sortingState = SortingState.SORTING;
                try {
                    for (Map.Entry<ComponentKey<?>, QualifiedComponentFactory<I>> dependant : factories.stream().filter(entry -> {
                        return ((QualifiedComponentFactory) entry.getValue()).dependencies().contains(node.getKey());
                    }).toList()) {
                        visitComponentNode(factories, dependant, out);
                    }
                    factories.remove(node);
                    ((QualifiedComponentFactory) node.getValue()).sortingState = SortingState.SORTED;
                    out.addFirst(node);
                    return;
                } catch (StaticComponentLoadingException e10) {
                    throw new StaticComponentLoadingException(e10.getMessage() + " <- " + node.getKey());
                }
        }
    }

    public I factory() {
        return this.factory;
    }

    public Class<? extends Component> impl() {
        return this.impl;
    }

    public Set<ComponentKey<?>> dependencies() {
        return this.dependencies;
    }

    public String toString() {
        return "QualifiedComponentFactory[factory=" + this.factory + ", impl=" + this.impl + ", dependencies=" + this.dependencies + "]";
    }
}
