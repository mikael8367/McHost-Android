package com.google.android.gms.internal.ads;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class vo1 extends xo1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f13957b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f13958c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f13959d;

    public vo1(byte[] bArr, int i4) {
        int length = bArr.length;
        if (((length - i4) | i4) < 0) {
            Locale locale = Locale.US;
            throw new IllegalArgumentException(com.google.android.recaptcha.internal.a.k("Array range is invalid. Buffer.length=", length, i4, ", offset=0, length="));
        }
        this.f13957b = bArr;
        this.f13959d = 0;
        this.f13958c = i4;
    }

    public final void A1(byte[] bArr, int i4, int i10) throws androidx.datastore.preferences.protobuf.l {
        try {
            System.arraycopy(bArr, i4, this.f13957b, this.f13959d, i10);
            this.f13959d += i10;
        } catch (IndexOutOfBoundsException e10) {
            throw new androidx.datastore.preferences.protobuf.l(this.f13959d, this.f13958c, i10, e10, 2);
        }
    }

    @Override // com.google.android.gms.internal.ads.xo1
    public final void D(byte[] bArr, int i4, int i10) throws androidx.datastore.preferences.protobuf.l {
        A1(bArr, i4, i10);
    }

    @Override // com.google.android.gms.internal.ads.xo1
    public final void F(int i4, int i10) throws androidx.datastore.preferences.protobuf.l {
        s1((i4 << 3) | i10);
    }

    @Override // com.google.android.gms.internal.ads.xo1
    public final void I(int i4, int i10) throws androidx.datastore.preferences.protobuf.l {
        s1(i4 << 3);
        q1(i10);
    }

    @Override // com.google.android.gms.internal.ads.xo1
    public final void K(int i4, int i10) throws androidx.datastore.preferences.protobuf.l {
        s1(i4 << 3);
        s1(i10);
    }

    @Override // com.google.android.gms.internal.ads.xo1
    public final void Z0(int i4, int i10) throws androidx.datastore.preferences.protobuf.l {
        s1((i4 << 3) | 5);
        u1(i10);
    }

    @Override // com.google.android.gms.internal.ads.xo1
    public final void a1(int i4, long j) throws androidx.datastore.preferences.protobuf.l {
        s1(i4 << 3);
        w1(j);
    }

    @Override // com.google.android.gms.internal.ads.xo1
    public final int b0() {
        return this.f13958c - this.f13959d;
    }

    @Override // com.google.android.gms.internal.ads.xo1
    public final void c1(int i4, long j) throws androidx.datastore.preferences.protobuf.l {
        s1((i4 << 3) | 1);
        x1(j);
    }

    @Override // com.google.android.gms.internal.ads.xo1
    public final void e1(int i4, boolean z2) throws androidx.datastore.preferences.protobuf.l {
        s1(i4 << 3);
        o1(z2 ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.android.gms.internal.ads.xo1
    public final void h1(int i4, String str) throws androidx.datastore.preferences.protobuf.l {
        s1((i4 << 3) | 2);
        y1(str);
    }

    @Override // com.google.android.gms.internal.ads.xo1
    public final void i1(int i4, qo1 qo1Var) throws androidx.datastore.preferences.protobuf.l {
        s1((i4 << 3) | 2);
        j1(qo1Var);
    }

    @Override // com.google.android.gms.internal.ads.xo1
    public final void j1(qo1 qo1Var) throws androidx.datastore.preferences.protobuf.l {
        s1(qo1Var.f());
        qo1Var.k(this);
    }

    @Override // com.google.android.gms.internal.ads.xo1
    public final void l1(int i4, byte[] bArr) throws androidx.datastore.preferences.protobuf.l {
        s1(i4);
        A1(bArr, 0, i4);
    }

    @Override // com.google.android.gms.internal.ads.xo1
    public final void n1(ho1 ho1Var) throws androidx.datastore.preferences.protobuf.l {
        s1(((fp1) ho1Var).d(null));
        ((fp1) ho1Var).u(this);
    }

    @Override // com.google.android.gms.internal.ads.xo1
    public final void o1(byte b10) throws androidx.datastore.preferences.protobuf.l {
        int i4 = this.f13959d;
        try {
            int i10 = i4 + 1;
            try {
                this.f13957b[i4] = b10;
                this.f13959d = i10;
            } catch (IndexOutOfBoundsException e10) {
                e = e10;
                i4 = i10;
                throw new androidx.datastore.preferences.protobuf.l(i4, this.f13958c, 1, e, 2);
            }
        } catch (IndexOutOfBoundsException e11) {
            e = e11;
        }
    }

    @Override // com.google.android.gms.internal.ads.xo1
    public final void q1(int i4) throws androidx.datastore.preferences.protobuf.l {
        IndexOutOfBoundsException indexOutOfBoundsException;
        if (i4 >= 0) {
            s1(i4);
            return;
        }
        int i10 = this.f13959d;
        try {
            byte[] bArr = this.f13957b;
            long j = i4;
            int i11 = i10 + 1;
            try {
                bArr[i10] = (byte) (((int) j) | 128);
                int i12 = i10 + 2;
                try {
                    bArr[i11] = (byte) (((int) (j >>> 7)) | 128);
                    int i13 = i10 + 3;
                    bArr[i12] = (byte) (((int) (j >>> 14)) | 128);
                    i12 = i10 + 4;
                    bArr[i13] = (byte) (((int) (j >>> 21)) | 128);
                    int i14 = i10 + 5;
                    bArr[i12] = (byte) (((int) (j >>> 28)) | 128);
                    int i15 = i10 + 6;
                    try {
                        bArr[i14] = -1;
                        int i16 = i10 + 7;
                        bArr[i15] = -1;
                        i15 = i10 + 8;
                        bArr[i16] = -1;
                        i11 = i10 + 9;
                        bArr[i15] = -1;
                        i10 += 10;
                        bArr[i11] = 1;
                        this.f13959d = i10;
                    } catch (IndexOutOfBoundsException e10) {
                        indexOutOfBoundsException = e10;
                        i10 = i15;
                        throw new androidx.datastore.preferences.protobuf.l(i10, this.f13958c, 10, indexOutOfBoundsException, 2);
                    }
                } catch (IndexOutOfBoundsException e11) {
                    indexOutOfBoundsException = e11;
                    i10 = i12;
                }
            } catch (IndexOutOfBoundsException e12) {
                i10 = i11;
                indexOutOfBoundsException = e12;
            }
        } catch (IndexOutOfBoundsException e13) {
            indexOutOfBoundsException = e13;
        }
    }

    @Override // com.google.android.gms.internal.ads.xo1
    public final void s1(int i4) throws androidx.datastore.preferences.protobuf.l {
        IndexOutOfBoundsException indexOutOfBoundsException;
        int i10 = this.f13959d;
        int i11 = i4 & (-128);
        byte[] bArr = this.f13957b;
        try {
            if (i11 == 0) {
                int i12 = i10 + 1;
                bArr[i10] = (byte) i4;
                this.f13959d = i12;
                return;
            }
            int i13 = i10 + 1;
            bArr[i10] = (byte) (i4 | 128);
            int i14 = i4 >>> 7;
            try {
                if ((i14 & (-128)) == 0) {
                    int i15 = i10 + 2;
                    bArr[i13] = (byte) i14;
                    this.f13959d = i15;
                    return;
                }
                int i16 = i10 + 2;
                try {
                    bArr[i13] = (byte) (i14 | 128);
                    int i17 = i4 >>> 14;
                    if ((i17 & (-128)) == 0) {
                        int i18 = i10 + 3;
                        bArr[i16] = (byte) i17;
                        this.f13959d = i18;
                        return;
                    }
                    int i19 = i10 + 3;
                    try {
                        bArr[i16] = (byte) (i17 | 128);
                        int i20 = i4 >>> 21;
                        if ((i20 & (-128)) == 0) {
                            int i21 = i10 + 4;
                            bArr[i19] = (byte) i20;
                            this.f13959d = i21;
                            return;
                        } else {
                            i16 = i10 + 4;
                            bArr[i19] = (byte) (i20 | 128);
                            int i22 = i10 + 5;
                            bArr[i16] = (byte) (i4 >>> 28);
                            this.f13959d = i22;
                            return;
                        }
                    } catch (IndexOutOfBoundsException e10) {
                        indexOutOfBoundsException = e10;
                        i11 = i19;
                    }
                } catch (IndexOutOfBoundsException e11) {
                    indexOutOfBoundsException = e11;
                    i11 = i16;
                }
                throw new androidx.datastore.preferences.protobuf.l(i11, this.f13958c, 1, indexOutOfBoundsException, 2);
            } catch (IndexOutOfBoundsException e12) {
                i11 = i4;
                indexOutOfBoundsException = e12;
            }
        } catch (IndexOutOfBoundsException e13) {
            indexOutOfBoundsException = e13;
        }
    }

    @Override // com.google.android.gms.internal.ads.xo1
    public final void u1(int i4) throws androidx.datastore.preferences.protobuf.l {
        int i10 = this.f13959d;
        try {
            byte[] bArr = this.f13957b;
            bArr[i10] = (byte) i4;
            bArr[i10 + 1] = (byte) (i4 >> 8);
            bArr[i10 + 2] = (byte) (i4 >> 16);
            bArr[i10 + 3] = (byte) (i4 >> 24);
            this.f13959d = i10 + 4;
        } catch (IndexOutOfBoundsException e10) {
            throw new androidx.datastore.preferences.protobuf.l(i10, this.f13958c, 4, e10, 2);
        }
    }

    @Override // com.google.android.gms.internal.ads.xo1
    public final void w1(long j) throws androidx.datastore.preferences.protobuf.l {
        long j10 = j & (-128);
        int i4 = this.f13959d;
        byte[] bArr = this.f13957b;
        try {
            if (j10 == 0) {
                bArr[i4] = (byte) j;
                this.f13959d = i4 + 1;
                return;
            }
            bArr[i4] = (byte) (((int) j) | 128);
            int i10 = i4 + 1;
            long j11 = j >>> 7;
            long j12 = j11 & (-128);
            int i11 = (int) j11;
            if (j12 == 0) {
                bArr[i10] = (byte) i11;
                this.f13959d = i4 + 2;
                return;
            }
            bArr[i10] = (byte) (i11 | 128);
            int i12 = i4 + 2;
            long j13 = j >>> 14;
            long j14 = j13 & (-128);
            int i13 = (int) j13;
            if (j14 == 0) {
                bArr[i12] = (byte) i13;
                this.f13959d = i4 + 3;
                return;
            }
            bArr[i12] = (byte) (i13 | 128);
            int i14 = i4 + 3;
            long j15 = j >>> 21;
            long j16 = j15 & (-128);
            int i15 = (int) j15;
            if (j16 == 0) {
                bArr[i14] = (byte) i15;
                this.f13959d = i4 + 4;
                return;
            }
            bArr[i14] = (byte) (i15 | 128);
            int i16 = i4 + 4;
            long j17 = j >>> 28;
            long j18 = j17 & (-128);
            int i17 = (int) j17;
            if (j18 == 0) {
                bArr[i16] = (byte) i17;
                this.f13959d = i4 + 5;
                return;
            }
            bArr[i16] = (byte) (i17 | 128);
            int i18 = i4 + 5;
            long j19 = j >>> 35;
            long j20 = j19 & (-128);
            int i19 = (int) j19;
            if (j20 == 0) {
                bArr[i18] = (byte) i19;
                this.f13959d = i4 + 6;
                return;
            }
            bArr[i18] = (byte) (i19 | 128);
            int i20 = i4 + 6;
            long j21 = j >>> 42;
            long j22 = j21 & (-128);
            int i21 = (int) j21;
            if (j22 == 0) {
                bArr[i20] = (byte) i21;
                this.f13959d = i4 + 7;
                return;
            }
            bArr[i20] = (byte) (i21 | 128);
            int i22 = i4 + 7;
            long j23 = j >>> 49;
            long j24 = j23 & (-128);
            int i23 = (int) j23;
            if (j24 == 0) {
                bArr[i22] = (byte) i23;
                this.f13959d = i4 + 8;
                return;
            }
            bArr[i22] = (byte) (i23 | 128);
            int i24 = i4 + 8;
            long j25 = j >>> 56;
            int i25 = (int) j25;
            if (((-128) & j25) == 0) {
                bArr[i24] = (byte) i25;
                this.f13959d = i4 + 9;
            } else {
                bArr[i24] = (byte) (i25 | 128);
                bArr[i4 + 9] = (byte) (j >>> 63);
                this.f13959d = i4 + 10;
            }
        } catch (IndexOutOfBoundsException e10) {
            throw new androidx.datastore.preferences.protobuf.l(i4, this.f13958c, 1, e10, 2);
        }
    }

    @Override // com.google.android.gms.internal.ads.xo1
    public final void x1(long j) throws androidx.datastore.preferences.protobuf.l {
        int i4 = this.f13959d;
        try {
            byte[] bArr = this.f13957b;
            bArr[i4] = (byte) j;
            bArr[i4 + 1] = (byte) (j >> 8);
            bArr[i4 + 2] = (byte) (j >> 16);
            bArr[i4 + 3] = (byte) (j >> 24);
            bArr[i4 + 4] = (byte) (j >> 32);
            bArr[i4 + 5] = (byte) (j >> 40);
            bArr[i4 + 6] = (byte) (j >> 48);
            bArr[i4 + 7] = (byte) (j >> 56);
            this.f13959d = i4 + 8;
        } catch (IndexOutOfBoundsException e10) {
            throw new androidx.datastore.preferences.protobuf.l(i4, this.f13958c, 8, e10, 2);
        }
    }

    @Override // com.google.android.gms.internal.ads.xo1
    public final void y1(String str) throws androidx.datastore.preferences.protobuf.l {
        int i4 = wq1.f14288a;
        int i10 = this.f13959d;
        try {
            int iNumberOfLeadingZeros = (352 - (Integer.numberOfLeadingZeros(str.length()) * 9)) >>> 6;
            int i11 = i10 + iNumberOfLeadingZeros;
            this.f13959d = i11;
            byte[] bArr = this.f13957b;
            int iC = (wq1.c(str, bArr, i11, bArr.length - i11) - i10) - iNumberOfLeadingZeros;
            int iNumberOfLeadingZeros2 = (352 - (Integer.numberOfLeadingZeros(iC) * 9)) >>> 6;
            if (iNumberOfLeadingZeros2 != iNumberOfLeadingZeros) {
                System.arraycopy(bArr, i11, bArr, i10 + iNumberOfLeadingZeros2, iC);
            }
            this.f13959d = i10;
            s1(iC);
            this.f13959d = i10 + iNumberOfLeadingZeros2 + iC;
        } catch (IndexOutOfBoundsException e10) {
            throw new androidx.datastore.preferences.protobuf.l(e10);
        }
    }
}
