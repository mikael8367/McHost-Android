package com.google.android.gms.internal.ads;

import android.os.Build;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.RSAPrivateCrtKeySpec;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class km1 implements zb1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f9866a = {48, 46, 2, 1, 0, 48, 5, 6, 3, 43, 101, 112, 4, 34, 4, 32};

    public static km1 a(jl1 jl1Var) throws GeneralSecurityException {
        Provider providerJ = r41.j();
        if (providerJ == null) {
            throw new NoSuchProviderException("Ed25519SignJce requires the Conscrypt provider.");
        }
        ps0 ps0Var = jl1Var.O;
        ll1 ll1Var = jl1Var.N;
        byte[] bArrB = ((pn1) ps0Var.f11737b).b();
        ll1Var.P.b();
        km1 km1Var = new km1();
        if (!bp1.t(1)) {
            throw new GeneralSecurityException("Can not use Ed25519 in FIPS-mode.");
        }
        if (bArrB.length != 32) {
            throw new IllegalArgumentException("Given private key's length is not 32");
        }
        KeyFactory.getInstance("Ed25519", providerJ).generatePrivate(new PKCS8EncodedKeySpec(xm1.d(f9866a, bArrB)));
        return km1Var;
    }

    public static km1 b(zl1 zl1Var) throws GeneralSecurityException {
        int i4 = fg1.f8007a;
        if (Objects.equals(System.getProperty("java.vendor"), "The Android Project")) {
            (!Objects.equals(System.getProperty("java.vendor"), "The Android Project") ? null : Integer.valueOf(Build.VERSION.SDK_INT)).getClass();
        }
        Provider providerJ = r41.j();
        if (providerJ == null) {
            throw new NoSuchProviderException("RSA SSA PSS using Conscrypt is not supported.");
        }
        KeyFactory keyFactory = KeyFactory.getInstance("RSA", providerJ);
        am1 am1Var = zl1Var.N;
        yl1 yl1Var = am1Var.N;
        RSAPrivateCrtKey rSAPrivateCrtKey = (RSAPrivateCrtKey) keyFactory.generatePrivate(new RSAPrivateCrtKeySpec(am1Var.O, yl1Var.f15324b, (BigInteger) zl1Var.O.f13270b, (BigInteger) zl1Var.P.f13270b, (BigInteger) zl1Var.Q.f13270b, (BigInteger) zl1Var.R.f13270b, (BigInteger) zl1Var.S.f13270b, (BigInteger) zl1Var.T.f13270b));
        xl1 xl1Var = yl1Var.f15326d;
        xl1 xl1Var2 = yl1Var.f15327e;
        int i10 = yl1Var.f15328f;
        am1Var.P.b();
        km1 km1Var = new km1();
        if (!bp1.t(2)) {
            throw new GeneralSecurityException("Cannot use RSA PSS in FIPS-mode, as BoringCrypto module is not available.");
        }
        on1.e(rSAPrivateCrtKey.getModulus().bitLength());
        on1.f(rSAPrivateCrtKey.getPublicExponent());
        rm1.b(xl1Var);
        rm1.c(xl1Var, xl1Var2, i10);
        return km1Var;
    }
}
