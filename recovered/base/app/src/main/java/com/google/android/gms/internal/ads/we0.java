package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class we0 implements nt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14183a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final rt1 f14184b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final st1 f14185c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final mt1 f14186d;

    public we0(mt1 mt1Var, st1 st1Var, mt1 mt1Var2) {
        this.f14186d = mt1Var;
        this.f14185c = st1Var;
        this.f14184b = mt1Var2;
    }

    public hx a() {
        Context contextA = ((e20) this.f14184b).a();
        jy jyVar = ky.f9963a;
        nn1.c(jyVar);
        return new hx(contextA, jyVar, this.f14185c.zzb(), (qs0) this.f14186d.zzb());
    }

    @Override // com.google.android.gms.internal.ads.rt1
    public final /* bridge */ /* synthetic */ Object zzb() {
        switch (this.f14183a) {
            case 0:
                return new ue0((qe0) this.f14186d.zzb(), this.f14185c.zzb(), (b9.a) this.f14184b.zzb());
            default:
                return a();
        }
    }

    public we0(rt1 rt1Var, st1 st1Var, mt1 mt1Var) {
        this.f14184b = rt1Var;
        this.f14185c = st1Var;
        this.f14186d = mt1Var;
    }
}
