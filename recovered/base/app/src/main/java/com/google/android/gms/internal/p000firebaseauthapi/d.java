package com.google.android.gms.internal.p000firebaseauthapi;

import java.util.Arrays;
import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f16300a;

    public d(byte[] bArr, int i4) {
        byte[] bArr2 = new byte[i4];
        this.f16300a = bArr2;
        System.arraycopy(bArr, 0, bArr2, 0, i4);
    }

    public static d a(byte[] bArr) {
        if (bArr == null) {
            throw new NullPointerException("data must be non-null");
        }
        int length = bArr.length;
        if (length > bArr.length) {
            length = bArr.length;
        }
        return new d(bArr, length);
    }

    public final byte[] b() {
        byte[] bArr = this.f16300a;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            return Arrays.equals(((d) obj).f16300a, this.f16300a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f16300a);
    }

    public final String toString() {
        return f0.o("Bytes(", b8.w(this.f16300a), ")");
    }
}
