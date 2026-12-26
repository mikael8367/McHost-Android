package com.google.android.gms.internal.p000firebaseauthapi;

import java.security.GeneralSecurityException;
import l.c;
import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k4 extends t3 {
    public final m4 Y;
    public final i7 Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final d f16570a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final Integer f16571b0;

    public k4(m4 m4Var, i7 i7Var, d dVar, Integer num) {
        this.Y = m4Var;
        this.Z = i7Var;
        this.f16570a0 = dVar;
        this.f16571b0 = num;
    }

    public static k4 C0(e3 e3Var, i7 i7Var, Integer num) throws GeneralSecurityException {
        d dVarB;
        d dVar = (d) i7Var.f16515b;
        e3 e3Var2 = e3.Z;
        if (e3Var != e3Var2 && num == null) {
            throw new GeneralSecurityException(f0.o("For given Variant ", String.valueOf(e3Var), " the value of idRequirement must be non-null"));
        }
        if (e3Var == e3Var2 && num != null) {
            throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
        }
        if (dVar.f16300a.length != 32) {
            throw new GeneralSecurityException(c.e(dVar.f16300a.length, "ChaCha20Poly1305 key must be constructed with key of length 32 bytes, not "));
        }
        m4 m4Var = new m4(e3Var);
        if (e3Var == e3Var2) {
            dVarB = i8.f16516a;
        } else if (e3Var == e3.Y) {
            dVarB = i8.a(num.intValue());
        } else {
            if (e3Var != e3.X) {
                throw new IllegalStateException("Unknown Variant: ".concat(String.valueOf(e3Var)));
            }
            dVarB = i8.b(num.intValue());
        }
        return new k4(m4Var, i7Var, dVarB, num);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.t3
    public final d B0() {
        return this.f16570a0;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.g3
    public final Integer Y() {
        return this.f16571b0;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.g3
    public final /* synthetic */ l3 o() {
        return this.Y;
    }
}
