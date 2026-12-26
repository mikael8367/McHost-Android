package com.google.android.gms.internal.ads;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class da0 implements y7.k, v7.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ce0 f7224a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final jq0 f7225b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f7226c = new AtomicBoolean(false);

    public da0(ce0 ce0Var, jq0 jq0Var) {
        this.f7224a = ce0Var;
        this.f7225b = jq0Var;
    }

    public final void b() {
        if (this.f7226c.getAndSet(true)) {
            return;
        }
        ce0 ce0Var = this.f7224a;
        if (ce0Var.f6859b.getAndSet(false)) {
            py0 py0Var = ce0Var.f6858a;
            py0Var.getClass();
            r41.n(py0Var.f11782a, py0Var.f11783b, new gy0(py0Var, null, 2));
        }
    }

    @Override // y7.k
    public final void i0() {
        b();
    }

    @Override // y7.k
    public final void t2(int i4) {
        b();
    }

    @Override // v7.a
    public final void u() {
        ce0 ce0Var = this.f7224a;
        if (ce0Var.f6859b.get()) {
            py0 py0Var = ce0Var.f6858a;
            py0Var.getClass();
            r41.n(py0Var.f11782a, py0Var.f11783b, new gy0(py0Var, null, 1));
        }
    }

    @Override // y7.k
    public final void zzh() {
        String gwsQueryId = this.f7225b.f9467b;
        boolean zN = tt.n(gwsQueryId);
        ce0 ce0Var = this.f7224a;
        if (zN) {
            ce0Var.getClass();
            return;
        }
        if (!ce0Var.f6860c.get() || ce0Var.f6859b.getAndSet(true)) {
            return;
        }
        py0 py0Var = ce0Var.f6858a;
        py0Var.getClass();
        kotlin.jvm.internal.m.f(gwsQueryId, "gwsQueryId");
        r41.n(py0Var.f11782a, py0Var.f11783b, new a0.k(py0Var, gwsQueryId, null, 20));
    }

    @Override // y7.k
    public final void J0() {
    }

    @Override // y7.k
    public final void M1() {
    }

    @Override // y7.k
    public final void O3() {
    }

    @Override // y7.k
    public final void Z() {
    }

    @Override // y7.k
    public final void g1() {
    }

    @Override // y7.k
    public final void m0() {
    }

    @Override // y7.k
    public final void u0() {
    }

    @Override // y7.k
    public final void z1() {
    }
}
