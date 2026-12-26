package com.google.android.gms.internal.p000firebaseauthapi;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.spec.ECParameterSpec;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k6 extends p6 {
    public final m6 Y;
    public final i7 Z;

    public k6(m6 m6Var, i7 i7Var) {
        this.Y = m6Var;
        this.Z = i7Var;
    }

    public static k6 C0(m6 m6Var, i7 i7Var) throws GeneralSecurityException {
        ECParameterSpec eCParameterSpec;
        i6 i6Var = m6Var.Y;
        d dVar = (d) i7Var.f16515b;
        h6 h6Var = i6Var.f16507a;
        int length = dVar.f16300a.length;
        String str = "Encoded private key byte length for " + String.valueOf(h6Var) + " must be %d, not " + length;
        h6 h6Var2 = h6.f16477h;
        h6 h6Var3 = h6.f16476g;
        h6 h6Var4 = h6.f16475f;
        h6 h6Var5 = h6.f16474e;
        h6 h6Var6 = h6.f16473d;
        if (h6Var == h6Var6) {
            if (length != 32) {
                throw new GeneralSecurityException(String.format(str, 32));
            }
        } else if (h6Var == h6Var5) {
            if (length != 48) {
                throw new GeneralSecurityException(String.format(str, 48));
            }
        } else if (h6Var == h6Var4) {
            if (length != 66) {
                throw new GeneralSecurityException(String.format(str, 66));
            }
        } else if (h6Var == h6Var3) {
            if (length != 32) {
                throw new GeneralSecurityException(String.format(str, 32));
            }
        } else {
            if (h6Var != h6Var2) {
                throw new GeneralSecurityException("Unable to validate private key length for ".concat(String.valueOf(h6Var)));
            }
            if (length != 32) {
                throw new GeneralSecurityException(String.format(str, 32));
            }
        }
        byte[] bArrB = m6Var.Z.b();
        byte[] bArrB2 = dVar.b();
        if (h6Var == h6Var6 || h6Var == h6Var5 || h6Var == h6Var4) {
            if (h6Var == h6Var6) {
                eCParameterSpec = p7.f16720a;
            } else if (h6Var == h6Var5) {
                eCParameterSpec = p7.f16721b;
            } else {
                if (h6Var != h6Var4) {
                    throw new IllegalArgumentException("Unable to determine NIST curve params for ".concat(String.valueOf(h6Var)));
                }
                eCParameterSpec = p7.f16722c;
            }
            BigInteger order = eCParameterSpec.getOrder();
            BigInteger bigIntegerV = g3.v(bArrB2);
            if (bigIntegerV.signum() <= 0 || bigIntegerV.compareTo(order) >= 0) {
                throw new GeneralSecurityException("Invalid private key.");
            }
            if (!p7.f(bigIntegerV, eCParameterSpec).equals(b8.C(eCParameterSpec.getCurve(), sf.f16817a, bArrB))) {
                throw new GeneralSecurityException("Invalid private key for public key.");
            }
        } else if (h6Var == h6Var3) {
            if (!Arrays.equals(g3.G(bArrB2), bArrB)) {
                throw new GeneralSecurityException("Invalid private key for public key.");
            }
        } else if (h6Var != h6Var2) {
            throw new IllegalArgumentException("Unable to validate key pair for ".concat(String.valueOf(h6Var)));
        }
        return new k6(m6Var, i7Var);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.p6
    public final /* synthetic */ g3 B0() {
        return this.Y;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.g3
    public final /* synthetic */ l3 o() {
        return this.Y.Y;
    }
}
