package com.google.android.gms.internal.ads;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class pl1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final BigInteger f11676e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final BigInteger f11677f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Integer f11678a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public BigInteger f11679b = rl1.f12440e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ql1 f11680c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ob1 f11681d = ob1.f11287t;

    static {
        BigInteger bigIntegerValueOf = BigInteger.valueOf(2L);
        f11676e = bigIntegerValueOf;
        f11677f = bigIntegerValueOf.pow(256);
    }

    public final void a(int i4) {
        this.f11678a = Integer.valueOf(i4);
    }

    public final rl1 b() throws GeneralSecurityException {
        Integer num = this.f11678a;
        if (num == null) {
            throw new GeneralSecurityException("key size is not set");
        }
        if (this.f11679b == null) {
            throw new GeneralSecurityException("publicExponent is not set");
        }
        if (this.f11680c == null) {
            throw new GeneralSecurityException("hash type is not set");
        }
        if (this.f11681d == null) {
            throw new GeneralSecurityException("variant is not set");
        }
        if (num.intValue() < 2048) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size in bytes %d; must be at least 2048 bits", this.f11678a));
        }
        BigInteger bigInteger = this.f11679b;
        int iCompareTo = bigInteger.compareTo(rl1.f12440e);
        if (iCompareTo != 0) {
            if (iCompareTo < 0) {
                throw new InvalidAlgorithmParameterException("Public exponent must be at least 65537.");
            }
            if (bigInteger.mod(f11676e).equals(BigInteger.ZERO)) {
                throw new InvalidAlgorithmParameterException("Invalid public exponent");
            }
            if (bigInteger.compareTo(f11677f) > 0) {
                throw new InvalidAlgorithmParameterException("Public exponent cannot be larger than 2^256.");
            }
        }
        return new rl1(this.f11678a.intValue(), this.f11679b, this.f11681d, this.f11680c);
    }
}
