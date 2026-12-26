package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class yg1 extends tt {
    public final zg1 N;
    public final ps0 O;

    public yg1(zg1 zg1Var, ps0 ps0Var) {
        this.N = zg1Var;
        this.O = ps0Var;
    }

    public static yg1 H(zg1 zg1Var, ps0 ps0Var) throws GeneralSecurityException {
        if (zg1Var.f15676a == ((pn1) ps0Var.f11737b).f11716a.length) {
            return new yg1(zg1Var, ps0Var);
        }
        throw new GeneralSecurityException("Key size mismatch");
    }

    @Override // com.google.android.gms.internal.ads.tt
    public final /* synthetic */ ub1 h() {
        return this.N;
    }

    @Override // com.google.android.gms.internal.ads.tt
    public final Integer r() {
        return null;
    }
}
