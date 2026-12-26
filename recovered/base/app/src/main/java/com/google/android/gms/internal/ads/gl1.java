package com.google.android.gms.internal.ads;

import java.security.spec.ECPoint;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class gl1 extends gm1 {
    public final el1 N;
    public final ECPoint O;
    public final pn1 P;
    public final Integer Q;

    public gl1(el1 el1Var, ECPoint eCPoint, pn1 pn1Var, Integer num) {
        this.N = el1Var;
        this.O = eCPoint;
        this.P = pn1Var;
        this.Q = num;
    }

    @Override // com.google.android.gms.internal.ads.gm1
    public final pn1 H() {
        return this.P;
    }

    @Override // com.google.android.gms.internal.ads.tt
    public final /* synthetic */ ub1 h() {
        return this.N;
    }

    @Override // com.google.android.gms.internal.ads.tt
    public final Integer r() {
        return this.Q;
    }
}
