package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ll1 extends gm1 {
    public final il1 N;
    public final pn1 O;
    public final pn1 P;
    public final Integer Q;

    public ll1(il1 il1Var, pn1 pn1Var, pn1 pn1Var2, Integer num) {
        this.N = il1Var;
        this.O = pn1Var;
        this.P = pn1Var2;
        this.Q = num;
    }

    public static ll1 I(mc1 mc1Var, pn1 pn1Var, Integer num) throws GeneralSecurityException {
        pn1 pn1VarA;
        String str = mc1Var.f10574b;
        byte[] bArr = pn1Var.f11716a;
        il1 il1Var = new il1(mc1Var);
        mc1 mc1Var2 = mc1.P;
        if (!mc1Var.equals(mc1Var2) && num == null) {
            throw new GeneralSecurityException(a4.a.j(new StringBuilder(str.length() + 62), "For given Variant ", str, " the value of idRequirement must be non-null"));
        }
        if (mc1Var.equals(mc1Var2) && num != null) {
            throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
        }
        if (bArr.length != 32) {
            int length = bArr.length;
            throw new GeneralSecurityException(s.f0.m(length, "Ed25519 key must be constructed with key of length 32 bytes, not ", new StringBuilder(String.valueOf(length).length() + 65)));
        }
        if (mc1Var == mc1Var2) {
            pn1VarA = of1.f11308a;
        } else if (mc1Var == mc1.N || mc1Var == mc1.O) {
            pn1VarA = of1.a(num.intValue());
        } else {
            if (mc1Var != mc1.M) {
                throw new IllegalStateException("Unknown Variant: ".concat(str));
            }
            pn1VarA = of1.b(num.intValue());
        }
        return new ll1(il1Var, pn1Var, pn1VarA, num);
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
