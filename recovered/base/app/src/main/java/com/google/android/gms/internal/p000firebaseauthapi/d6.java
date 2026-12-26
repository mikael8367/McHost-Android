package com.google.android.gms.internal.p000firebaseauthapi;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d6 extends p6 {
    public final j6 Y;
    public final i7 Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final i7 f16310a0;

    public d6(j6 j6Var, i7 i7Var, i7 i7Var2) {
        this.Y = j6Var;
        this.Z = i7Var;
        this.f16310a0 = i7Var2;
    }

    public static d6 C0(j6 j6Var, i7 i7Var) throws GeneralSecurityException {
        d dVar = j6Var.f16538a0;
        if (dVar == null) {
            throw new GeneralSecurityException("ECIES private key for X25519 curve cannot be constructed with NIST-curve public key");
        }
        byte[] bArrB = ((d) i7Var.f16515b).b();
        byte[] bArrB2 = dVar.b();
        if (bArrB.length != 32) {
            throw new GeneralSecurityException("Private key bytes length for X25519 curve must be 32");
        }
        if (Arrays.equals(g3.G(bArrB), bArrB2)) {
            return new d6(j6Var, null, i7Var);
        }
        throw new GeneralSecurityException("Invalid private key for public key.");
    }

    public static ECParameterSpec D0(a6 a6Var) {
        if (a6Var == a6.f16201b) {
            return p7.f16720a;
        }
        if (a6Var == a6.f16202c) {
            return p7.f16721b;
        }
        if (a6Var == a6.f16203d) {
            return p7.f16722c;
        }
        throw new IllegalArgumentException("Unable to determine NIST curve type for ".concat(String.valueOf(a6Var)));
    }

    public static d6 E0(j6 j6Var, i7 i7Var) throws GeneralSecurityException {
        ECPoint eCPoint = j6Var.Z;
        if (eCPoint == null) {
            throw new GeneralSecurityException("ECIES private key for NIST curve cannot be constructed with X25519-curve public key");
        }
        BigInteger bigInteger = (BigInteger) i7Var.f16515b;
        a6 a6Var = j6Var.Y.f16277a;
        BigInteger order = D0(a6Var).getOrder();
        if (bigInteger.signum() <= 0 || bigInteger.compareTo(order) >= 0) {
            throw new GeneralSecurityException("Invalid private value");
        }
        if (p7.f(bigInteger, D0(a6Var)).equals(eCPoint)) {
            return new d6(j6Var, i7Var, null);
        }
        throw new GeneralSecurityException("Invalid private value");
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
