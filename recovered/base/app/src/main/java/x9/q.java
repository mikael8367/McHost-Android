package x9;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f35688a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f35689b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f35690c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f35691d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f35692e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f35693f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final t f35694g;

    public q(j1 j1Var, String str, String str2, String str3, long j, long j10, long j11, Bundle bundle) {
        t tVar;
        w8.z.e(str2);
        w8.z.e(str3);
        this.f35688a = str2;
        this.f35689b = str3;
        this.f35690c = true == TextUtils.isEmpty(str) ? null : str;
        this.f35691d = j;
        this.f35692e = j10;
        this.f35693f = j11;
        if (j11 != 0 && j11 > j) {
            t0 t0Var = j1Var.f35599f;
            j1.l(t0Var);
            t0Var.E.f(t0.G(str2), "Event created with reverse previous/current timestamps. appId");
        }
        if (bundle == null || bundle.isEmpty()) {
            tVar = new t(new Bundle());
        } else {
            Bundle bundle2 = new Bundle(bundle);
            Iterator<String> it = bundle2.keySet().iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (next == null) {
                    t0 t0Var2 = j1Var.f35599f;
                    j1.l(t0Var2);
                    t0Var2.f35750f.e("Param name can't be null");
                    it.remove();
                } else {
                    e4 e4Var = j1Var.E;
                    j1.j(e4Var);
                    Object objH = e4Var.H(bundle2.get(next), next);
                    if (objH == null) {
                        t0 t0Var3 = j1Var.f35599f;
                        j1.l(t0Var3);
                        t0Var3.E.f(j1Var.F.b(next), "Param value can't be null");
                        it.remove();
                    } else {
                        e4 e4Var2 = j1Var.E;
                        j1.j(e4Var2);
                        e4Var2.Q(bundle2, next, objH);
                    }
                }
            }
            tVar = new t(bundle2);
        }
        this.f35694g = tVar;
    }

    public final q a(j1 j1Var, long j) {
        return new q(j1Var, this.f35690c, this.f35688a, this.f35689b, this.f35691d, this.f35692e, j, this.f35694g);
    }

    public final String toString() {
        String string = this.f35694g.toString();
        String str = this.f35688a;
        int length = String.valueOf(str).length();
        String str2 = this.f35689b;
        StringBuilder sb2 = new StringBuilder(a4.a.b(length, 22, String.valueOf(str2).length(), 10, string.length()) + 1);
        a4.a.u(sb2, "Event{appId='", str, "', name='", str2);
        return a4.a.j(sb2, "', params=", string, "}");
    }

    public q(j1 j1Var, String str, String str2, String str3, long j, long j10, long j11, t tVar) {
        w8.z.e(str2);
        w8.z.e(str3);
        w8.z.h(tVar);
        this.f35688a = str2;
        this.f35689b = str3;
        this.f35690c = true == TextUtils.isEmpty(str) ? null : str;
        this.f35691d = j;
        this.f35692e = j10;
        this.f35693f = j11;
        if (j11 != 0 && j11 > j) {
            t0 t0Var = j1Var.f35599f;
            j1.l(t0Var);
            t0Var.E.g("Event created with reverse previous/current timestamps. appId, name", t0.G(str2), t0.G(str3));
        }
        this.f35694g = tVar;
    }
}
