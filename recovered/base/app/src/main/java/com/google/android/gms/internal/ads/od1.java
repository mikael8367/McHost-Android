package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class od1 extends fc1 {
    public final qd1 N;
    public final ps0 O;
    public final pn1 P;
    public final Integer Q;

    public od1(qd1 qd1Var, ps0 ps0Var, pn1 pn1Var, Integer num) {
        this.N = qd1Var;
        this.O = ps0Var;
        this.P = pn1Var;
        this.Q = num;
    }

    public static od1 I(vb1 vb1Var, ps0 ps0Var, Integer num) throws GeneralSecurityException {
        pn1 pn1VarB;
        String str = vb1Var.f13864b;
        pn1 pn1Var = (pn1) ps0Var.f11737b;
        vb1 vb1Var2 = vb1.f13856o;
        if (vb1Var != vb1Var2 && num == null) {
            throw new GeneralSecurityException(a4.a.j(new StringBuilder(str.length() + 62), "For given Variant ", str, " the value of idRequirement must be non-null"));
        }
        if (vb1Var == vb1Var2 && num != null) {
            throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
        }
        if (pn1Var.f11716a.length != 32) {
            int length = pn1Var.f11716a.length;
            throw new GeneralSecurityException(s.f0.m(length, "XChaCha20Poly1305 key must be constructed with key of length 32 bytes, not ", new StringBuilder(String.valueOf(length).length() + 75)));
        }
        qd1 qd1Var = new qd1(vb1Var);
        if (vb1Var == vb1Var2) {
            pn1VarB = of1.f11308a;
        } else if (vb1Var == vb1.f13855n) {
            pn1VarB = of1.a(num.intValue());
        } else {
            if (vb1Var != vb1.f13854m) {
                throw new IllegalStateException("Unknown Variant: ".concat(str));
            }
            pn1VarB = of1.b(num.intValue());
        }
        return new od1(qd1Var, ps0Var, pn1VarB, num);
    }

    @Override // com.google.android.gms.internal.ads.fc1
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
