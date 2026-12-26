package com.google.android.gms.internal.p000firebaseauthapi;

import java.security.GeneralSecurityException;
import java.security.spec.EllipticCurve;
import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m6 extends r6 {
    public final i6 Y;
    public final d Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final d f16650a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final Integer f16651b0;

    public m6(i6 i6Var, d dVar, d dVar2, Integer num) {
        this.Y = i6Var;
        this.Z = dVar;
        this.f16650a0 = dVar2;
        this.f16651b0 = num;
    }

    public static m6 C0(i6 i6Var, d dVar, Integer num) throws GeneralSecurityException {
        EllipticCurve curve;
        d dVarB;
        e3 e3Var = i6Var.f16510d;
        e3 e3Var2 = e3.f16377x0;
        if (!e3Var.equals(e3Var2) && num == null) {
            throw new GeneralSecurityException(f0.o("'idRequirement' must be non-null for ", String.valueOf(e3Var), " variant."));
        }
        if (e3Var.equals(e3Var2) && num != null) {
            throw new GeneralSecurityException("'idRequirement' must be null for NO_PREFIX variant.");
        }
        h6 h6Var = i6Var.f16507a;
        int length = dVar.f16300a.length;
        String str = "Encoded public key byte length for " + String.valueOf(h6Var) + " must be %d, not " + length;
        h6 h6Var2 = h6.f16475f;
        h6 h6Var3 = h6.f16474e;
        h6 h6Var4 = h6.f16473d;
        if (h6Var == h6Var4) {
            if (length != 65) {
                throw new GeneralSecurityException(String.format(str, 65));
            }
        } else if (h6Var == h6Var3) {
            if (length != 97) {
                throw new GeneralSecurityException(String.format(str, 97));
            }
        } else if (h6Var == h6Var2) {
            if (length != 133) {
                throw new GeneralSecurityException(String.format(str, 133));
            }
        } else if (h6Var == h6.f16476g) {
            if (length != 32) {
                throw new GeneralSecurityException(String.format(str, 32));
            }
        } else {
            if (h6Var != h6.f16477h) {
                throw new GeneralSecurityException("Unable to validate public key length for ".concat(String.valueOf(h6Var)));
            }
            if (length != 1216) {
                throw new GeneralSecurityException(String.format(str, 1216));
            }
        }
        if (h6Var == h6Var4 || h6Var == h6Var3 || h6Var == h6Var2) {
            if (h6Var == h6Var4) {
                curve = p7.f16720a.getCurve();
            } else if (h6Var == h6Var3) {
                curve = p7.f16721b.getCurve();
            } else {
                if (h6Var != h6Var2) {
                    throw new IllegalArgumentException("Unable to determine NIST curve type for ".concat(String.valueOf(h6Var)));
                }
                curve = p7.f16722c.getCurve();
            }
            p7.g(b8.C(curve, sf.f16817a, dVar.b()), curve);
        }
        if (e3Var == e3Var2) {
            dVarB = i8.f16516a;
        } else {
            if (num == null) {
                throw new IllegalStateException("idRequirement must be non-null for HpkeParameters.Variant ".concat(String.valueOf(e3Var)));
            }
            if (e3Var == e3.f16376w0) {
                dVarB = i8.a(num.intValue());
            } else {
                if (e3Var != e3.f16375v0) {
                    throw new IllegalStateException("Unknown HpkeParameters.Variant: ".concat(String.valueOf(e3Var)));
                }
                dVarB = i8.b(num.intValue());
            }
        }
        return new m6(i6Var, dVar, dVarB, num);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.r6
    public final d B0() {
        return this.f16650a0;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.g3
    public final Integer Y() {
        return this.f16651b0;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.g3
    public final /* synthetic */ l3 o() {
        return this.Y;
    }
}
