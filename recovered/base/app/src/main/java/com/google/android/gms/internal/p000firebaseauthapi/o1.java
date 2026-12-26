package com.google.android.gms.internal.p000firebaseauthapi;

import androidx.datastore.preferences.protobuf.l;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o1 extends m1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f16679b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f16680c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f16681d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ByteArrayOutputStream f16682e;

    public o1(ByteArrayOutputStream byteArrayOutputStream, int i4) {
        this.f16682e = byteArrayOutputStream;
        if (i4 < 0) {
            throw new IllegalArgumentException("bufferSize must be >= 0");
        }
        int iMax = Math.max(i4, 20);
        this.f16679b = new byte[iMax];
        this.f16680c = iMax;
    }

    public final void A(int i4) {
        int i10 = this.f16681d;
        int i11 = i4 & (-128);
        byte[] bArr = this.f16679b;
        if (i11 == 0) {
            bArr[i10] = (byte) i4;
            this.f16681d = i10 + 1;
            return;
        }
        bArr[i10] = (byte) (i4 | 128);
        int i12 = i4 >>> 7;
        if ((i12 & (-128)) == 0) {
            bArr[i10 + 1] = (byte) i12;
            this.f16681d = i10 + 2;
            return;
        }
        bArr[i10 + 1] = (byte) (i12 | 128);
        int i13 = i4 >>> 14;
        if ((i13 & (-128)) == 0) {
            bArr[i10 + 2] = (byte) i13;
            this.f16681d = i10 + 3;
            return;
        }
        bArr[i10 + 2] = (byte) (i13 | 128);
        int i14 = i4 >>> 21;
        if ((i14 & (-128)) == 0) {
            bArr[i10 + 3] = (byte) i14;
            this.f16681d = i10 + 4;
        } else {
            bArr[i10 + 3] = (byte) (i14 | 128);
            bArr[i10 + 4] = (byte) (i4 >>> 28);
            this.f16681d = i10 + 5;
        }
    }

    public final void B(int i4) throws IOException {
        if (this.f16680c - this.f16681d < i4) {
            w();
        }
    }

    public final void C(int i4, int i10) {
        A((i4 << 3) | i10);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.m1
    public final void a(byte b10) throws IOException {
        if (this.f16681d == this.f16680c) {
            w();
        }
        int i4 = this.f16681d;
        this.f16679b[i4] = b10;
        this.f16681d = i4 + 1;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.m1
    public final void b(int i4) throws IOException {
        B(4);
        y(i4);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.m1
    public final void c(int i4, int i10) throws IOException {
        B(14);
        C(i4, 5);
        y(i10);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.m1
    public final void d(int i4, long j) throws IOException {
        B(18);
        C(i4, 1);
        x(j);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.m1
    public final void e(int i4, f1 f1Var) throws IOException {
        q(i4, 2);
        p(f1Var.b());
        f1Var.k(this);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.m1
    public final void f(int i4, String str) throws IOException {
        q(i4, 2);
        int length = str.length() * 3;
        int iR = m1.r(length);
        int i10 = iR + length;
        int i11 = this.f16680c;
        if (i10 > i11) {
            byte[] bArr = new byte[length];
            int iD = b8.d(str, bArr, 0, length);
            p(iD);
            v(bArr, 0, iD);
            return;
        }
        if (i10 > i11 - this.f16681d) {
            w();
        }
        int iR2 = m1.r(str.length());
        int i12 = this.f16681d;
        byte[] bArr2 = this.f16679b;
        try {
            if (iR2 != iR) {
                int iC = b8.c(str);
                A(iC);
                this.f16681d = b8.d(str, bArr2, this.f16681d, iC);
            } else {
                int i13 = i12 + iR2;
                this.f16681d = i13;
                int iD2 = b8.d(str, bArr2, i13, i11 - i13);
                this.f16681d = i12;
                A((iD2 - i12) - iR2);
                this.f16681d = iD2;
            }
        } catch (ArrayIndexOutOfBoundsException e10) {
            throw new l(e10);
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.m1
    public final void g(int i4, boolean z2) throws IOException {
        B(11);
        C(i4, 0);
        byte b10 = z2 ? (byte) 1 : (byte) 0;
        int i10 = this.f16681d;
        this.f16679b[i10] = b10;
        this.f16681d = i10 + 1;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.m1
    public final void h(long j) throws IOException {
        B(8);
        x(j);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.m1
    public final void i(byte[] bArr, int i4, int i10) throws IOException {
        v(bArr, i4, i10);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.m1
    public final void j(int i4) throws IOException {
        if (i4 >= 0) {
            p(i4);
        } else {
            m(i4);
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.m1
    public final void k(int i4, int i10) throws IOException {
        B(20);
        C(i4, 0);
        if (i10 >= 0) {
            A(i10);
        } else {
            z(i10);
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.m1
    public final void l(int i4, long j) throws IOException {
        B(20);
        C(i4, 0);
        z(j);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.m1
    public final void m(long j) throws IOException {
        B(10);
        z(j);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.m1
    public final void p(int i4) throws IOException {
        B(5);
        A(i4);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.m1
    public final void q(int i4, int i10) throws IOException {
        p((i4 << 3) | i10);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.m1
    public final void t(int i4, int i10) throws IOException {
        B(20);
        C(i4, 0);
        A(i10);
    }

    public final void v(byte[] bArr, int i4, int i10) throws IOException {
        int i11 = this.f16681d;
        int i12 = this.f16680c;
        int i13 = i12 - i11;
        byte[] bArr2 = this.f16679b;
        if (i13 >= i10) {
            System.arraycopy(bArr, i4, bArr2, i11, i10);
            this.f16681d += i10;
            return;
        }
        System.arraycopy(bArr, i4, bArr2, i11, i13);
        int i14 = i4 + i13;
        int i15 = i10 - i13;
        this.f16681d = i12;
        w();
        if (i15 > i12) {
            this.f16682e.write(bArr, i14, i15);
        } else {
            System.arraycopy(bArr, i14, bArr2, 0, i15);
            this.f16681d = i15;
        }
    }

    public final void w() throws IOException {
        this.f16682e.write(this.f16679b, 0, this.f16681d);
        this.f16681d = 0;
    }

    public final void x(long j) {
        int i4 = this.f16681d;
        byte[] bArr = this.f16679b;
        bArr[i4] = (byte) j;
        bArr[i4 + 1] = (byte) (j >> 8);
        bArr[i4 + 2] = (byte) (j >> 16);
        bArr[i4 + 3] = (byte) (j >> 24);
        bArr[i4 + 4] = (byte) (j >> 32);
        bArr[i4 + 5] = (byte) (j >> 40);
        bArr[i4 + 6] = (byte) (j >> 48);
        bArr[i4 + 7] = (byte) (j >> 56);
        this.f16681d = i4 + 8;
    }

    public final void y(int i4) {
        int i10 = this.f16681d;
        byte[] bArr = this.f16679b;
        bArr[i10] = (byte) i4;
        bArr[i10 + 1] = (byte) (i4 >> 8);
        bArr[i10 + 2] = (byte) (i4 >> 16);
        bArr[i10 + 3] = i4 >> 24;
        this.f16681d = i10 + 4;
    }

    public final void z(long j) {
        int i4 = this.f16681d;
        long j10 = j & (-128);
        byte[] bArr = this.f16679b;
        if (j10 == 0) {
            bArr[i4] = (byte) j;
            this.f16681d = i4 + 1;
            return;
        }
        bArr[i4] = (byte) (((int) j) | 128);
        long j11 = j >>> 7;
        if ((j11 & (-128)) == 0) {
            bArr[i4 + 1] = (byte) j11;
            this.f16681d = i4 + 2;
            return;
        }
        bArr[i4 + 1] = (byte) (((int) j11) | 128);
        long j12 = j >>> 14;
        if ((j12 & (-128)) == 0) {
            bArr[i4 + 2] = (byte) j12;
            this.f16681d = i4 + 3;
            return;
        }
        bArr[i4 + 2] = (byte) (((int) j12) | 128);
        long j13 = j >>> 21;
        if ((j13 & (-128)) == 0) {
            bArr[i4 + 3] = (byte) j13;
            this.f16681d = i4 + 4;
            return;
        }
        bArr[i4 + 3] = (byte) (((int) j13) | 128);
        long j14 = j >>> 28;
        if ((j14 & (-128)) == 0) {
            bArr[i4 + 4] = (byte) j14;
            this.f16681d = i4 + 5;
            return;
        }
        bArr[i4 + 4] = (byte) (((int) j14) | 128);
        long j15 = j >>> 35;
        if ((j15 & (-128)) == 0) {
            bArr[i4 + 5] = (byte) j15;
            this.f16681d = i4 + 6;
            return;
        }
        bArr[i4 + 5] = (byte) (((int) j15) | 128);
        long j16 = j >>> 42;
        if ((j16 & (-128)) == 0) {
            bArr[i4 + 6] = (byte) j16;
            this.f16681d = i4 + 7;
            return;
        }
        bArr[i4 + 6] = (byte) (((int) j16) | 128);
        long j17 = j >>> 49;
        if ((j17 & (-128)) == 0) {
            bArr[i4 + 7] = (byte) j17;
            this.f16681d = i4 + 8;
            return;
        }
        bArr[i4 + 7] = (byte) (((int) j17) | 128);
        long j18 = j >>> 56;
        if (((-128) & j18) == 0) {
            bArr[i4 + 8] = (byte) j18;
            this.f16681d = i4 + 9;
        } else {
            bArr[i4 + 8] = (byte) (((int) j18) | 128);
            bArr[i4 + 9] = (byte) (j >>> 63);
            this.f16681d = i4 + 10;
        }
    }
}
