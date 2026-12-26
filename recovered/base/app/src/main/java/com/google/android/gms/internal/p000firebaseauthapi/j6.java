package com.google.android.gms.internal.p000firebaseauthapi;

import java.security.GeneralSecurityException;
import java.security.spec.ECPoint;
import java.security.spec.EllipticCurve;
import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j6 extends r6 {
    public final c6 Y;
    public final ECPoint Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final d f16538a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final d f16539b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final Integer f16540c0;

    public j6(c6 c6Var, ECPoint eCPoint, d dVar, d dVar2, Integer num) {
        this.Y = c6Var;
        this.Z = eCPoint;
        this.f16538a0 = dVar;
        this.f16539b0 = dVar2;
        this.f16540c0 = num;
    }

    public static d C0(e3 e3Var, Integer num) {
        if (e3Var == e3.f16374u0) {
            return i8.f16516a;
        }
        if (num == null) {
            throw new IllegalStateException("idRequirement must be non-null for EciesParameters.Variant: ".concat(String.valueOf(e3Var)));
        }
        if (e3Var == e3.f16373t0) {
            return i8.a(num.intValue());
        }
        if (e3Var == e3.f16372s0) {
            return i8.b(num.intValue());
        }
        throw new IllegalStateException("Unknown EciesParameters.Variant: ".concat(String.valueOf(e3Var)));
    }

    public static j6 D0(c6 c6Var, d dVar, Integer num) throws GeneralSecurityException {
        a6 a6Var = c6Var.f16277a;
        e3 e3Var = c6Var.f16280d;
        if (!a6Var.equals(a6.f16204e)) {
            throw new GeneralSecurityException("createForCurveX25519 may only be called with parameters for curve X25519");
        }
        F0(e3Var, num);
        if (dVar.f16300a.length == 32) {
            return new j6(c6Var, null, dVar, C0(e3Var, num), num);
        }
        throw new GeneralSecurityException("Encoded public point byte length for X25519 curve must be 32");
    }

    public static j6 E0(c6 c6Var, ECPoint eCPoint, Integer num) throws GeneralSecurityException {
        EllipticCurve curve;
        a6 a6Var = c6Var.f16277a;
        e3 e3Var = c6Var.f16280d;
        if (a6Var.equals(a6.f16204e)) {
            throw new GeneralSecurityException("createForNistCurve may only be called with parameters for NIST curve");
        }
        F0(e3Var, num);
        if (a6Var == a6.f16201b) {
            curve = p7.f16720a.getCurve();
        } else if (a6Var == a6.f16202c) {
            curve = p7.f16721b.getCurve();
        } else {
            if (a6Var != a6.f16203d) {
                throw new IllegalArgumentException("Unable to determine NIST curve type for ".concat(String.valueOf(a6Var)));
            }
            curve = p7.f16722c.getCurve();
        }
        p7.g(eCPoint, curve);
        return new j6(c6Var, eCPoint, null, C0(e3Var, num), num);
    }

    public static void F0(e3 e3Var, Integer num) throws GeneralSecurityException {
        e3 e3Var2 = e3.f16374u0;
        if (!e3Var.equals(e3Var2) && num == null) {
            throw new GeneralSecurityException(f0.o("'idRequirement' must be non-null for ", String.valueOf(e3Var), " variant."));
        }
        if (e3Var.equals(e3Var2) && num != null) {
            throw new GeneralSecurityException("'idRequirement' must be null for NO_PREFIX variant.");
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.r6
    public final d B0() {
        return this.f16539b0;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.g3
    public final Integer Y() {
        return this.f16540c0;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.g3
    public final /* synthetic */ l3 o() {
        return this.Y;
    }
}
