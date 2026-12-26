package b6;

import java.util.HashMap;
import r5.v;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f2168e = v.g("WorkTimer");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n6.d f2169a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f2170b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f2171c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f2172d = new Object();

    public s(n6.d dVar) {
        this.f2169a = dVar;
    }

    public final void a(a6.j jVar) {
        synchronized (this.f2172d) {
            try {
                if (((r) this.f2170b.remove(jVar)) != null) {
                    v.e().a(f2168e, "Stopping timer for " + jVar);
                    this.f2171c.remove(jVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
