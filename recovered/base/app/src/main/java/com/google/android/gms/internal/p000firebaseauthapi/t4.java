package com.google.android.gms.internal.p000firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t4 extends t3 {
    public final s4 Y;
    public final d Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final Integer f16828a0;

    public t4(s4 s4Var, d dVar, Integer num) {
        this.Y = s4Var;
        this.Z = dVar;
        this.f16828a0 = num;
    }

    public static t4 C0(s4 s4Var, Integer num) throws GeneralSecurityException {
        d dVarB;
        e3 e3Var = s4Var.f16803a;
        if (e3Var == e3.f16363j0) {
            if (num != null) {
                throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
            }
            dVarB = i8.f16516a;
        } else {
            if (e3Var != e3.f16362i0) {
                throw new GeneralSecurityException("Unknown Variant: ".concat(String.valueOf(e3Var)));
            }
            if (num == null) {
                throw new GeneralSecurityException("For given Variant TINK the value of idRequirement must be non-null");
            }
            dVarB = i8.b(num.intValue());
        }
        return new t4(s4Var, dVarB, num);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.t3
    public final d B0() {
        return this.Z;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.g3
    public final Integer Y() {
        return this.f16828a0;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.g3
    public final /* synthetic */ l3 o() {
        return this.Y;
    }
}
