package com.google.android.gms.internal.ads;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k50 implements b80, ei, x80 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final hq0 f9686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s70 f9687b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f80 f9688c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final l80 f9691f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f9689d = new AtomicBoolean();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f9690e = new AtomicBoolean();
    public final AtomicBoolean C = new AtomicBoolean();

    public k50(hq0 hq0Var, s70 s70Var, f80 f80Var, l80 l80Var) {
        this.f9686a = hq0Var;
        this.f9687b = s70Var;
        this.f9688c = f80Var;
        this.f9691f = l80Var;
    }

    @Override // com.google.android.gms.internal.ads.ei
    public final void s(di diVar) {
        int i4 = this.f9686a.f8737e;
        if (i4 == 1) {
            if (diVar.j && this.f9689d.compareAndSet(false, true)) {
                this.f9687b.c();
            }
        } else if (i4 == 4 && diVar.j && this.C.compareAndSet(false, true)) {
            this.f9691f.c();
        }
        if (diVar.j && this.f9690e.compareAndSet(false, true)) {
            f80 f80Var = this.f9688c;
            synchronized (f80Var) {
                f80Var.v1(x70.D);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.x80
    public final void w() {
        if (this.f9686a.f8737e == 4 && this.f9689d.compareAndSet(false, true)) {
            this.f9687b.c();
        }
    }

    @Override // com.google.android.gms.internal.ads.b80
    public final synchronized void zzg() {
        int i4 = this.f9686a.f8737e;
        if (i4 == 1 || i4 == 4 || i4 == 3) {
            return;
        }
        if (this.f9689d.compareAndSet(false, true)) {
            this.f9687b.c();
        }
    }

    @Override // com.google.android.gms.internal.ads.x80
    public final void k() {
    }
}
