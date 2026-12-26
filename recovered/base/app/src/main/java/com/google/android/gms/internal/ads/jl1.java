package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class jl1 extends fm1 {
    public final ll1 N;
    public final ps0 O;

    public jl1(ll1 ll1Var, ps0 ps0Var) {
        this.N = ll1Var;
        this.O = ps0Var;
    }

    public static jl1 I(ll1 ll1Var, ps0 ps0Var) throws GeneralSecurityException {
        pn1 pn1Var = (pn1) ps0Var.f11737b;
        if (pn1Var.f11716a.length != 32) {
            int length = pn1Var.f11716a.length;
            throw new GeneralSecurityException(s.f0.m(length, "Ed25519 key must be constructed with key of length 32 bytes, not ", new StringBuilder(String.valueOf(length).length() + 65)));
        }
        if (Arrays.equals(ll1Var.O.b(), hf1.l(hf1.q(pn1Var.b())))) {
            return new jl1(ll1Var, ps0Var);
        }
        throw new GeneralSecurityException("Ed25519 keys mismatch");
    }

    @Override // com.google.android.gms.internal.ads.fm1
    public final /* synthetic */ gm1 H() {
        return this.N;
    }

    @Override // com.google.android.gms.internal.ads.tt
    public final ub1 h() {
        return this.N.N;
    }
}
