package com.google.android.gms.internal.p000firebaseauthapi;

import androidx.datastore.preferences.protobuf.l;
import com.google.android.recaptcha.internal.a;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l1 extends m1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f16587b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f16588c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f16589d;

    public l1(byte[] bArr, int i4) {
        if (((bArr.length - i4) | i4) < 0) {
            Locale locale = Locale.US;
            throw new IllegalArgumentException(a.k("Array range is invalid. Buffer.length=", bArr.length, i4, ", offset=0, length="));
        }
        this.f16587b = bArr;
        this.f16589d = 0;
        this.f16588c = i4;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.m1
    public final void a(byte b10) throws l {
        int i4 = this.f16589d;
        try {
            int i10 = i4 + 1;
            try {
                this.f16587b[i4] = b10;
                this.f16589d = i10;
            } catch (IndexOutOfBoundsException e10) {
                e = e10;
                i4 = i10;
                throw new l(i4, this.f16588c, 1, e);
            }
        } catch (IndexOutOfBoundsException e11) {
            e = e11;
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.m1
    public final void b(int i4) throws l {
        int i10 = this.f16589d;
        try {
            byte[] bArr = this.f16587b;
            bArr[i10] = (byte) i4;
            bArr[i10 + 1] = (byte) (i4 >> 8);
            bArr[i10 + 2] = (byte) (i4 >> 16);
            bArr[i10 + 3] = i4 >> 24;
            this.f16589d = i10 + 4;
        } catch (IndexOutOfBoundsException e10) {
            throw new l(i10, this.f16588c, 4, e10);
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.m1
    public final void c(int i4, int i10) throws l {
        q(i4, 5);
        b(i10);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.m1
    public final void d(int i4, long j) throws l {
        q(i4, 1);
        h(j);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.m1
    public final void e(int i4, f1 f1Var) throws l {
        q(i4, 2);
        p(f1Var.b());
        f1Var.k(this);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.m1
    public final void f(int i4, String str) throws l {
        q(i4, 2);
        int i10 = this.f16589d;
        try {
            int iR = m1.r(str.length() * 3);
            int iR2 = m1.r(str.length());
            byte[] bArr = this.f16587b;
            if (iR2 != iR) {
                p(b8.c(str));
                int i11 = this.f16589d;
                this.f16589d = b8.d(str, bArr, i11, bArr.length - i11);
            } else {
                int i12 = i10 + iR2;
                this.f16589d = i12;
                int iD = b8.d(str, bArr, i12, bArr.length - i12);
                this.f16589d = i10;
                p((iD - i10) - iR2);
                this.f16589d = iD;
            }
        } catch (IndexOutOfBoundsException e10) {
            throw new l(e10);
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.m1
    public final void g(int i4, boolean z2) throws l {
        q(i4, 0);
        a(z2 ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.m1
    public final void h(long j) throws l {
        int i4 = this.f16589d;
        try {
            byte[] bArr = this.f16587b;
            bArr[i4] = (byte) j;
            bArr[i4 + 1] = (byte) (j >> 8);
            bArr[i4 + 2] = (byte) (j >> 16);
            bArr[i4 + 3] = (byte) (j >> 24);
            bArr[i4 + 4] = (byte) (j >> 32);
            bArr[i4 + 5] = (byte) (j >> 40);
            bArr[i4 + 6] = (byte) (j >> 48);
            bArr[i4 + 7] = (byte) (j >> 56);
            this.f16589d = i4 + 8;
        } catch (IndexOutOfBoundsException e10) {
            throw new l(i4, this.f16588c, 8, e10);
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.m1
    public final void i(byte[] bArr, int i4, int i10) throws l {
        try {
            System.arraycopy(bArr, i4, this.f16587b, this.f16589d, i10);
            this.f16589d += i10;
        } catch (IndexOutOfBoundsException e10) {
            throw new l(this.f16589d, this.f16588c, i10, e10);
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.m1
    public final void j(int i4) throws l {
        if (i4 >= 0) {
            p(i4);
            return;
        }
        long j = i4;
        int i10 = this.f16589d;
        try {
            byte[] bArr = this.f16587b;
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
                        this.f16589d = i10;
                    } catch (IndexOutOfBoundsException e10) {
                        int i17 = i15;
                        e = e10;
                        i10 = i17;
                        throw new l(i10, this.f16588c, 10, e);
                    }
                } catch (IndexOutOfBoundsException e11) {
                    e = e11;
                    i10 = i12;
                }
            } catch (IndexOutOfBoundsException e12) {
                e = e12;
                i10 = i11;
            }
        } catch (IndexOutOfBoundsException e13) {
            e = e13;
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.m1
    public final void k(int i4, int i10) throws l {
        q(i4, 0);
        j(i10);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.m1
    public final void l(int i4, long j) throws l {
        q(i4, 0);
        m(j);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.m1
    public final void m(long j) throws l {
        int i4 = this.f16589d;
        long j10 = j & (-128);
        byte[] bArr = this.f16587b;
        try {
            if (j10 == 0) {
                bArr[i4] = (byte) j;
                this.f16589d = i4 + 1;
                return;
            }
            bArr[i4] = (byte) (((int) j) | 128);
            long j11 = j >>> 7;
            if ((j11 & (-128)) == 0) {
                bArr[i4 + 1] = (byte) j11;
                this.f16589d = i4 + 2;
                return;
            }
            bArr[i4 + 1] = (byte) (((int) j11) | 128);
            long j12 = j >>> 14;
            if ((j12 & (-128)) == 0) {
                bArr[i4 + 2] = (byte) j12;
                this.f16589d = i4 + 3;
                return;
            }
            bArr[i4 + 2] = (byte) (((int) j12) | 128);
            long j13 = j >>> 21;
            if ((j13 & (-128)) == 0) {
                bArr[i4 + 3] = (byte) j13;
                this.f16589d = i4 + 4;
                return;
            }
            bArr[i4 + 3] = (byte) (((int) j13) | 128);
            long j14 = j >>> 28;
            if ((j14 & (-128)) == 0) {
                bArr[i4 + 4] = (byte) j14;
                this.f16589d = i4 + 5;
                return;
            }
            bArr[i4 + 4] = (byte) (((int) j14) | 128);
            long j15 = j >>> 35;
            if ((j15 & (-128)) == 0) {
                bArr[i4 + 5] = (byte) j15;
                this.f16589d = i4 + 6;
                return;
            }
            bArr[i4 + 5] = (byte) (((int) j15) | 128);
            long j16 = j >>> 42;
            if ((j16 & (-128)) == 0) {
                bArr[i4 + 6] = (byte) j16;
                this.f16589d = i4 + 7;
                return;
            }
            bArr[i4 + 6] = (byte) (((int) j16) | 128);
            long j17 = j >>> 49;
            if ((j17 & (-128)) == 0) {
                bArr[i4 + 7] = (byte) j17;
                this.f16589d = i4 + 8;
                return;
            }
            bArr[i4 + 7] = (byte) (((int) j17) | 128);
            long j18 = j >>> 56;
            if (((-128) & j18) == 0) {
                bArr[i4 + 8] = (byte) j18;
                this.f16589d = i4 + 9;
            } else {
                bArr[i4 + 8] = (byte) (((int) j18) | 128);
                bArr[i4 + 9] = (byte) (j >>> 63);
                this.f16589d = i4 + 10;
            }
        } catch (IndexOutOfBoundsException e10) {
            throw new l(i4, this.f16588c, 1, e10);
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.m1
    public final void p(int i4) throws l {
        int i10 = this.f16589d;
        int i11 = i4 & (-128);
        byte[] bArr = this.f16587b;
        try {
            if (i11 == 0) {
                int i12 = i10 + 1;
                bArr[i10] = (byte) i4;
                this.f16589d = i12;
                return;
            }
            int i13 = i10 + 1;
            bArr[i10] = (byte) (i4 | 128);
            int i14 = i4 >>> 7;
            try {
                if ((i14 & (-128)) == 0) {
                    int i15 = i10 + 2;
                    bArr[i13] = (byte) i14;
                    this.f16589d = i15;
                    return;
                }
                int i16 = i10 + 2;
                try {
                    bArr[i13] = (byte) (i14 | 128);
                    int i17 = i4 >>> 14;
                    if ((i17 & (-128)) == 0) {
                        int i18 = i10 + 3;
                        bArr[i16] = (byte) i17;
                        this.f16589d = i18;
                        return;
                    }
                    int i19 = i10 + 3;
                    try {
                        bArr[i16] = (byte) (i17 | 128);
                        int i20 = i4 >>> 21;
                        if ((i20 & (-128)) == 0) {
                            int i21 = i10 + 4;
                            bArr[i19] = (byte) i20;
                            this.f16589d = i21;
                            return;
                        } else {
                            i16 = i10 + 4;
                            bArr[i19] = (byte) (i20 | 128);
                            int i22 = i10 + 5;
                            bArr[i16] = (byte) (i4 >>> 28);
                            this.f16589d = i22;
                            return;
                        }
                    } catch (IndexOutOfBoundsException e10) {
                        e = e10;
                        i11 = i19;
                    }
                } catch (IndexOutOfBoundsException e11) {
                    e = e11;
                    i11 = i16;
                }
                throw new l(i11, this.f16588c, 1, e);
            } catch (IndexOutOfBoundsException e12) {
                i11 = i4;
                e = e12;
            }
        } catch (IndexOutOfBoundsException e13) {
            e = e13;
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.m1
    public final void q(int i4, int i10) throws l {
        p((i4 << 3) | i10);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.m1
    public final void t(int i4, int i10) throws l {
        q(i4, 0);
        p(i10);
    }

    public final int v() {
        return this.f16588c - this.f16589d;
    }
}
