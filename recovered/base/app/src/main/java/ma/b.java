package ma;

import cf.ii;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char[] f28136a = "0123456789abcdef".toCharArray();

    public final boolean equals(Object obj) {
        boolean z2;
        if (obj instanceof b) {
            byte[] bArr = ((a) this).f28135b;
            int length = bArr.length * 8;
            byte[] bArr2 = ((a) ((b) obj)).f28135b;
            if (length == bArr2.length * 8) {
                if (bArr.length != bArr2.length) {
                    z2 = false;
                } else {
                    z2 = true;
                    for (int i4 = 0; i4 < bArr.length; i4++) {
                        z2 &= bArr[i4] == bArr2[i4];
                    }
                }
                if (z2) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        byte[] bArr = ((a) this).f28135b;
        if (bArr.length * 8 >= 32) {
            boolean z2 = bArr.length >= 4;
            int length = bArr.length;
            if (z2) {
                return ((bArr[3] & 255) << 24) | (bArr[0] & 255) | ((bArr[1] & 255) << 8) | ((bArr[2] & 255) << 16);
            }
            throw new IllegalStateException(ii.s("HashCode#asInt() requires >= 4 bytes (it only has %s bytes).", Integer.valueOf(length)));
        }
        int i4 = bArr[0] & 255;
        for (int i10 = 1; i10 < bArr.length; i10++) {
            i4 |= (bArr[i10] & 255) << (i10 * 8);
        }
        return i4;
    }

    public final String toString() {
        byte[] bArr = ((a) this).f28135b;
        StringBuilder sb2 = new StringBuilder(bArr.length * 2);
        for (byte b10 : bArr) {
            char[] cArr = f28136a;
            sb2.append(cArr[(b10 >> 4) & 15]);
            sb2.append(cArr[b10 & 15]);
        }
        return sb2.toString();
    }
}
