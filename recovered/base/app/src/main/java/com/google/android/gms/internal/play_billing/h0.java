package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y0 f18003a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w0 f18004b;

    public h0(y0 y0Var, w0 w0Var) {
        this.f18003a = y0Var;
        this.f18004b = w0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f18003a.f18067a != this) {
            return;
        }
        w0 w0Var = this.f18004b;
        if (p0.C.D(this.f18003a, this, y0.h(w0Var))) {
            y0.j(this.f18003a);
        }
    }
}
