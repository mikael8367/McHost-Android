package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v0 extends w0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f17696e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f17697f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f17698g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final OutputStream f17699h;

    public v0(OutputStream outputStream, int i4) {
        if (outputStream == null) {
            throw new NullPointerException("out");
        }
        this.f17699h = outputStream;
        if (i4 < 0) {
            throw new IllegalArgumentException("bufferSize must be >= 0");
        }
        byte[] bArr = new byte[Math.max(i4, 20)];
        this.f17696e = bArr;
        this.f17697f = bArr.length;
    }

    @Override // com.google.android.gms.internal.measurement.w0
    public final void A(r0 r0Var) {
        F(r0Var.b());
        r0Var.f(this);
    }

    @Override // com.google.android.gms.internal.measurement.w0
    public final void B(int i4, byte[] bArr) throws IOException {
        F(i4);
        N(bArr, 0, i4);
    }

    @Override // com.google.android.gms.internal.measurement.w0
    public final void C(l0 l0Var) {
        f1 f1Var = (f1) l0Var;
        F(f1Var.m());
        f1Var.f(this);
    }

    @Override // com.google.android.gms.internal.measurement.w0
    public final void D(byte b10) {
        if (this.f17698g == this.f17697f) {
            P();
        }
        int i4 = this.f17698g;
        this.f17696e[i4] = b10;
        this.f17698g = i4 + 1;
    }

    @Override // com.google.android.gms.internal.measurement.w0
    public final void E(int i4) {
        if (i4 >= 0) {
            F(i4);
        } else {
            H(i4);
        }
    }

    @Override // com.google.android.gms.internal.measurement.w0
    public final void F(int i4) {
        O(5);
        Q(i4);
    }

    @Override // com.google.android.gms.internal.measurement.w0
    public final void G(int i4) {
        O(4);
        L(i4);
    }

    @Override // com.google.android.gms.internal.measurement.w0
    public final void H(long j) {
        O(10);
        K(j);
    }

    @Override // com.google.android.gms.internal.measurement.w0
    public final void I(long j) {
        O(8);
        M(j);
    }

    @Override // com.google.android.gms.internal.measurement.w0
    public final void J(String str) throws IOException {
        int length = str.length() * 3;
        int iP = w0.p(length);
        int i4 = iP + length;
        int i10 = this.f17697f;
        if (i4 > i10) {
            byte[] bArr = new byte[length];
            int iC = x2.c(str, bArr, 0, length);
            F(iC);
            N(bArr, 0, iC);
            return;
        }
        if (i4 > i10 - this.f17698g) {
            P();
        }
        int iP2 = w0.p(str.length());
        int i11 = this.f17698g;
        byte[] bArr2 = this.f17696e;
        try {
            if (iP2 == iP) {
                int i12 = i11 + iP2;
                this.f17698g = i12;
                int iC2 = x2.c(str, bArr2, i12, i10 - i12);
                this.f17698g = i11;
                Q((iC2 - i11) - iP2);
                this.f17698g = iC2;
            } else {
                int iB = x2.b(str);
                Q(iB);
                this.f17698g = x2.c(str, bArr2, this.f17698g, iB);
            }
        } catch (ArrayIndexOutOfBoundsException e10) {
            throw new androidx.datastore.preferences.protobuf.l(e10);
        }
    }

    public final void K(long j) {
        boolean z2 = w0.f17743d;
        byte[] bArr = this.f17696e;
        if (z2) {
            while (true) {
                int i4 = (int) j;
                if ((j & (-128)) == 0) {
                    int i10 = this.f17698g;
                    this.f17698g = i10 + 1;
                    v2.k(bArr, i10, (byte) i4);
                    return;
                } else {
                    int i11 = this.f17698g;
                    this.f17698g = i11 + 1;
                    v2.k(bArr, i11, (byte) (i4 | 128));
                    j >>>= 7;
                }
            }
        } else {
            while (true) {
                int i12 = (int) j;
                if ((j & (-128)) == 0) {
                    int i13 = this.f17698g;
                    this.f17698g = i13 + 1;
                    bArr[i13] = (byte) i12;
                    return;
                } else {
                    int i14 = this.f17698g;
                    this.f17698g = i14 + 1;
                    bArr[i14] = (byte) (i12 | 128);
                    j >>>= 7;
                }
            }
        }
    }

    public final void L(int i4) {
        int i10 = this.f17698g;
        byte[] bArr = this.f17696e;
        bArr[i10] = (byte) i4;
        bArr[i10 + 1] = (byte) (i4 >> 8);
        bArr[i10 + 2] = (byte) (i4 >> 16);
        bArr[i10 + 3] = (byte) (i4 >> 24);
        this.f17698g = i10 + 4;
    }

    public final void M(long j) {
        int i4 = this.f17698g;
        byte[] bArr = this.f17696e;
        bArr[i4] = (byte) j;
        bArr[i4 + 1] = (byte) (j >> 8);
        bArr[i4 + 2] = (byte) (j >> 16);
        bArr[i4 + 3] = (byte) (j >> 24);
        bArr[i4 + 4] = (byte) (j >> 32);
        bArr[i4 + 5] = (byte) (j >> 40);
        bArr[i4 + 6] = (byte) (j >> 48);
        bArr[i4 + 7] = (byte) (j >> 56);
        this.f17698g = i4 + 8;
    }

    public final void N(byte[] bArr, int i4, int i10) throws IOException {
        int i11 = this.f17698g;
        int i12 = this.f17697f;
        int i13 = i12 - i11;
        byte[] bArr2 = this.f17696e;
        if (i13 >= i10) {
            System.arraycopy(bArr, i4, bArr2, i11, i10);
            this.f17698g += i10;
            return;
        }
        System.arraycopy(bArr, i4, bArr2, i11, i13);
        int i14 = i4 + i13;
        this.f17698g = i12;
        P();
        int i15 = i10 - i13;
        if (i15 > i12) {
            this.f17699h.write(bArr, i14, i15);
        } else {
            System.arraycopy(bArr, i14, bArr2, 0, i15);
            this.f17698g = i15;
        }
    }

    public final void O(int i4) {
        if (this.f17697f - this.f17698g < i4) {
            P();
        }
    }

    public final void P() {
        this.f17699h.write(this.f17696e, 0, this.f17698g);
        this.f17698g = 0;
    }

    public final void Q(int i4) {
        boolean z2 = w0.f17743d;
        byte[] bArr = this.f17696e;
        if (z2) {
            while ((i4 & (-128)) != 0) {
                int i10 = this.f17698g;
                this.f17698g = i10 + 1;
                v2.k(bArr, i10, (byte) (i4 | 128));
                i4 >>>= 7;
            }
            int i11 = this.f17698g;
            this.f17698g = i11 + 1;
            v2.k(bArr, i11, (byte) i4);
            return;
        }
        while ((i4 & (-128)) != 0) {
            int i12 = this.f17698g;
            this.f17698g = i12 + 1;
            bArr[i12] = (byte) (i4 | 128);
            i4 >>>= 7;
        }
        int i13 = this.f17698g;
        this.f17698g = i13 + 1;
        bArr[i13] = (byte) i4;
    }

    @Override // com.google.android.gms.internal.measurement.qg
    public final void d(byte[] bArr, int i4, int i10) throws IOException {
        N(bArr, i4, i10);
    }

    @Override // com.google.android.gms.internal.measurement.w0
    public final void r(int i4, int i10) {
        F((i4 << 3) | i10);
    }

    @Override // com.google.android.gms.internal.measurement.w0
    public final void s(int i4, int i10) {
        O(20);
        Q(i4 << 3);
        if (i10 >= 0) {
            Q(i10);
        } else {
            K(i10);
        }
    }

    @Override // com.google.android.gms.internal.measurement.w0
    public final void t(int i4, int i10) {
        O(20);
        Q(i4 << 3);
        Q(i10);
    }

    @Override // com.google.android.gms.internal.measurement.w0
    public final void u(int i4, int i10) {
        O(14);
        Q((i4 << 3) | 5);
        L(i10);
    }

    @Override // com.google.android.gms.internal.measurement.w0
    public final void v(int i4, long j) {
        O(20);
        Q(i4 << 3);
        K(j);
    }

    @Override // com.google.android.gms.internal.measurement.w0
    public final void w(int i4, long j) {
        O(18);
        Q((i4 << 3) | 1);
        M(j);
    }

    @Override // com.google.android.gms.internal.measurement.w0
    public final void x(int i4, boolean z2) {
        O(11);
        Q(i4 << 3);
        int i10 = this.f17698g;
        this.f17696e[i10] = z2 ? (byte) 1 : (byte) 0;
        this.f17698g = i10 + 1;
    }

    @Override // com.google.android.gms.internal.measurement.w0
    public final void y(int i4, String str) throws IOException {
        F((i4 << 3) | 2);
        J(str);
    }

    @Override // com.google.android.gms.internal.measurement.w0
    public final void z(int i4, r0 r0Var) {
        F((i4 << 3) | 2);
        A(r0Var);
    }
}
