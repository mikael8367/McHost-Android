package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ff1 extends tt {
    public final n8 N;

    public ff1(n8 n8Var) {
        this.N = n8Var;
    }

    public final pn1 H() {
        n8 n8Var = this.N;
        wb1 wb1Var = (wb1) n8Var.f10804e;
        Integer num = (Integer) n8Var.f10805f;
        wb1 wb1Var2 = (wb1) n8Var.f10804e;
        if (wb1Var.equals(wb1.f14156f)) {
            return pn1.a(new byte[0]);
        }
        if (wb1Var2.equals(wb1.f14154d)) {
            return of1.b(num.intValue());
        }
        if (wb1Var2.equals(wb1.f14155e) || wb1Var2.equals(wb1.C)) {
            return of1.a(num.intValue());
        }
        throw new GeneralSecurityException("Unknown output prefix type");
    }

    @Override // com.google.android.gms.internal.ads.tt
    public final ub1 h() {
        n8 n8Var = this.N;
        return new ef1((String) n8Var.f10801b, (wb1) n8Var.f10804e);
    }

    @Override // com.google.android.gms.internal.ads.tt
    public final Integer r() {
        return (Integer) this.N.f10805f;
    }
}
