package df;

import android.app.Service;
import cf.kj;
import cf.p4;
import cf.qk;
import cf.wa;
import com.mcdroid.service.ServerService;
import dagger.hilt.android.internal.managers.ServiceComponentManager;
import dagger.hilt.internal.GeneratedComponentManagerHolder;
import dagger.hilt.internal.UnsafeCasts;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class z extends Service implements GeneratedComponentManagerHolder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile ServiceComponentManager f20297a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f20298b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f20299c = false;

    @Override // dagger.hilt.internal.GeneratedComponentManagerHolder
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final ServiceComponentManager componentManager() {
        if (this.f20297a == null) {
            synchronized (this.f20298b) {
                try {
                    if (this.f20297a == null) {
                        this.f20297a = new ServiceComponentManager(this);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.f20297a;
    }

    @Override // dagger.hilt.internal.GeneratedComponentManager
    public final Object generatedComponent() {
        return componentManager().generatedComponent();
    }

    @Override // android.app.Service
    public void onCreate() {
        if (!this.f20299c) {
            this.f20299c = true;
            m3 m3Var = (m3) generatedComponent();
            ServerService serverService = (ServerService) UnsafeCasts.unsafeCast(this);
            ue.f fVar = ((ue.d) m3Var).f33437a;
            serverService.I = (p4) fVar.f33461r.get();
            serverService.J = (kj) fVar.f33458o.get();
            serverService.K = (qk) fVar.A.get();
            serverService.L = (bf.c2) fVar.f33463t.get();
            serverService.M = (bf.s3) fVar.f33462s.get();
            serverService.N = (af.x) fVar.f33465v.get();
            serverService.O = (l4) fVar.f33466w.get();
            serverService.P = (ve.d0) fVar.f33460q.get();
            serverService.f18787i0 = (wa) fVar.f33467x.get();
        }
        super.onCreate();
    }
}
