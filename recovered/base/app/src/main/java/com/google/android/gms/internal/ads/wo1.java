package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class wo1 extends xo1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f14270b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f14271c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f14272d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final OutputStream f14273e;

    public wo1(OutputStream outputStream, int i4) {
        this.f14273e = outputStream;
        if (i4 < 0) {
            throw new IllegalArgumentException("bufferSize must be >= 0");
        }
        int iMax = Math.max(i4, 20);
        this.f14270b = new byte[iMax];
        this.f14271c = iMax;
    }

    public final void A1(long j) {
        int i4 = this.f14272d;
        int i10 = i4 + 1;
        long j10 = j & (-128);
        int i11 = (int) j;
        byte[] bArr = this.f14270b;
        if (j10 == 0) {
            bArr[i4] = (byte) i11;
            this.f14272d = i10;
            return;
        }
        int i12 = i4 + 2;
        bArr[i4] = (byte) (i11 | 128);
        long j11 = j >>> 7;
        long j12 = j11 & (-128);
        int i13 = (int) j11;
        if (j12 == 0) {
            bArr[i10] = (byte) i13;
            this.f14272d = i12;
            return;
        }
        int i14 = i4 + 3;
        bArr[i10] = (byte) (i13 | 128);
        long j13 = j >>> 14;
        long j14 = j13 & (-128);
        int i15 = (int) j13;
        if (j14 == 0) {
            bArr[i12] = (byte) i15;
            this.f14272d = i14;
            return;
        }
        int i16 = i4 + 4;
        bArr[i12] = (byte) (i15 | 128);
        long j15 = j >>> 21;
        long j16 = j15 & (-128);
        int i17 = (int) j15;
        if (j16 == 0) {
            bArr[i14] = (byte) i17;
            this.f14272d = i16;
            return;
        }
        int i18 = i4 + 5;
        bArr[i14] = (byte) (i17 | 128);
        long j17 = j >>> 28;
        long j18 = j17 & (-128);
        int i19 = (int) j17;
        if (j18 == 0) {
            bArr[i16] = (byte) i19;
            this.f14272d = i18;
            return;
        }
        int i20 = i4 + 6;
        bArr[i16] = (byte) (i19 | 128);
        long j19 = j >>> 35;
        long j20 = j19 & (-128);
        int i21 = (int) j19;
        if (j20 == 0) {
            bArr[i18] = (byte) i21;
            this.f14272d = i20;
            return;
        }
        int i22 = i4 + 7;
        bArr[i18] = (byte) (i21 | 128);
        long j21 = j >>> 42;
        long j22 = j21 & (-128);
        int i23 = (int) j21;
        if (j22 == 0) {
            bArr[i20] = (byte) i23;
            this.f14272d = i22;
            return;
        }
        int i24 = i4 + 8;
        bArr[i20] = (byte) (i23 | 128);
        long j23 = j >>> 49;
        long j24 = j23 & (-128);
        int i25 = (int) j23;
        if (j24 == 0) {
            bArr[i22] = (byte) i25;
            this.f14272d = i24;
            return;
        }
        int i26 = i4 + 9;
        bArr[i22] = (byte) (i25 | 128);
        long j25 = j >>> 56;
        int i27 = (int) j25;
        if ((j25 & (-128)) == 0) {
            bArr[i24] = (byte) i27;
            this.f14272d = i26;
        } else {
            bArr[i24] = (byte) (i27 | 128);
            bArr[i26] = (byte) (j >>> 63);
            this.f14272d = i4 + 10;
        }
    }

    public final void B1(int i4) {
        int i10 = this.f14272d;
        byte[] bArr = this.f14270b;
        bArr[i10] = (byte) i4;
        bArr[i10 + 1] = (byte) (i4 >> 8);
        bArr[i10 + 2] = (byte) (i4 >> 16);
        bArr[i10 + 3] = (byte) (i4 >> 24);
        this.f14272d = i10 + 4;
    }

    public final void C1(long j) {
        int i4 = this.f14272d;
        byte[] bArr = this.f14270b;
        bArr[i4] = (byte) j;
        bArr[i4 + 1] = (byte) (j >> 8);
        bArr[i4 + 2] = (byte) (j >> 16);
        bArr[i4 + 3] = (byte) (j >> 24);
        bArr[i4 + 4] = (byte) (j >> 32);
        bArr[i4 + 5] = (byte) (j >> 40);
        bArr[i4 + 6] = (byte) (j >> 48);
        bArr[i4 + 7] = (byte) (j >> 56);
        this.f14272d = i4 + 8;
    }

    @Override // com.google.android.gms.internal.ads.xo1
    public final void D(byte[] bArr, int i4, int i10) throws IOException {
        D1(bArr, i4, i10);
    }

    public final void D1(byte[] bArr, int i4, int i10) throws IOException {
        int i11 = this.f14272d;
        int i12 = this.f14271c;
        int i13 = i12 - i11;
        byte[] bArr2 = this.f14270b;
        if (i13 >= i10) {
            System.arraycopy(bArr, i4, bArr2, i11, i10);
            this.f14272d += i10;
            return;
        }
        System.arraycopy(bArr, i4, bArr2, i11, i13);
        int i14 = i4 + i13;
        this.f14272d = i12;
        E1();
        int i15 = i10 - i13;
        if (i15 > i12) {
            this.f14273e.write(bArr, i14, i15);
        } else {
            System.arraycopy(bArr, i14, bArr2, 0, i15);
            this.f14272d = i15;
        }
    }

    public final void E1() {
        this.f14273e.write(this.f14270b, 0, this.f14272d);
        this.f14272d = 0;
    }

    @Override // com.google.android.gms.internal.ads.xo1
    public final void F(int i4, int i10) {
        s1((i4 << 3) | i10);
    }

    public final void F1(int i4) {
        int i10 = this.f14272d;
        int i11 = i10 + 1;
        int i12 = i4 & (-128);
        byte[] bArr = this.f14270b;
        if (i12 == 0) {
            bArr[i10] = (byte) i4;
            this.f14272d = i11;
            return;
        }
        int i13 = i10 + 2;
        bArr[i10] = (byte) (i4 | 128);
        int i14 = i4 >>> 7;
        if ((i14 & (-128)) == 0) {
            bArr[i11] = (byte) i14;
            this.f14272d = i13;
            return;
        }
        int i15 = i10 + 3;
        bArr[i11] = (byte) (i14 | 128);
        int i16 = i4 >>> 14;
        if ((i16 & (-128)) == 0) {
            bArr[i13] = (byte) i16;
            this.f14272d = i15;
            return;
        }
        int i17 = i10 + 4;
        bArr[i13] = (byte) (i16 | 128);
        int i18 = i4 >>> 21;
        if ((i18 & (-128)) == 0) {
            bArr[i15] = (byte) i18;
            this.f14272d = i17;
        } else {
            bArr[i15] = (byte) (i18 | 128);
            bArr[i17] = (byte) (i4 >>> 28);
            this.f14272d = i10 + 5;
        }
    }

    @Override // com.google.android.gms.internal.ads.xo1
    public final void I(int i4, int i10) {
        K0(20);
        F1(i4 << 3);
        if (i10 >= 0) {
            F1(i10);
        } else {
            A1(i10);
        }
    }

    @Override // com.google.android.gms.internal.ads.xo1
    public final void K(int i4, int i10) {
        K0(20);
        F1(i4 << 3);
        F1(i10);
    }

    public final void K0(int i4) {
        if (this.f14271c - this.f14272d < i4) {
            E1();
        }
    }

    @Override // com.google.android.gms.internal.ads.xo1
    public final void Z0(int i4, int i10) {
        K0(14);
        F1((i4 << 3) | 5);
        B1(i10);
    }

    @Override // com.google.android.gms.internal.ads.xo1
    public final void a1(int i4, long j) {
        K0(20);
        F1(i4 << 3);
        A1(j);
    }

    @Override // com.google.android.gms.internal.ads.xo1
    public final int b0() {
        throw new UnsupportedOperationException("spaceLeft() can only be called on CodedOutputStreams that are writing to a flat array or ByteBuffer.");
    }

    @Override // com.google.android.gms.internal.ads.xo1
    public final void c1(int i4, long j) {
        K0(18);
        F1((i4 << 3) | 1);
        C1(j);
    }

    @Override // com.google.android.gms.internal.ads.xo1
    public final void e1(int i4, boolean z2) {
        K0(11);
        F1(i4 << 3);
        int i10 = this.f14272d;
        this.f14270b[i10] = z2 ? (byte) 1 : (byte) 0;
        this.f14272d = i10 + 1;
    }

    @Override // com.google.android.gms.internal.ads.xo1
    public final void h1(int i4, String str) throws IOException {
        s1((i4 << 3) | 2);
        y1(str);
    }

    @Override // com.google.android.gms.internal.ads.xo1
    public final void i1(int i4, qo1 qo1Var) {
        s1((i4 << 3) | 2);
        j1(qo1Var);
    }

    @Override // com.google.android.gms.internal.ads.xo1
    public final void j1(qo1 qo1Var) {
        s1(qo1Var.f());
        qo1Var.k(this);
    }

    @Override // com.google.android.gms.internal.ads.xo1
    public final void l1(int i4, byte[] bArr) throws IOException {
        s1(i4);
        D1(bArr, 0, i4);
    }

    @Override // com.google.android.gms.internal.ads.xo1
    public final void n1(ho1 ho1Var) {
        s1(((fp1) ho1Var).d(null));
        ((fp1) ho1Var).u(this);
    }

    @Override // com.google.android.gms.internal.ads.xo1
    public final void o1(byte b10) {
        if (this.f14272d == this.f14271c) {
            E1();
        }
        int i4 = this.f14272d;
        this.f14270b[i4] = b10;
        this.f14272d = i4 + 1;
    }

    @Override // com.google.android.gms.internal.ads.xo1
    public final void q1(int i4) {
        if (i4 >= 0) {
            s1(i4);
        } else {
            w1(i4);
        }
    }

    @Override // com.google.android.gms.internal.ads.xo1
    public final void s1(int i4) {
        K0(5);
        F1(i4);
    }

    @Override // com.google.android.gms.internal.ads.xo1
    public final void u1(int i4) {
        K0(4);
        B1(i4);
    }

    @Override // com.google.android.gms.internal.ads.xo1
    public final void w1(long j) {
        K0(10);
        A1(j);
    }

    @Override // com.google.android.gms.internal.ads.xo1
    public final void x1(long j) {
        K0(8);
        C1(j);
    }

    @Override // com.google.android.gms.internal.ads.xo1
    public final void y1(String str) throws IOException {
        int length = str.length() * 3;
        int iA = a4.a.a(length, 9, 352) >>> 6;
        int i4 = iA + length;
        int i10 = this.f14271c;
        if (i4 > i10) {
            byte[] bArr = new byte[length];
            int iC = wq1.c(str, bArr, 0, length);
            s1(iC);
            D1(bArr, 0, iC);
            return;
        }
        if (i4 > i10 - this.f14272d) {
            E1();
        }
        int iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(str.length()) * 9;
        int i11 = this.f14272d;
        int i12 = (352 - iNumberOfLeadingZeros) >>> 6;
        byte[] bArr2 = this.f14270b;
        try {
            if (i12 == iA) {
                int i13 = i11 + i12;
                this.f14272d = i13;
                int iC2 = wq1.c(str, bArr2, i13, i10 - i13);
                this.f14272d = i11;
                F1((iC2 - i11) - i12);
                this.f14272d = iC2;
            } else {
                int iB = wq1.b(str);
                F1(iB);
                this.f14272d = wq1.c(str, bArr2, this.f14272d, iB);
            }
        } catch (ArrayIndexOutOfBoundsException e10) {
            throw new androidx.datastore.preferences.protobuf.l(e10);
        }
    }
}
