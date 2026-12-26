package com.google.android.gms.internal.ads;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.Provider;
import java.security.Signature;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.RSAPublicKeySpec;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class pm1 implements ac1 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final byte[] f11706f = new byte[0];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final byte[] f11707g = {0};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RSAPublicKey f11708a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f11709b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f11710c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f11711d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Provider f11712e;

    public pm1(RSAPublicKey rSAPublicKey, ql1 ql1Var, byte[] bArr, byte[] bArr2, Provider provider) throws GeneralSecurityException {
        if (!bp1.t(2)) {
            throw new GeneralSecurityException("Can not use RSA-PKCS1.5 in FIPS-mode, as BoringCrypto module is not available.");
        }
        on1.e(rSAPublicKey.getModulus().bitLength());
        on1.f(rSAPublicKey.getPublicExponent());
        this.f11708a = rSAPublicKey;
        this.f11709b = b(ql1Var);
        this.f11710c = bArr;
        this.f11711d = bArr2;
        this.f11712e = provider;
    }

    public static String b(ql1 ql1Var) throws GeneralSecurityException {
        if (ql1Var == ql1.f12093b) {
            return "SHA256withRSA";
        }
        if (ql1Var == ql1.f12094c) {
            return "SHA384withRSA";
        }
        if (ql1Var == ql1.f12095d) {
            return "SHA512withRSA";
        }
        throw new GeneralSecurityException("unknown hash type");
    }

    public static pm1 c(tl1 tl1Var, Provider provider) {
        KeyFactory keyFactory = KeyFactory.getInstance("RSA", provider);
        BigInteger bigInteger = tl1Var.O;
        rl1 rl1Var = tl1Var.N;
        return new pm1((RSAPublicKey) keyFactory.generatePublic(new RSAPublicKeySpec(bigInteger, rl1Var.f12442b)), rl1Var.f12444d, tl1Var.P.b(), rl1Var.f12443c.equals(ob1.f11286s) ? f11707g : f11706f, provider);
    }

    @Override // com.google.android.gms.internal.ads.ac1
    public final void a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.f11710c;
        if (!fg1.a(bArr3, bArr)) {
            throw new GeneralSecurityException("Invalid signature (output prefix mismatch)");
        }
        Signature signature = Signature.getInstance(this.f11709b, this.f11712e);
        signature.initVerify(this.f11708a);
        signature.update(bArr2);
        byte[] bArr4 = this.f11711d;
        if (bArr4.length > 0) {
            signature.update(bArr4);
        }
        try {
            if (signature.verify(Arrays.copyOfRange(bArr, bArr3.length, bArr.length))) {
                return;
            }
        } catch (RuntimeException unused) {
        }
        throw new GeneralSecurityException("Invalid signature");
    }
}
