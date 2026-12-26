package dagger.hilt.android.internal.managers;

import androidx.lifecycle.q0;
import cf.j3;
import sf.c;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class ActivitySavedStateHandleModule_ProvideSavedStateHandleFactory implements c {
    private final c savedStateHandleHolderProvider;

    private ActivitySavedStateHandleModule_ProvideSavedStateHandleFactory(c cVar) {
        this.savedStateHandleHolderProvider = cVar;
    }

    public static ActivitySavedStateHandleModule_ProvideSavedStateHandleFactory create(c cVar) {
        return new ActivitySavedStateHandleModule_ProvideSavedStateHandleFactory(cVar);
    }

    public static q0 provideSavedStateHandle(SavedStateHandleHolder savedStateHandleHolder) {
        q0 q0VarProvideSavedStateHandle = ActivitySavedStateHandleModule.provideSavedStateHandle(savedStateHandleHolder);
        j3.e(q0VarProvideSavedStateHandle);
        return q0VarProvideSavedStateHandle;
    }

    @Override // uf.a
    public q0 get() {
        return provideSavedStateHandle((SavedStateHandleHolder) this.savedStateHandleHolderProvider.get());
    }
}
