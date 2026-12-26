package com.google.android.gms.internal.measurement;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u0 extends w0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f17675e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f17676f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f17677g;

    public u0(byte[] bArr, int i4) {
        int length = bArr.length;
        if (((length - i4) | i4) < 0) {
            Locale locale = Locale.US;
            throw new IllegalArgumentException(com.google.android.recaptcha.internal.a.k("Array range is invalid. Buffer.length=", length, i4, ", offset=0, length="));
        }
        this.f17675e = bArr;
        this.f17677g = 0;
        this.f17676f = i4;
    }

    @Override // com.google.android.gms.internal.measurement.w0
    public final void A(r0 r0Var) throws androidx.datastore.preferences.protobuf.l {
        F(r0Var.b());
        r0Var.f(this);
    }

    @Override // com.google.android.gms.internal.measurement.w0
    public final void B(int i4, byte[] bArr) throws androidx.datastore.preferences.protobuf.l {
        F(i4);
        K(bArr, 0, i4);
    }

    @Override // com.google.android.gms.internal.measurement.w0
    public final void C(l0 l0Var) throws androidx.datastore.preferences.protobuf.l {
        f1 f1Var = (f1) l0Var;
        F(f1Var.m());
        f1Var.f(this);
    }

    @Override // com.google.android.gms.internal.measurement.w0
    public final void D(byte b10) throws androidx.datastore.preferences.protobuf.l {
        int i4 = this.f17677g;
        try {
            int i10 = i4 + 1;
            try {
                this.f17675e[i4] = b10;
                this.f17677g = i10;
            } catch (IndexOutOfBoundsException e10) {
                e = e10;
                i4 = i10;
                throw new androidx.datastore.preferences.protobuf.l(i4, this.f17676f, 1, e, 6);
            }
        } catch (IndexOutOfBoundsException e11) {
            e = e11;
        }
    }

    @Override // com.google.android.gms.internal.measurement.w0
    public final void E(int i4) throws androidx.datastore.preferences.protobuf.l {
        if (i4 >= 0) {
            F(i4);
        } else {
            H(i4);
        }
    }

    @Override // com.google.android.gms.internal.measurement.w0
    public final void F(int i4) throws androidx.datastore.preferences.protobuf.l {
        int i10;
        int i11 = this.f17677g;
        while (true) {
            int i12 = i4 & (-128);
            byte[] bArr = this.f17675e;
            if (i12 == 0) {
                i10 = i11 + 1;
                bArr[i11] = (byte) i4;
                this.f17677g = i10;
                return;
            } else {
                i10 = i11 + 1;
                try {
                    bArr[i11] = (byte) (i4 | 128);
                    i4 >>>= 7;
                    i11 = i10;
                } catch (IndexOutOfBoundsException e10) {
                    throw new androidx.datastore.preferences.protobuf.l(i10, this.f17676f, 1, e10, 6);
                }
            }
            throw new androidx.datastore.preferences.protobuf.l(i10, this.f17676f, 1, e10, 6);
        }
    }

    @Override // com.google.android.gms.internal.measurement.w0
    public final void G(int i4) throws androidx.datastore.preferences.protobuf.l {
        int i10 = this.f17677g;
        try {
            byte[] bArr = this.f17675e;
            bArr[i10] = (byte) i4;
            bArr[i10 + 1] = (byte) (i4 >> 8);
            bArr[i10 + 2] = (byte) (i4 >> 16);
            bArr[i10 + 3] = (byte) (i4 >> 24);
            this.f17677g = i10 + 4;
        } catch (IndexOutOfBoundsException e10) {
            throw new androidx.datastore.preferences.protobuf.l(i10, this.f17676f, 4, e10, 6);
        }
    }

    @Override // com.google.android.gms.internal.measurement.w0
    public final void H(long j) throws androidx.datastore.preferences.protobuf.l {
        int i4;
        int i10 = this.f17677g;
        int i11 = this.f17676f;
        byte[] bArr = this.f17675e;
        if (!w0.f17743d || i11 - i10 < 10) {
            long j10 = j;
            while ((j10 & (-128)) != 0) {
                int i12 = i10 + 1;
                try {
                    bArr[i10] = (byte) (((int) j10) | 128);
                    j10 >>>= 7;
                    i10 = i12;
                } catch (IndexOutOfBoundsException e10) {
                    e = e10;
                    i4 = i12;
                    throw new androidx.datastore.preferences.protobuf.l(i4, i11, 1, e, 6);
                }
            }
            i4 = i10 + 1;
            try {
                bArr[i10] = (byte) j10;
            } catch (IndexOutOfBoundsException e11) {
                e = e11;
                throw new androidx.datastore.preferences.protobuf.l(i4, i11, 1, e, 6);
            }
        } else {
            long j11 = j;
            while ((j11 & (-128)) != 0) {
                v2.k(bArr, i10, (byte) (((int) j11) | 128));
                j11 >>>= 7;
                i10++;
            }
            i4 = i10 + 1;
            v2.k(bArr, i10, (byte) j11);
        }
        this.f17677g = i4;
    }

    @Override // com.google.android.gms.internal.measurement.w0
    public final void I(long j) throws androidx.datastore.preferences.protobuf.l {
        int i4 = this.f17677g;
        try {
            byte[] bArr = this.f17675e;
            bArr[i4] = (byte) j;
            bArr[i4 + 1] = (byte) (j >> 8);
            bArr[i4 + 2] = (byte) (j >> 16);
            bArr[i4 + 3] = (byte) (j >> 24);
            bArr[i4 + 4] = (byte) (j >> 32);
            bArr[i4 + 5] = (byte) (j >> 40);
            bArr[i4 + 6] = (byte) (j >> 48);
            bArr[i4 + 7] = (byte) (j >> 56);
            this.f17677g = i4 + 8;
        } catch (IndexOutOfBoundsException e10) {
            throw new androidx.datastore.preferences.protobuf.l(i4, this.f17676f, 8, e10, 6);
        }
    }

    @Override // com.google.android.gms.internal.measurement.w0
    public final void J(String str) throws androidx.datastore.preferences.protobuf.l {
        int i4 = this.f17677g;
        try {
            int iP = w0.p(str.length() * 3);
            int iP2 = w0.p(str.length());
            byte[] bArr = this.f17675e;
            if (iP2 != iP) {
                F(x2.b(str));
                int i10 = this.f17677g;
                this.f17677g = x2.c(str, bArr, i10, bArr.length - i10);
            } else {
                int i11 = i4 + iP2;
                this.f17677g = i11;
                int iC = x2.c(str, bArr, i11, bArr.length - i11);
                this.f17677g = i4;
                F((iC - i4) - iP2);
                this.f17677g = iC;
            }
        } catch (IndexOutOfBoundsException e10) {
            throw new androidx.datastore.preferences.protobuf.l(e10);
        }
    }

    public final void K(byte[] bArr, int i4, int i10) throws androidx.datastore.preferences.protobuf.l {
        try {
            System.arraycopy(bArr, i4, this.f17675e, this.f17677g, i10);
            this.f17677g += i10;
        } catch (IndexOutOfBoundsException e10) {
            throw new androidx.datastore.preferences.protobuf.l(this.f17677g, this.f17676f, i10, e10, 6);
        }
    }

    public final int L() {
        return this.f17676f - this.f17677g;
    }

    @Override // com.google.android.gms.internal.measurement.qg
    public final void d(byte[] bArr, int i4, int i10) throws androidx.datastore.preferences.protobuf.l {
        K(bArr, i4, i10);
    }

    @Override // com.google.android.gms.internal.measurement.w0
    public final void r(int i4, int i10) throws androidx.datastore.preferences.protobuf.l {
        F((i4 << 3) | i10);
    }

    @Override // com.google.android.gms.internal.measurement.w0
    public final void s(int i4, int i10) throws androidx.datastore.preferences.protobuf.l {
        F(i4 << 3);
        E(i10);
    }

    @Override // com.google.android.gms.internal.measurement.w0
    public final void t(int i4, int i10) throws androidx.datastore.preferences.protobuf.l {
        F(i4 << 3);
        F(i10);
    }

    @Override // com.google.android.gms.internal.measurement.w0
    public final void u(int i4, int i10) throws androidx.datastore.preferences.protobuf.l {
        F((i4 << 3) | 5);
        G(i10);
    }

    @Override // com.google.android.gms.internal.measurement.w0
    public final void v(int i4, long j) throws androidx.datastore.preferences.protobuf.l {
        F(i4 << 3);
        H(j);
    }

    @Override // com.google.android.gms.internal.measurement.w0
    public final void w(int i4, long j) throws androidx.datastore.preferences.protobuf.l {
        F((i4 << 3) | 1);
        I(j);
    }

    @Override // com.google.android.gms.internal.measurement.w0
    public final void x(int i4, boolean z2) throws androidx.datastore.preferences.protobuf.l {
        F(i4 << 3);
        D(z2 ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.android.gms.internal.measurement.w0
    public final void y(int i4, String str) throws androidx.datastore.preferences.protobuf.l {
        F((i4 << 3) | 2);
        J(str);
    }

    @Override // com.google.android.gms.internal.measurement.w0
    public final void z(int i4, r0 r0Var) throws androidx.datastore.preferences.protobuf.l {
        F((i4 << 3) | 2);
        A(r0Var);
    }
}
