package com.google.android.gms.internal.ads;

import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class fr implements br, rr {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public u00 f8076a;

    public static final void h(Runnable runnable) {
        a8.f fVar = v7.p.f34156g.f34157a;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            z7.z.k("runOnUiThread > the UI thread is the main thread, the runnable will be run now");
            runnable.run();
        } else {
            z7.z.k("runOnUiThread > the UI thread is not the main thread, the runnable will be added to the message queue");
            if (z7.d0.f36977l.post(runnable)) {
                return;
            }
            a8.m.f("runOnUiThread > the runnable could not be placed to the message queue");
        }
    }

    @Override // com.google.android.gms.internal.ads.rr
    public final void f(String str, tp tpVar) {
        u00 u00Var = this.f8076a;
        if (u00Var != null) {
            u00Var.M0(str, new wy0(tpVar, 9));
        }
    }

    @Override // com.google.android.gms.internal.ads.rr
    public final void g(String str, tp tpVar) {
        u00 u00Var = this.f8076a;
        if (u00Var != null) {
            u00Var.C0(str, new cr(this, tpVar));
        }
    }

    @Override // com.google.android.gms.internal.ads.br, com.google.android.gms.internal.ads.gr
    public final void zza(String str) {
        z7.z.k("invokeJavascript on adWebView from js");
        h(new er(this, str, 1));
    }
}
