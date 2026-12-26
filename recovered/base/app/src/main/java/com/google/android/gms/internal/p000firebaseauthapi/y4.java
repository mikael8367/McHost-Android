package com.google.android.gms.internal.p000firebaseauthapi;

import java.security.GeneralSecurityException;
import l.c;
import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class y4 extends t3 {
    public final a5 Y;
    public final i7 Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final d f16972a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final Integer f16973b0;

    public y4(a5 a5Var, i7 i7Var, d dVar, Integer num) {
        this.Y = a5Var;
        this.Z = i7Var;
        this.f16972a0 = dVar;
        this.f16973b0 = num;
    }

    public static y4 C0(e3 e3Var, i7 i7Var, Integer num) throws GeneralSecurityException {
        d dVarB;
        d dVar = (d) i7Var.f16515b;
        e3 e3Var2 = e3.f16368o0;
        if (e3Var != e3Var2 && num == null) {
            throw new GeneralSecurityException(f0.o("For given Variant ", String.valueOf(e3Var), " the value of idRequirement must be non-null"));
        }
        if (e3Var == e3Var2 && num != null) {
            throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
        }
        if (dVar.f16300a.length != 32) {
            throw new GeneralSecurityException(c.e(dVar.f16300a.length, "XChaCha20Poly1305 key must be constructed with key of length 32 bytes, not "));
        }
        a5 a5Var = new a5(e3Var);
        if (e3Var == e3Var2) {
            dVarB = i8.f16516a;
        } else if (e3Var == e3.f16367n0) {
            dVarB = i8.a(num.intValue());
        } else {
            if (e3Var != e3.f16366m0) {
                throw new IllegalStateException("Unknown Variant: ".concat(String.valueOf(e3Var)));
            }
            dVarB = i8.b(num.intValue());
        }
        return new y4(a5Var, i7Var, dVarB, num);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.t3
    public final d B0() {
        return this.f16972a0;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.g3
    public final Integer Y() {
        return this.f16973b0;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.g3
    public final /* synthetic */ l3 o() {
        return this.Y;
    }
}
