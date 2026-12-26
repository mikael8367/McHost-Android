package com.google.android.gms.internal.consent_sdk;

import java.io.IOException;
import java.io.OutputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k5 extends h0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Logger f15993g = Logger.getLogger(k5.class.getName());

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final boolean f15994h = v6.f16130e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public y5 f15995b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f15996c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f15997d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f15998e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final OutputStream f15999f;

    public k5(OutputStream outputStream, int i4) {
        if (i4 < 0) {
            throw new IllegalArgumentException("bufferSize must be >= 0");
        }
        int iMax = Math.max(i4, 20);
        this.f15996c = new byte[iMax];
        this.f15997d = iMax;
        if (outputStream == null) {
            throw new NullPointerException("out");
        }
        this.f15999f = outputStream;
    }

    public static int g(String str) {
        int length;
        try {
            length = x6.b(str);
        } catch (w6 unused) {
            length = str.getBytes(u5.f16116a).length;
        }
        return h(length) + length;
    }

    public static int h(int i4) {
        return a4.a.a(i4, 9, 352) >>> 6;
    }

    public static int i(long j) {
        return a4.a.d(9, j, 640) >>> 6;
    }

    public final void A(int i4, long j) throws IOException {
        k(20);
        n(i4 << 3);
        o(j);
    }

    public final void B(long j) throws IOException {
        k(10);
        o(j);
    }

    public final void C(int i4, byte[] bArr) throws IOException {
        int i10 = this.f15998e;
        int i11 = this.f15997d;
        int i12 = i11 - i10;
        byte[] bArr2 = this.f15996c;
        if (i12 >= i4) {
            System.arraycopy(bArr, 0, bArr2, i10, i4);
            this.f15998e += i4;
            return;
        }
        System.arraycopy(bArr, 0, bArr2, i10, i12);
        this.f15998e = i11;
        j();
        int i13 = i4 - i12;
        if (i13 > i11) {
            this.f15999f.write(bArr, i12, i13);
        } else {
            System.arraycopy(bArr, i12, bArr2, 0, i13);
            this.f15998e = i13;
        }
    }

    public final void j() throws IOException {
        this.f15999f.write(this.f15996c, 0, this.f15998e);
        this.f15998e = 0;
    }

    public final void k(int i4) throws IOException {
        if (this.f15997d - this.f15998e < i4) {
            j();
        }
    }

    public final void l(int i4) {
        int i10 = this.f15998e;
        byte[] bArr = this.f15996c;
        bArr[i10] = (byte) i4;
        bArr[i10 + 1] = (byte) (i4 >> 8);
        bArr[i10 + 2] = (byte) (i4 >> 16);
        bArr[i10 + 3] = (byte) (i4 >> 24);
        this.f15998e = i10 + 4;
    }

    public final void m(long j) {
        int i4 = this.f15998e;
        byte[] bArr = this.f15996c;
        bArr[i4] = (byte) j;
        bArr[i4 + 1] = (byte) (j >> 8);
        bArr[i4 + 2] = (byte) (j >> 16);
        bArr[i4 + 3] = (byte) (j >> 24);
        bArr[i4 + 4] = (byte) (j >> 32);
        bArr[i4 + 5] = (byte) (j >> 40);
        bArr[i4 + 6] = (byte) (j >> 48);
        bArr[i4 + 7] = (byte) (j >> 56);
        this.f15998e = i4 + 8;
    }

    public final void n(int i4) {
        boolean z2 = f15994h;
        byte[] bArr = this.f15996c;
        if (!z2) {
            while ((i4 & (-128)) != 0) {
                int i10 = this.f15998e;
                this.f15998e = i10 + 1;
                bArr[i10] = (byte) (i4 | 128);
                i4 >>>= 7;
            }
            int i11 = this.f15998e;
            this.f15998e = i11 + 1;
            bArr[i11] = (byte) i4;
            return;
        }
        while ((i4 & (-128)) != 0) {
            int i12 = this.f15998e;
            this.f15998e = i12 + 1;
            v6.f16128c.d(bArr, v6.f16131f + ((long) i12), (byte) (i4 | 128));
            i4 >>>= 7;
        }
        int i13 = this.f15998e;
        this.f15998e = i13 + 1;
        v6.f16128c.d(bArr, v6.f16131f + i13, (byte) i4);
    }

    public final void o(long j) {
        boolean z2 = f15994h;
        byte[] bArr = this.f15996c;
        if (z2) {
            while (true) {
                int i4 = (int) j;
                if ((j & (-128)) == 0) {
                    int i10 = this.f15998e;
                    this.f15998e = i10 + 1;
                    v6.f16128c.d(bArr, v6.f16131f + ((long) i10), (byte) i4);
                    return;
                }
                int i11 = this.f15998e;
                this.f15998e = i11 + 1;
                v6.f16128c.d(bArr, v6.f16131f + i11, (byte) (i4 | 128));
                j >>>= 7;
            }
        } else {
            while (true) {
                int i12 = (int) j;
                if ((j & (-128)) == 0) {
                    int i13 = this.f15998e;
                    this.f15998e = i13 + 1;
                    bArr[i13] = (byte) i12;
                    return;
                } else {
                    int i14 = this.f15998e;
                    this.f15998e = i14 + 1;
                    bArr[i14] = (byte) (i12 | 128);
                    j >>>= 7;
                }
            }
        }
    }

    public final void p(j5 j5Var) throws IOException {
        z(j5Var.d());
        C(j5Var.d(), j5Var.f15983b);
    }

    public final void q(int i4, int i10) throws IOException {
        k(14);
        n((i4 << 3) | 5);
        l(i10);
    }

    public final void r(int i4) throws IOException {
        k(4);
        l(i4);
    }

    public final void s(int i4, long j) throws IOException {
        k(18);
        n((i4 << 3) | 1);
        m(j);
    }

    public final void t(long j) throws IOException {
        k(8);
        m(j);
    }

    public final void u(int i4, int i10) throws IOException {
        k(20);
        n(i4 << 3);
        if (i10 >= 0) {
            n(i10);
        } else {
            o(i10);
        }
    }

    public final void v(int i4) throws IOException {
        if (i4 >= 0) {
            z(i4);
        } else {
            B(i4);
        }
    }

    public final void w(String str) throws IOException {
        try {
            int length = str.length() * 3;
            int iH = h(length);
            int i4 = iH + length;
            int i10 = this.f15997d;
            if (i4 > i10) {
                byte[] bArr = new byte[length];
                int iA = x6.a(str, bArr, 0, length);
                z(iA);
                C(iA, bArr);
                return;
            }
            if (i4 > i10 - this.f15998e) {
                j();
            }
            int iH2 = h(str.length());
            int i11 = this.f15998e;
            byte[] bArr2 = this.f15996c;
            try {
                if (iH2 == iH) {
                    int i12 = i11 + iH2;
                    this.f15998e = i12;
                    int iA2 = x6.a(str, bArr2, i12, i10 - i12);
                    this.f15998e = i11;
                    n((iA2 - i11) - iH2);
                    this.f15998e = iA2;
                } else {
                    int iB = x6.b(str);
                    n(iB);
                    this.f15998e = x6.a(str, bArr2, this.f15998e, iB);
                }
            } catch (w6 e10) {
                this.f15998e = i11;
                throw e10;
            } catch (ArrayIndexOutOfBoundsException e11) {
                throw new androidx.datastore.preferences.protobuf.l(e11);
            }
        } catch (w6 e12) {
            f15993g.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e12);
            byte[] bytes = str.getBytes(u5.f16116a);
            try {
                int length2 = bytes.length;
                z(length2);
                C(length2, bytes);
            } catch (IndexOutOfBoundsException e13) {
                throw new androidx.datastore.preferences.protobuf.l(e13);
            }
        }
    }

    public final void x(int i4, int i10) {
        z((i4 << 3) | i10);
    }

    public final void y(int i4, int i10) throws IOException {
        k(20);
        n(i4 << 3);
        n(i10);
    }

    public final void z(int i4) {
        k(5);
        n(i4);
    }
}
