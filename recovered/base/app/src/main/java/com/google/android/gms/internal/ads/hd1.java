package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class hd1 extends fc1 {
    public final id1 N;
    public final pn1 O;
    public final Integer P;

    public hd1(id1 id1Var, pn1 pn1Var, Integer num) {
        this.N = id1Var;
        this.O = pn1Var;
        this.P = num;
    }

    public static hd1 I(id1 id1Var, Integer num) throws GeneralSecurityException {
        pn1 pn1VarB;
        mc1 mc1Var = id1Var.f9020a;
        if (mc1Var == mc1.H) {
            if (num != null) {
                throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
            }
            pn1VarB = of1.f11308a;
        } else {
            if (mc1Var != mc1.G) {
                throw new GeneralSecurityException("Unknown Variant: ".concat(String.valueOf(mc1Var)));
            }
            if (num == null) {
                throw new GeneralSecurityException("For given Variant TINK the value of idRequirement must be non-null");
            }
            pn1VarB = of1.b(num.intValue());
        }
        return new hd1(id1Var, pn1VarB, num);
    }

    @Override // com.google.android.gms.internal.ads.fc1
    public final pn1 H() {
        return this.O;
    }

    @Override // com.google.android.gms.internal.ads.tt
    public final /* synthetic */ ub1 h() {
        return this.N;
    }

    @Override // com.google.android.gms.internal.ads.tt
    public final Integer r() {
        return this.P;
    }
}
