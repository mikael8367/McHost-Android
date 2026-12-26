package com.google.android.gms.internal.measurement;

import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class dg implements Runnable, Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kg f17130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f17131b = fb.e(Thread.currentThread());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f17132c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f17133d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f17134e;

    public dg(kg kgVar, boolean z2) {
        this.f17134e = false;
        this.f17130a = kgVar;
        this.f17134e = z2;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        kg kgVar = this.f17130a;
        try {
            this.f17130a = null;
            boolean z2 = this.f17133d;
            if (!z2) {
                if (this.f17132c) {
                    throw new IllegalStateException("Span was already closed!");
                }
                this.f17132c = true;
                if (this.f17131b && !z2) {
                    fb.e(Thread.currentThread());
                }
            }
            if (kgVar != null) {
                ((rf) kgVar).close();
            }
            if (this.f17134e) {
                wf.b(wf.c(), cg.C);
            }
        } catch (Throwable th2) {
            if (kgVar != null) {
                try {
                    ((rf) kgVar).close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    public final void k(pa.r rVar) {
        if (this.f17132c) {
            throw new IllegalStateException("Span was already closed. Did you attach it to a future after calling Tracer.endSpan()?");
        }
        if (this.f17133d) {
            throw new IllegalStateException("Signal is already attached to future");
        }
        this.f17133d = true;
        rVar.a(this, pa.d0.f29830a);
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z2;
        if (this.f17132c || !(z2 = this.f17133d)) {
            fb.g().post(sd.f17641c);
            return;
        }
        this.f17132c = true;
        if (!this.f17131b || z2) {
            return;
        }
        fb.e(Thread.currentThread());
    }
}
