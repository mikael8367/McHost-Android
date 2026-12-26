package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.SystemClock;
import android.view.Surface;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class w0 implements x1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ z0 f14023b;

    public w0(z0 z0Var) {
        this.f14023b = z0Var;
    }

    @Override // com.google.android.gms.internal.ads.x1
    public final void zza() {
        xu1 xu1Var = this.f14023b.f15448e0;
        if (xu1Var != null) {
            xu1Var.a();
        }
    }

    @Override // com.google.android.gms.internal.ads.x1
    public final void zzb() {
        z0 z0Var = this.f14023b;
        Surface surface = z0Var.f15494q1;
        if (surface != null) {
            zu zuVar = z0Var.Y0;
            Handler handler = (Handler) zuVar.f15778a;
            if (handler != null) {
                handler.post(new u1(zuVar, surface, SystemClock.elapsedRealtime()));
            }
            z0Var.f15497t1 = true;
        }
    }

    @Override // com.google.android.gms.internal.ads.x1
    public final void zzc() {
        z0 z0Var = this.f14023b;
        if (z0Var.f15494q1 != null) {
            z0Var.u0(0, 1);
        }
    }
}
