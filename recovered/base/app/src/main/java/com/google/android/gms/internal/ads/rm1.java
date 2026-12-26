package com.google.android.gms.internal.ads;

import android.os.Build;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.security.Signature;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;
import java.security.spec.RSAPublicKeySpec;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class rm1 implements ac1 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final byte[] f12452g = new byte[0];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final byte[] f12453h = {0};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RSAPublicKey f12454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f12455b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final PSSParameterSpec f12456c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f12457d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f12458e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Provider f12459f;

    public rm1(RSAPublicKey rSAPublicKey, xl1 xl1Var, xl1 xl1Var2, int i4, byte[] bArr, byte[] bArr2, Provider provider) throws GeneralSecurityException {
        if (!bp1.t(2)) {
            throw new GeneralSecurityException("Cannot use RSA SSA PSS in FIPS-mode, as BoringCrypto module is not available.");
        }
        if (!xl1Var.equals(xl1Var2)) {
            throw new GeneralSecurityException("sigHash and mgf1Hash must be the same");
        }
        on1.e(rSAPublicKey.getModulus().bitLength());
        on1.f(rSAPublicKey.getPublicExponent());
        this.f12454a = rSAPublicKey;
        this.f12455b = b(xl1Var);
        this.f12456c = c(xl1Var, xl1Var2, i4);
        this.f12457d = bArr;
        this.f12458e = bArr2;
        this.f12459f = provider;
    }

    public static String b(xl1 xl1Var) {
        if (xl1Var == xl1.f14587b) {
            return "SHA256withRSA/PSS";
        }
        if (xl1Var == xl1.f14588c) {
            return "SHA384withRSA/PSS";
        }
        if (xl1Var == xl1.f14589d) {
            return "SHA512withRSA/PSS";
        }
        throw new IllegalArgumentException("Unsupported hash: ".concat(String.valueOf(xl1Var)));
    }

    public static PSSParameterSpec c(xl1 xl1Var, xl1 xl1Var2, int i4) {
        String str;
        MGF1ParameterSpec mGF1ParameterSpec;
        xl1 xl1Var3 = xl1.f14589d;
        xl1 xl1Var4 = xl1.f14588c;
        xl1 xl1Var5 = xl1.f14587b;
        if (xl1Var == xl1Var5) {
            str = "SHA-256";
        } else if (xl1Var == xl1Var4) {
            str = "SHA-384";
        } else {
            if (xl1Var != xl1Var3) {
                throw new IllegalArgumentException("Unsupported MD hash: ".concat(String.valueOf(xl1Var)));
            }
            str = "SHA-512";
        }
        if (xl1Var2 == xl1Var5) {
            mGF1ParameterSpec = MGF1ParameterSpec.SHA256;
        } else if (xl1Var2 == xl1Var4) {
            mGF1ParameterSpec = MGF1ParameterSpec.SHA384;
        } else {
            if (xl1Var2 != xl1Var3) {
                throw new IllegalArgumentException("Unsupported MGF1 hash: ".concat(String.valueOf(xl1Var2)));
            }
            mGF1ParameterSpec = MGF1ParameterSpec.SHA512;
        }
        return new PSSParameterSpec(str, "MGF1", mGF1ParameterSpec, i4, 1);
    }

    public static rm1 d(am1 am1Var) throws NoSuchAlgorithmException, NoSuchProviderException {
        int i4 = fg1.f8007a;
        if (Objects.equals(System.getProperty("java.vendor"), "The Android Project")) {
            (!Objects.equals(System.getProperty("java.vendor"), "The Android Project") ? null : Integer.valueOf(Build.VERSION.SDK_INT)).getClass();
        }
        Provider providerJ = r41.j();
        if (providerJ == null) {
            throw new NoSuchProviderException("RSA SSA PSS using Conscrypt is not supported.");
        }
        KeyFactory keyFactory = KeyFactory.getInstance("RSA", providerJ);
        BigInteger bigInteger = am1Var.O;
        yl1 yl1Var = am1Var.N;
        return new rm1((RSAPublicKey) keyFactory.generatePublic(new RSAPublicKeySpec(bigInteger, yl1Var.f15324b)), yl1Var.f15326d, yl1Var.f15327e, yl1Var.f15328f, am1Var.P.b(), yl1Var.f15325c.equals(vb1.f13861t) ? f12453h : f12452g, providerJ);
    }

    @Override // com.google.android.gms.internal.ads.ac1
    public final void a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.f12457d;
        if (!fg1.a(bArr3, bArr)) {
            throw new GeneralSecurityException("Invalid signature (output prefix mismatch)");
        }
        Signature signature = Signature.getInstance(this.f12455b, this.f12459f);
        signature.initVerify(this.f12454a);
        signature.setParameter(this.f12456c);
        signature.update(bArr2);
        byte[] bArr4 = this.f12458e;
        if (bArr4.length > 0) {
            signature.update(bArr4);
        }
        int length = bArr.length;
        int length2 = bArr3.length;
        if (!signature.verify(bArr, length2, length - length2)) {
            throw new GeneralSecurityException("signature verification failed");
        }
    }
}
