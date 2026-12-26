package com.google.android.gms.internal.p000firebaseauthapi;

import java.security.GeneralSecurityException;
import l.c;
import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class w4 extends t3 {
    public final x4 Y;
    public final i7 Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final d f16920a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final Integer f16921b0;

    public w4(x4 x4Var, i7 i7Var, d dVar, Integer num) {
        this.Y = x4Var;
        this.Z = i7Var;
        this.f16920a0 = dVar;
        this.f16921b0 = num;
    }

    public static w4 C0(x4 x4Var, i7 i7Var, Integer num) throws GeneralSecurityException {
        d dVarB;
        d dVar = (d) i7Var.f16515b;
        e3 e3Var = x4Var.f16949a;
        e3 e3Var2 = e3.f16365l0;
        if (e3Var != e3Var2 && num == null) {
            throw new GeneralSecurityException(f0.o("For given Variant ", String.valueOf(e3Var), " the value of idRequirement must be non-null"));
        }
        if (e3Var == e3Var2 && num != null) {
            throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
        }
        if (dVar.f16300a.length != 32) {
            throw new GeneralSecurityException(c.e(dVar.f16300a.length, "XAesGcmKey key must be constructed with key of length 32 bytes, not "));
        }
        if (e3Var == e3Var2) {
            dVarB = i8.f16516a;
        } else {
            if (e3Var != e3.f16364k0) {
                throw new IllegalStateException("Unknown Variant: ".concat(String.valueOf(e3Var)));
            }
            dVarB = i8.b(num.intValue());
        }
        return new w4(x4Var, i7Var, dVarB, num);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.t3
    public final d B0() {
        return this.f16920a0;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.g3
    public final Integer Y() {
        return this.f16921b0;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.g3
    public final /* synthetic */ l3 o() {
        return this.Y;
    }
}
