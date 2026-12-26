package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class hs0 implements l90, r70, n90 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final qs0 f8788a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ms0 f8789b;

    public hs0(Context context, qs0 qs0Var) {
        this.f8788a = qs0Var;
        this.f8789b = ms0.c(context, 13);
    }

    @Override // com.google.android.gms.internal.ads.n90
    public final void c() {
        if (((Boolean) xm.f14594d.o()).booleanValue()) {
            ms0 ms0Var = this.f8789b;
            ms0Var.a(true);
            this.f8788a.a(ms0Var);
        }
    }

    @Override // com.google.android.gms.internal.ads.r70
    public final void e(v7.z1 z1Var) {
        if (((Boolean) xm.f14594d.o()).booleanValue()) {
            String string = z1Var.e().toString();
            ms0 ms0Var = this.f8789b;
            ms0Var.m(string);
            ms0Var.a(false);
            this.f8788a.a(ms0Var);
        }
    }

    @Override // com.google.android.gms.internal.ads.l90
    public final void zzh() {
        if (((Boolean) xm.f14594d.o()).booleanValue()) {
            this.f8789b.zza();
        }
    }

    @Override // com.google.android.gms.internal.ads.n90
    public final void h() {
    }

    @Override // com.google.android.gms.internal.ads.l90
    public final void zzg() {
    }
}
