package com.google.android.gms.internal.ads;

import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class zg1 extends ub1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f15676a;

    public zg1(int i4) {
        this.f15676a = i4;
    }

    public static zg1 b(int i4) throws InvalidAlgorithmParameterException {
        if (i4 == 16 || i4 == 32) {
            return new zg1(i4);
        }
        throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 128-bit and 256-bit are supported", Integer.valueOf(i4 * 8)));
    }

    @Override // com.google.android.gms.internal.ads.ub1
    public final boolean a() {
        return false;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof zg1) && ((zg1) obj).f15676a == this.f15676a;
    }

    public final int hashCode() {
        return Objects.hash(zg1.class, Integer.valueOf(this.f15676a));
    }

    public final String toString() {
        int i4 = this.f15676a;
        return x8.b.a(new StringBuilder(String.valueOf(i4).length() + 34), "AesCmac PRF Parameters (", i4, "-byte key)");
    }
}
