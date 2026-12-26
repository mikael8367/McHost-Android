package dagger.hilt.android.internal.lifecycle;

import androidx.lifecycle.c1;
import d.o;
import dagger.hilt.EntryPoints;
import dagger.hilt.android.internal.builders.ViewModelComponentBuilder;
import dagger.hilt.internal.Preconditions;
import g4.m;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class DefaultViewModelFactories {

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public interface ActivityEntryPoint {
        InternalFactoryFactory getHiltInternalFactoryFactory();
    }

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public interface ActivityModule {
        Map<Class<?>, Boolean> viewModelKeys();
    }

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public interface FragmentEntryPoint {
        InternalFactoryFactory getHiltInternalFactoryFactory();
    }

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class InternalFactoryFactory {
        private final Map<Class<?>, Boolean> keySet;
        private final ViewModelComponentBuilder viewModelComponentBuilder;

        public InternalFactoryFactory(Map<Class<?>, Boolean> map, ViewModelComponentBuilder viewModelComponentBuilder) {
            this.keySet = map;
            this.viewModelComponentBuilder = viewModelComponentBuilder;
        }

        private c1 getHiltViewModelFactory(c1 c1Var) {
            return new HiltViewModelFactory(this.keySet, (c1) Preconditions.checkNotNull(c1Var), this.viewModelComponentBuilder);
        }

        public c1 fromActivity(o oVar, c1 c1Var) {
            return getHiltViewModelFactory(c1Var);
        }

        public c1 fromFragment(m mVar, c1 c1Var) {
            return getHiltViewModelFactory(c1Var);
        }
    }

    private DefaultViewModelFactories() {
    }

    public static c1 getActivityFactory(o oVar, c1 c1Var) {
        return ((ActivityEntryPoint) EntryPoints.get(oVar, ActivityEntryPoint.class)).getHiltInternalFactoryFactory().fromActivity(oVar, c1Var);
    }

    public static c1 getFragmentFactory(m mVar, c1 c1Var) {
        return ((FragmentEntryPoint) EntryPoints.get(mVar, FragmentEntryPoint.class)).getHiltInternalFactoryFactory().fromFragment(mVar, c1Var);
    }
}
