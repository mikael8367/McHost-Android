package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class dd1 extends fc1 {
    public final ed1 N;
    public final pn1 O;
    public final Integer P;

    public dd1(ed1 ed1Var, pn1 pn1Var, Integer num) {
        this.N = ed1Var;
        this.O = pn1Var;
        this.P = num;
    }

    public static dd1 I(ed1 ed1Var, Integer num) throws GeneralSecurityException {
        pn1 pn1VarA;
        vb1 vb1Var = ed1Var.f7629b;
        if (vb1Var == vb1.f13852k) {
            if (num == null) {
                throw new GeneralSecurityException("For given Variant TINK the value of idRequirement must be non-null");
            }
            pn1VarA = pn1.a(ByteBuffer.allocate(5).put((byte) 1).putInt(num.intValue()).array());
        } else {
            if (vb1Var != vb1.f13853l) {
                throw new GeneralSecurityException("Unknown Variant: ".concat(vb1Var.f13864b));
            }
            if (num != null) {
                throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
            }
            pn1VarA = pn1.a(new byte[0]);
        }
        return new dd1(ed1Var, pn1VarA, num);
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
