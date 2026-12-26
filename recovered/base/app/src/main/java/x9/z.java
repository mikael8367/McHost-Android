package x9;

import android.os.Bundle;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z extends c0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q.e f35862b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q.e f35863c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f35864d;

    public z(j1 j1Var) {
        super(j1Var);
        this.f35863c = new q.e(0);
        this.f35862b = new q.e(0);
    }

    public final void A(long j) {
        u2 u2Var = ((j1) this.f20791a).H;
        j1.k(u2Var);
        r2 r2VarB = u2Var.B(false);
        q.e eVar = this.f35862b;
        for (String str : (q.b) eVar.keySet()) {
            D(str, j - ((Long) eVar.get(str)).longValue(), r2VarB);
        }
        if (!eVar.isEmpty()) {
            B(j - this.f35864d, r2VarB);
        }
        E(j);
    }

    public final void B(long j, r2 r2Var) {
        j1 j1Var = (j1) this.f20791a;
        if (r2Var == null) {
            t0 t0Var = j1Var.f35599f;
            j1.l(t0Var);
            t0Var.J.e("Not logging ad exposure. No active activity");
        } else if (j < 1000) {
            t0 t0Var2 = j1Var.f35599f;
            j1.l(t0Var2);
            t0Var2.J.f(Long.valueOf(j), "Not logging ad exposure. Less than 1000 ms. exposure");
        } else {
            Bundle bundle = new Bundle();
            bundle.putLong("_xt", j);
            e4.u0(r2Var, bundle, true);
            k2 k2Var = j1Var.I;
            j1.k(k2Var);
            k2Var.F("am", bundle, "_xa");
        }
    }

    public final void D(String str, long j, r2 r2Var) {
        j1 j1Var = (j1) this.f20791a;
        if (r2Var == null) {
            t0 t0Var = j1Var.f35599f;
            j1.l(t0Var);
            t0Var.J.e("Not logging ad unit exposure. No active activity");
        } else {
            if (j < 1000) {
                t0 t0Var2 = j1Var.f35599f;
                j1.l(t0Var2);
                t0Var2.J.f(Long.valueOf(j), "Not logging ad unit exposure. Less than 1000 ms. exposure");
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("_ai", str);
            bundle.putLong("_xt", j);
            e4.u0(r2Var, bundle, true);
            k2 k2Var = j1Var.I;
            j1.k(k2Var);
            k2Var.F("am", bundle, "_xu");
        }
    }

    public final void E(long j) {
        q.e eVar = this.f35862b;
        Iterator it = ((q.b) eVar.keySet()).iterator();
        while (it.hasNext()) {
            eVar.put((String) it.next(), Long.valueOf(j));
        }
        if (eVar.isEmpty()) {
            return;
        }
        this.f35864d = j;
    }

    public final void y(long j, String str) {
        j1 j1Var = (j1) this.f20791a;
        if (str == null || str.length() == 0) {
            t0 t0Var = j1Var.f35599f;
            j1.l(t0Var);
            t0Var.f35750f.e("Ad unit id must be a non-empty string");
        } else {
            h1 h1Var = j1Var.C;
            j1.l(h1Var);
            h1Var.H(new a(this, str, j, 0));
        }
    }

    public final void z(long j, String str) {
        j1 j1Var = (j1) this.f20791a;
        if (str == null || str.length() == 0) {
            t0 t0Var = j1Var.f35599f;
            j1.l(t0Var);
            t0Var.f35750f.e("Ad unit id must be a non-empty string");
        } else {
            h1 h1Var = j1Var.C;
            j1.l(h1Var);
            h1Var.H(new a(this, str, j, 1));
        }
    }
}
