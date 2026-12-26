package v9;

import android.os.Bundle;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import kj.d;
import q.e;
import w8.z;
import x9.a2;
import x9.c4;
import x9.e4;
import x9.h1;
import x9.j1;
import x9.k2;
import x9.r2;
import x9.t0;
import x9.u2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j1 f34247a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k2 f34248b;

    public a(j1 j1Var) {
        z.h(j1Var);
        this.f34247a = j1Var;
        k2 k2Var = j1Var.I;
        j1.k(k2Var);
        this.f34248b = k2Var;
    }

    @Override // x9.l2
    public final void A(String str) {
        j1 j1Var = this.f34247a;
        x9.z zVar = j1Var.J;
        j1.g(zVar);
        j1Var.G.getClass();
        zVar.z(SystemClock.elapsedRealtime(), str);
    }

    @Override // x9.l2
    public final int O(String str) {
        k2 k2Var = this.f34248b;
        k2Var.getClass();
        z.e(str);
        ((j1) k2Var.f20791a).getClass();
        return 25;
    }

    @Override // x9.l2
    public final void a(Bundle bundle) {
        k2 k2Var = this.f34248b;
        ((j1) k2Var.f20791a).G.getClass();
        k2Var.M(bundle, System.currentTimeMillis());
    }

    @Override // x9.l2
    public final void b(String str, Bundle bundle, String str2) {
        k2 k2Var = this.f34247a.I;
        j1.k(k2Var);
        k2Var.N(str, bundle, str2);
    }

    @Override // x9.l2
    public final void c(String str) {
        j1 j1Var = this.f34247a;
        x9.z zVar = j1Var.J;
        j1.g(zVar);
        j1Var.G.getClass();
        zVar.y(SystemClock.elapsedRealtime(), str);
    }

    @Override // x9.l2
    public final List d(String str, String str2) {
        k2 k2Var = this.f34248b;
        j1 j1Var = (j1) k2Var.f20791a;
        h1 h1Var = j1Var.C;
        t0 t0Var = j1Var.f35599f;
        j1.l(h1Var);
        if (h1Var.E()) {
            j1.l(t0Var);
            t0Var.f35750f.e("Cannot get conditional user properties from analytics worker thread");
            return new ArrayList(0);
        }
        if (d.l()) {
            j1.l(t0Var);
            t0Var.f35750f.e("Cannot get conditional user properties from main thread");
            return new ArrayList(0);
        }
        AtomicReference atomicReference = new AtomicReference();
        h1 h1Var2 = j1Var.C;
        j1.l(h1Var2);
        h1Var2.J(atomicReference, 5000L, "get conditional user properties", new b8.c(k2Var, atomicReference, str, str2));
        List list = (List) atomicReference.get();
        if (list != null) {
            return e4.s0(list);
        }
        j1.l(t0Var);
        t0Var.f35750f.f(null, "Timed out waiting for get conditional user properties");
        return new ArrayList();
    }

    @Override // x9.l2
    public final void e(String str, Bundle bundle, String str2) {
        this.f34248b.B(str, bundle, str2);
    }

    @Override // x9.l2
    public final Map f(String str, String str2, boolean z2) {
        k2 k2Var = this.f34248b;
        j1 j1Var = (j1) k2Var.f20791a;
        h1 h1Var = j1Var.C;
        t0 t0Var = j1Var.f35599f;
        j1.l(h1Var);
        if (h1Var.E()) {
            j1.l(t0Var);
            t0Var.f35750f.e("Cannot get user properties from analytics worker thread");
            return Collections.EMPTY_MAP;
        }
        if (d.l()) {
            j1.l(t0Var);
            t0Var.f35750f.e("Cannot get user properties from main thread");
            return Collections.EMPTY_MAP;
        }
        AtomicReference atomicReference = new AtomicReference();
        h1 h1Var2 = j1Var.C;
        j1.l(h1Var2);
        h1Var2.J(atomicReference, 5000L, "get user properties", new a2(k2Var, atomicReference, str, str2, z2));
        List<c4> list = (List) atomicReference.get();
        if (list == null) {
            j1.l(t0Var);
            t0Var.f35750f.f(Boolean.valueOf(z2), "Timed out waiting for handle get user properties, includeInternal");
            return Collections.EMPTY_MAP;
        }
        e eVar = new e(list.size());
        for (c4 c4Var : list) {
            Object objE = c4Var.e();
            if (objE != null) {
                eVar.put(c4Var.f35415b, objE);
            }
        }
        return eVar;
    }

    @Override // x9.l2
    public final String zzh() {
        u2 u2Var = ((j1) this.f34248b.f20791a).H;
        j1.k(u2Var);
        r2 r2Var = u2Var.f35769c;
        if (r2Var != null) {
            return r2Var.f35719a;
        }
        return null;
    }

    @Override // x9.l2
    public final String zzi() {
        u2 u2Var = ((j1) this.f34248b.f20791a).H;
        j1.k(u2Var);
        r2 r2Var = u2Var.f35769c;
        if (r2Var != null) {
            return r2Var.f35720b;
        }
        return null;
    }

    @Override // x9.l2
    public final String zzj() {
        return (String) this.f34248b.C.get();
    }

    @Override // x9.l2
    public final String zzk() {
        return this.f34248b.O();
    }

    @Override // x9.l2
    public final long zzl() {
        e4 e4Var = this.f34247a.E;
        j1.j(e4Var);
        return e4Var.w0();
    }
}
