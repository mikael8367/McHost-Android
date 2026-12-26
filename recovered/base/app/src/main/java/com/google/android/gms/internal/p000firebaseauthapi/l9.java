package com.google.android.gms.internal.p000firebaseauthapi;

import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;
import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l9 extends l3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f16612a;

    public l9(int i4) {
        this.f16612a = i4;
    }

    public static l9 b(int i4) throws InvalidAlgorithmParameterException {
        if (i4 == 16 || i4 == 32) {
            return new l9(i4);
        }
        throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 128-bit and 256-bit are supported", Integer.valueOf(i4 << 3)));
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.l3
    public final boolean a() {
        return false;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof l9) && ((l9) obj).f16612a == this.f16612a;
    }

    public final int hashCode() {
        return Objects.hash(l9.class, Integer.valueOf(this.f16612a));
    }

    public final String toString() {
        return f0.n("AesCmac PRF Parameters (", this.f16612a, "-byte key)");
    }
}
