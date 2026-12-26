package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class pn1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f11716a;

    public pn1(byte[] bArr, int i4) {
        byte[] bArr2 = new byte[i4];
        this.f11716a = bArr2;
        System.arraycopy(bArr, 0, bArr2, 0, i4);
    }

    public static pn1 a(byte[] bArr) {
        if (bArr == null) {
            throw new NullPointerException("data must be non-null");
        }
        int length = bArr.length;
        int length2 = bArr.length;
        if (length > length2) {
            length = length2;
        }
        return new pn1(bArr, length);
    }

    public final byte[] b() {
        byte[] bArr = this.f11716a;
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        return bArr2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof pn1) {
            return Arrays.equals(((pn1) obj).f11716a, this.f11716a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f11716a);
    }

    public final String toString() {
        byte[] bArr = this.f11716a;
        int length = bArr.length;
        StringBuilder sb2 = new StringBuilder(length + length);
        for (byte b10 : bArr) {
            sb2.append("0123456789abcdef".charAt((b10 & 255) >> 4));
            sb2.append("0123456789abcdef".charAt(b10 & 15));
        }
        String string = sb2.toString();
        return a4.a.j(new StringBuilder(string.length() + 7), "Bytes(", string, ")");
    }
}
