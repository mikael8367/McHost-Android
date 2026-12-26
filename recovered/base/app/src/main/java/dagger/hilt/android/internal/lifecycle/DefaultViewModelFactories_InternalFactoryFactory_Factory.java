package dagger.hilt.android.internal.lifecycle;

import dagger.hilt.android.internal.builders.ViewModelComponentBuilder;
import java.util.Map;
import sf.c;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class DefaultViewModelFactories_InternalFactoryFactory_Factory implements c {
    private final c keySetProvider;
    private final c viewModelComponentBuilderProvider;

    private DefaultViewModelFactories_InternalFactoryFactory_Factory(c cVar, c cVar2) {
        this.keySetProvider = cVar;
        this.viewModelComponentBuilderProvider = cVar2;
    }

    public static DefaultViewModelFactories_InternalFactoryFactory_Factory create(c cVar, c cVar2) {
        return new DefaultViewModelFactories_InternalFactoryFactory_Factory(cVar, cVar2);
    }

    public static DefaultViewModelFactories.InternalFactoryFactory newInstance(Map<Class<?>, Boolean> map, ViewModelComponentBuilder viewModelComponentBuilder) {
        return new DefaultViewModelFactories.InternalFactoryFactory(map, viewModelComponentBuilder);
    }

    @Override // uf.a
    public DefaultViewModelFactories.InternalFactoryFactory get() {
        return newInstance((Map) this.keySetProvider.get(), (ViewModelComponentBuilder) this.viewModelComponentBuilderProvider.get());
    }
}
