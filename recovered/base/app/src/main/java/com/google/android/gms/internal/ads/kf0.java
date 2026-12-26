package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class kf0 implements gf0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f9814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ul0 f9815b;

    public kf0(long j, Context context, wy0 wy0Var, q20 q20Var, String str) {
        this.f9814a = j;
        q20 q20Var2 = q20Var.f11837b;
        v7.e3 e3Var = new v7.e3();
        str.getClass();
        ul0 ul0Var = (ul0) ((mt1) new wy0(q20Var2, context, str, e3Var).f14356b).zzb();
        this.f9815b = ul0Var;
        ul0Var.b4(new jf0(this, wy0Var));
    }

    @Override // com.google.android.gms.internal.ads.gf0
    public final void a(v7.b3 b3Var) {
        this.f9815b.P1(b3Var);
    }

    @Override // com.google.android.gms.internal.ads.gf0
    public final void zzb() {
        this.f9815b.h0(new e9.b(null));
    }

    @Override // com.google.android.gms.internal.ads.gf0
    public final void zzc() {
        this.f9815b.h();
    }
}
