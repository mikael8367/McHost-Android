package com.google.android.gms.internal.ads;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ce0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final py0 f6858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicBoolean f6859b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f6860c = new AtomicBoolean(false);

    public ce0(py0 py0Var) {
        this.f6858a = py0Var;
    }

    public final void a(b1.p pVar) {
        this.f6860c.set(true);
        synchronized (pVar.f1847b) {
            try {
                if (((li) pVar.f1848c) == null) {
                    pVar.f1848c = new li();
                }
                li liVar = (li) pVar.f1848c;
                synchronized (liVar.f10230c) {
                    liVar.C.add(this);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        py0 py0Var = this.f6858a;
        py0Var.getClass();
        ug.e0.D(py0Var.f11782a, null, null, new gy0(py0Var, null, 3), 3);
    }

    public final void b() {
        if (this.f6859b.get()) {
            py0 py0Var = this.f6858a;
            py0Var.getClass();
            r41.n(py0Var.f11782a, py0Var.f11783b, new gy0(py0Var, null, 5));
        }
    }

    public final void c() {
        if (this.f6859b.get()) {
            py0 py0Var = this.f6858a;
            py0Var.getClass();
            r41.n(py0Var.f11782a, py0Var.f11783b, new gy0(py0Var, null, 0));
        }
    }

    public final void d() {
        if (this.f6859b.getAndSet(false)) {
            py0 py0Var = this.f6858a;
            py0Var.getClass();
            r41.n(py0Var.f11782a, py0Var.f11783b, new gy0(py0Var, null, 4));
        }
    }
}
