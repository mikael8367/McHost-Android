package nc;

import af.y2;
import cf.j3;
import com.google.firebase.perf.config.RemoteConfigManager;
import com.google.firebase.perf.session.SessionManager;
import dagger.hilt.android.internal.managers.ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory;
import sf.c;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28450a;

    public /* synthetic */ a() {
        this.f28450a = 3;
    }

    @Override // uf.a
    public final Object get() {
        switch (this.f28450a) {
            case 0:
                mc.a aVarE = mc.a.e();
                j3.e(aVarE);
                return aVarE;
            case 1:
                RemoteConfigManager remoteConfigManager = RemoteConfigManager.getInstance();
                j3.e(remoteConfigManager);
                return remoteConfigManager;
            case 2:
                SessionManager sessionManager = SessionManager.getInstance();
                j3.e(sessionManager);
                return sessionManager;
            default:
                return ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory.provideActivityRetainedLifecycle();
        }
    }

    public /* synthetic */ a(y2 y2Var, int i4) {
        this.f28450a = i4;
    }
}
