package za;

import com.google.firebase.auth.FirebaseAuth;
import com.unity3d.ads.BuildConfig;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class x implements ab.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ra.e f37115a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final bc.b f37116b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final bc.b f37117c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Executor f37118d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Executor f37119e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Executor f37120f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ScheduledExecutorService f37121g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Executor f37122h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ConcurrentHashMap f37123i = new ConcurrentHashMap();

    public x(ra.e eVar, bc.b bVar, bc.b bVar2, Executor executor, Executor executor2, Executor executor3, ScheduledExecutorService scheduledExecutorService, Executor executor4) {
        this.f37115a = eVar;
        this.f37116b = bVar;
        this.f37117c = bVar2;
        this.f37118d = executor;
        this.f37119e = executor2;
        this.f37120f = executor3;
        this.f37121g = scheduledExecutorService;
        this.f37122h = executor4;
    }

    public final synchronized FirebaseAuth a() {
        if (this.f37123i.containsKey(BuildConfig.FLAVOR)) {
            FirebaseAuth firebaseAuth = (FirebaseAuth) this.f37123i.get(BuildConfig.FLAVOR);
            if (firebaseAuth != null) {
                return firebaseAuth;
            }
            this.f37123i.remove(BuildConfig.FLAVOR);
        }
        if (!this.f37123i.isEmpty()) {
            throw new IllegalStateException("FirebaseAuth instance has already been instantiated with different configuration.");
        }
        ab.c cVar = new ab.c(this.f37115a, this.f37116b, this.f37119e, this.f37120f, this.f37121g, this.f37122h);
        this.f37123i.put(BuildConfig.FLAVOR, cVar);
        return cVar;
    }
}
