package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.Provider;
import java.security.interfaces.RSAPrivateCrtKey;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class om1 implements zb1 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final byte[] f11365g = new byte[0];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final byte[] f11366h = {0};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final byte[] f11367i = {1, 2, 3};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RSAPrivateCrtKey f11368a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f11369b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f11370c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f11371d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ac1 f11372e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Provider f11373f;

    public om1(RSAPrivateCrtKey rSAPrivateCrtKey, ql1 ql1Var, byte[] bArr, byte[] bArr2, ac1 ac1Var, Provider provider) throws GeneralSecurityException {
        if (!bp1.t(2)) {
            throw new GeneralSecurityException("Can not use RSA PKCS1.5 in FIPS-mode, as BoringCrypto module is not available.");
        }
        if (ql1Var != ql1.f12093b && ql1Var != ql1.f12094c && ql1Var != ql1.f12095d) {
            throw new GeneralSecurityException("Unsupported hash: ".concat(String.valueOf(ql1Var)));
        }
        on1.e(rSAPrivateCrtKey.getModulus().bitLength());
        on1.f(rSAPrivateCrtKey.getPublicExponent());
        this.f11368a = rSAPrivateCrtKey;
        this.f11369b = pm1.b(ql1Var);
        this.f11370c = bArr;
        this.f11371d = bArr2;
        this.f11372e = ac1Var;
        this.f11373f = provider;
    }
}
