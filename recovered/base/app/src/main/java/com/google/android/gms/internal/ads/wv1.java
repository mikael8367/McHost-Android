package com.google.android.gms.internal.ads;

import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class wv1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final vv1 f14332a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final uv1 f14333b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f14334c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f14335d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Looper f14336e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f14337f;

    public wv1(uv1 uv1Var, vv1 vv1Var, Looper looper) {
        this.f14333b = uv1Var;
        this.f14332a = vv1Var;
        this.f14336e = looper;
    }

    public final void a() {
        iz.N(!this.f14337f);
        this.f14337f = true;
        dv1 dv1Var = (dv1) this.f14333b;
        if (!dv1Var.f7421e0 && dv1Var.E.getThread().isAlive()) {
            dv1Var.C.c(14, this).a();
        } else {
            yv0.A("ExoPlayerImplInternal", "Ignoring messages sent after release.");
            b(false);
        }
    }

    public final synchronized void b(boolean z2) {
        notifyAll();
    }
}
