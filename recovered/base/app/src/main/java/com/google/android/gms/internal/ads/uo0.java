package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class uo0 implements ho0 {
    @Override // com.google.android.gms.internal.ads.ho0
    public final ListenableFuture zza() {
        na1 na1Var = na1.f10830b;
        ((Boolean) v7.r.f34166e.f34169c.a(yl.f14914b7)).getClass();
        r71 r71VarO = v61.o(new ListenableFuture[]{na1Var, na1Var});
        to0 to0Var = new to0(na1Var);
        jy jyVar = ky.f9963a;
        ca1 ca1Var = new ca1(r71VarO, true, false);
        ca1Var.L = new ba1(ca1Var, to0Var, jyVar);
        ca1Var.w();
        return ca1Var;
    }

    @Override // com.google.android.gms.internal.ads.ho0
    public final int zzb() {
        return 47;
    }
}
