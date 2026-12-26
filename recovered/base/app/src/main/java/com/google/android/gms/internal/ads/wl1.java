package com.google.android.gms.internal.ads;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class wl1 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final BigInteger f14237g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final BigInteger f14238h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Integer f14239a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public BigInteger f14240b = yl1.f15322g;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public xl1 f14241c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public xl1 f14242d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Integer f14243e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public vb1 f14244f = vb1.f13862u;

    static {
        BigInteger bigIntegerValueOf = BigInteger.valueOf(2L);
        f14237g = bigIntegerValueOf;
        f14238h = bigIntegerValueOf.pow(256);
    }

    public final void a(int i4) {
        this.f14239a = Integer.valueOf(i4);
    }

    public final void b(int i4) throws GeneralSecurityException {
        if (i4 < 0) {
            throw new GeneralSecurityException(String.format("Invalid salt length in bytes %d; salt length must be positive", Integer.valueOf(i4)));
        }
        this.f14243e = Integer.valueOf(i4);
    }

    public final yl1 c() throws GeneralSecurityException {
        Integer num = this.f14239a;
        if (num == null) {
            throw new GeneralSecurityException("key size is not set");
        }
        if (this.f14240b == null) {
            throw new GeneralSecurityException("publicExponent is not set");
        }
        if (this.f14241c == null) {
            throw new GeneralSecurityException("signature hash type is not set");
        }
        if (this.f14242d == null) {
            throw new GeneralSecurityException("mgf1 hash type is not set");
        }
        if (this.f14244f == null) {
            throw new GeneralSecurityException("variant is not set");
        }
        if (this.f14243e == null) {
            throw new GeneralSecurityException("salt length is not set");
        }
        if (num.intValue() < 2048) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size in bytes %d; must be at least %d bits", this.f14239a, 2048));
        }
        if (this.f14241c != this.f14242d) {
            throw new GeneralSecurityException("MGF1 hash is different from signature hash");
        }
        BigInteger bigInteger = this.f14240b;
        int iCompareTo = bigInteger.compareTo(yl1.f15322g);
        if (iCompareTo != 0) {
            if (iCompareTo < 0) {
                throw new InvalidAlgorithmParameterException("Public exponent must be at least 65537.");
            }
            if (bigInteger.mod(f14237g).equals(BigInteger.ZERO)) {
                throw new InvalidAlgorithmParameterException("Invalid public exponent");
            }
            if (bigInteger.compareTo(f14238h) > 0) {
                throw new InvalidAlgorithmParameterException("Public exponent cannot be larger than 2^256.");
            }
        }
        return new yl1(this.f14239a.intValue(), this.f14240b, this.f14244f, this.f14241c, this.f14242d, this.f14243e.intValue());
    }
}
