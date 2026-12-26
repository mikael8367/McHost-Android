package com.google.android.gms.internal.play_billing;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u1 extends d9.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final boolean f18104k = p3.f18077e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p2 f18105g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final byte[] f18106h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f18107i;
    public int j;

    public u1(byte[] bArr, int i4) {
        int length = bArr.length;
        if (((length - i4) | i4) < 0) {
            Locale locale = Locale.US;
            throw new IllegalArgumentException(com.google.android.recaptcha.internal.a.k("Array range is invalid. Buffer.length=", length, i4, ", offset=0, length="));
        }
        this.f18106h = bArr;
        this.j = 0;
        this.f18107i = i4;
    }

    public static int F(int i4) {
        return a4.a.a(i4, 9, 352) >>> 6;
    }

    public static int G(long j) {
        return a4.a.d(9, j, 640) >>> 6;
    }

    public final void A(int i4, int i10) throws androidx.datastore.preferences.protobuf.l {
        C((i4 << 3) | i10);
    }

    public final void B(int i4, int i10) throws androidx.datastore.preferences.protobuf.l {
        C(i4 << 3);
        C(i10);
    }

    public final void C(int i4) throws androidx.datastore.preferences.protobuf.l {
        int i10;
        int i11 = this.j;
        while (true) {
            int i12 = i4 & (-128);
            byte[] bArr = this.f18106h;
            if (i12 == 0) {
                i10 = i11 + 1;
                bArr[i11] = (byte) i4;
                this.j = i10;
                return;
            } else {
                i10 = i11 + 1;
                try {
                    bArr[i11] = (byte) (i4 | 128);
                    i4 >>>= 7;
                    i11 = i10;
                } catch (IndexOutOfBoundsException e10) {
                    throw new androidx.datastore.preferences.protobuf.l(i10, this.f18107i, 1, e10, 9);
                }
            }
            throw new androidx.datastore.preferences.protobuf.l(i10, this.f18107i, 1, e10, 9);
        }
    }

    public final void D(int i4, long j) throws androidx.datastore.preferences.protobuf.l {
        C(i4 << 3);
        E(j);
    }

    public final void E(long j) throws androidx.datastore.preferences.protobuf.l {
        int i4;
        int i10 = this.j;
        boolean z2 = f18104k;
        int i11 = this.f18107i;
        byte[] bArr = this.f18106h;
        if (!z2 || i11 - i10 < 10) {
            long j10 = j;
            while ((j10 & (-128)) != 0) {
                i4 = i10 + 1;
                try {
                    bArr[i10] = (byte) (((int) j10) | 128);
                    j10 >>>= 7;
                    i10 = i4;
                } catch (IndexOutOfBoundsException e10) {
                    throw new androidx.datastore.preferences.protobuf.l(i4, i11, 1, e10, 9);
                }
            }
            i4 = i10 + 1;
            bArr[i10] = (byte) j10;
        } else {
            long j11 = j;
            while ((j11 & (-128)) != 0) {
                p3.f18075c.d(bArr, p3.f18078f + ((long) i10), (byte) (((int) j11) | 128));
                j11 >>>= 7;
                i10++;
            }
            i4 = i10 + 1;
            p3.f18075c.d(bArr, p3.f18078f + ((long) i10), (byte) j11);
        }
        this.j = i4;
    }

    public final void r(byte b10) throws androidx.datastore.preferences.protobuf.l {
        int i4 = this.j;
        try {
            int i10 = i4 + 1;
            try {
                this.f18106h[i4] = b10;
                this.j = i10;
            } catch (IndexOutOfBoundsException e10) {
                e = e10;
                i4 = i10;
                throw new androidx.datastore.preferences.protobuf.l(i4, this.f18107i, 1, e, 9);
            }
        } catch (IndexOutOfBoundsException e11) {
            e = e11;
        }
    }

    public final void s(byte[] bArr, int i4, int i10) {
        try {
            System.arraycopy(bArr, i4, this.f18106h, this.j, i10);
            this.j += i10;
        } catch (IndexOutOfBoundsException e10) {
            throw new androidx.datastore.preferences.protobuf.l(this.j, this.f18107i, i10, e10, 9);
        }
    }

    public final void t(int i4, int i10) throws androidx.datastore.preferences.protobuf.l {
        C((i4 << 3) | 5);
        u(i10);
    }

    public final void u(int i4) throws androidx.datastore.preferences.protobuf.l {
        int i10 = this.j;
        try {
            byte[] bArr = this.f18106h;
            bArr[i10] = (byte) i4;
            bArr[i10 + 1] = (byte) (i4 >> 8);
            bArr[i10 + 2] = (byte) (i4 >> 16);
            bArr[i10 + 3] = (byte) (i4 >> 24);
            this.j = i10 + 4;
        } catch (IndexOutOfBoundsException e10) {
            throw new androidx.datastore.preferences.protobuf.l(i10, this.f18107i, 4, e10, 9);
        }
    }

    public final void v(int i4, long j) throws androidx.datastore.preferences.protobuf.l {
        C((i4 << 3) | 1);
        w(j);
    }

    public final void w(long j) throws androidx.datastore.preferences.protobuf.l {
        int i4 = this.j;
        try {
            byte[] bArr = this.f18106h;
            bArr[i4] = (byte) j;
            bArr[i4 + 1] = (byte) (j >> 8);
            bArr[i4 + 2] = (byte) (j >> 16);
            bArr[i4 + 3] = (byte) (j >> 24);
            bArr[i4 + 4] = (byte) (j >> 32);
            bArr[i4 + 5] = (byte) (j >> 40);
            bArr[i4 + 6] = (byte) (j >> 48);
            bArr[i4 + 7] = (byte) (j >> 56);
            this.j = i4 + 8;
        } catch (IndexOutOfBoundsException e10) {
            throw new androidx.datastore.preferences.protobuf.l(i4, this.f18107i, 8, e10, 9);
        }
    }

    public final void x(int i4, int i10) throws androidx.datastore.preferences.protobuf.l {
        C(i4 << 3);
        y(i10);
    }

    public final void y(int i4) throws androidx.datastore.preferences.protobuf.l {
        if (i4 >= 0) {
            C(i4);
        } else {
            E(i4);
        }
    }

    public final void z(String str) throws androidx.datastore.preferences.protobuf.l {
        int i4 = this.j;
        try {
            int iF = F(str.length() * 3);
            int iF2 = F(str.length());
            int i10 = this.f18107i;
            byte[] bArr = this.f18106h;
            if (iF2 != iF) {
                C(r3.b(str));
                int i11 = this.j;
                this.j = r3.a(str, bArr, i11, i10 - i11);
            } else {
                int i12 = i4 + iF2;
                this.j = i12;
                int iA = r3.a(str, bArr, i12, i10 - i12);
                this.j = i4;
                C((iA - i4) - iF2);
                this.j = iA;
            }
        } catch (IndexOutOfBoundsException e10) {
            throw new androidx.datastore.preferences.protobuf.l("CodedOutputStream was writing to a flat byte array and ran out of space.", e10);
        }
    }
}
