package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m20 implements nt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e20 f10442a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final mt1 f10443b;

    public m20(e20 e20Var, mt1 mt1Var) {
        this.f10442a = e20Var;
        this.f10443b = mt1Var;
    }

    @Override // com.google.android.gms.internal.ads.rt1
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final y7 zzb() {
        Context contextA = this.f10442a.a();
        rs0 rs0Var = (rs0) this.f10443b.zzb();
        jy jyVar = ky.f9963a;
        nn1.c(jyVar);
        u7.k kVar = u7.k.C;
        xr xrVarB = kVar.f33323r.b(contextA, a8.a.e(), rs0Var);
        mr mrVar = bp1.f6648c;
        xrVarB.getClass();
        return new y7(contextA, kVar.f33323r.b(contextA, a8.a.e(), rs0Var).a("google.afma.sdkConstants.getSdkConstants", mrVar, mrVar), a8.a.e(), jyVar);
    }
}
