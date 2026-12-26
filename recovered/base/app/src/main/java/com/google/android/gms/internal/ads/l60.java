package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l60 implements nt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10045a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e20 f10046b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k20 f10047c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final mt1 f10048d;

    public l60(e20 e20Var, k20 k20Var, mt1 mt1Var) {
        this.f10046b = e20Var;
        this.f10047c = k20Var;
        this.f10048d = mt1Var;
    }

    @Override // com.google.android.gms.internal.ads.rt1
    public final Object zzb() {
        switch (this.f10045a) {
            case 0:
                Context contextA = this.f10046b.a();
                rs0 rs0Var = (rs0) this.f10048d.zzb();
                a8.a aVarA = this.f10047c.a();
                jy jyVar = ky.f9963a;
                nn1.c(jyVar);
                return new k60(contextA, rs0Var, aVarA, jyVar);
            default:
                xr xrVarL = new hx(7).l(this.f10046b.a(), this.f10047c.a(), (rs0) this.f10048d.zzb());
                nn1.c(xrVarL);
                return xrVarL;
        }
    }

    public l60(e20 e20Var, mt1 mt1Var, k20 k20Var) {
        this.f10046b = e20Var;
        this.f10048d = mt1Var;
        this.f10047c = k20Var;
    }
}
