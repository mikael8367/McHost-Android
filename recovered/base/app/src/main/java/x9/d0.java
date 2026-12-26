package x9;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Object f35423f = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f35424a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w f35425b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f35426c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f35427d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile Object f35428e = null;

    public /* synthetic */ d0(String str, Object obj, w wVar) {
        this.f35424a = str;
        this.f35426c = obj;
        this.f35425b = wVar;
    }

    public final Object a(Object obj) {
        synchronized (this.f35427d) {
        }
        if (obj != null) {
            return obj;
        }
        if (w1.f35802n == null) {
            return this.f35426c;
        }
        synchronized (f35423f) {
            try {
                if (kj.d.l()) {
                    return this.f35428e == null ? this.f35426c : this.f35428e;
                }
                try {
                    for (d0 d0Var : e0.f35449a) {
                        if (kj.d.l()) {
                            throw new IllegalStateException("Refreshing flag cache must be done on a worker thread.");
                        }
                        Object objZza = null;
                        try {
                            w wVar = d0Var.f35425b;
                            if (wVar != null) {
                                objZza = wVar.zza();
                            }
                        } catch (IllegalStateException unused) {
                        }
                        synchronized (f35423f) {
                            d0Var.f35428e = objZza;
                        }
                    }
                } catch (SecurityException unused2) {
                }
                w wVar2 = this.f35425b;
                if (wVar2 != null) {
                    try {
                        return wVar2.zza();
                    } catch (IllegalStateException | SecurityException unused3) {
                    }
                }
                return this.f35426c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
