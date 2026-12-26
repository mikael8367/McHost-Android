package com.google.android.gms.internal.p000firebaseauthapi;

import com.google.android.gms.internal.ads.hc;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r2 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final r2 f16763f = new r2(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f16764a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f16765b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object[] f16766c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f16767d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f16768e;

    public r2(int i4, int[] iArr, Object[] objArr, boolean z2) {
        this.f16764a = i4;
        this.f16765b = iArr;
        this.f16766c = objArr;
        this.f16768e = z2;
    }

    public static r2 e() {
        return new r2(0, new int[8], new Object[8], true);
    }

    public final int a() {
        int iR;
        int iO;
        int i4 = this.f16767d;
        if (i4 != -1) {
            return i4;
        }
        int iX = 0;
        for (int i10 = 0; i10 < this.f16764a; i10++) {
            int i11 = this.f16765b[i10];
            int i12 = i11 >>> 3;
            int i13 = i11 & 7;
            if (i13 != 0) {
                if (i13 == 1) {
                    ((Long) this.f16766c[i10]).getClass();
                    iX = hc.x(i12 << 3, 8, iX);
                } else if (i13 == 2) {
                    iX = m1.n(i12, (f1) this.f16766c[i10]) + iX;
                } else if (i13 == 3) {
                    iR = m1.r(i12 << 3) << 1;
                    iO = ((r2) this.f16766c[i10]).a();
                } else {
                    if (i13 != 5) {
                        throw new IllegalStateException(z1.a());
                    }
                    ((Integer) this.f16766c[i10]).getClass();
                    iX = hc.x(i12 << 3, 4, iX);
                }
            } else {
                long jLongValue = ((Long) this.f16766c[i10]).longValue();
                iR = m1.r(i12 << 3);
                iO = m1.o(jLongValue);
            }
            iX = iO + iR + iX;
        }
        this.f16767d = iX;
        return iX;
    }

    public final void b(int i4) {
        int[] iArr = this.f16765b;
        if (i4 > iArr.length) {
            int i10 = this.f16764a;
            int i11 = (i10 / 2) + i10;
            if (i11 >= i4) {
                i4 = i11;
            }
            if (i4 < 8) {
                i4 = 8;
            }
            this.f16765b = Arrays.copyOf(iArr, i4);
            this.f16766c = Arrays.copyOf(this.f16766c, i4);
        }
    }

    public final void c(int i4, Object obj) {
        if (!this.f16768e) {
            throw new UnsupportedOperationException();
        }
        b(this.f16764a + 1);
        int[] iArr = this.f16765b;
        int i10 = this.f16764a;
        iArr[i10] = i4;
        this.f16766c[i10] = obj;
        this.f16764a = i10 + 1;
    }

    public final void d(i7 i7Var) {
        m1 m1Var = (m1) i7Var.f16515b;
        if (this.f16764a == 0) {
            return;
        }
        for (int i4 = 0; i4 < this.f16764a; i4++) {
            int i10 = this.f16765b[i4];
            Object obj = this.f16766c[i4];
            int i11 = i10 >>> 3;
            int i12 = i10 & 7;
            if (i12 == 0) {
                m1Var.l(i11, ((Long) obj).longValue());
            } else if (i12 == 1) {
                m1Var.d(i11, ((Long) obj).longValue());
            } else if (i12 == 2) {
                m1Var.e(i11, (f1) obj);
            } else if (i12 == 3) {
                m1Var.q(i11, 3);
                ((r2) obj).d(i7Var);
                m1Var.q(i11, 4);
            } else {
                if (i12 != 5) {
                    throw new RuntimeException(z1.a());
                }
                m1Var.c(i11, ((Integer) obj).intValue());
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof r2)) {
            return false;
        }
        r2 r2Var = (r2) obj;
        int i4 = this.f16764a;
        if (i4 == r2Var.f16764a) {
            int[] iArr = this.f16765b;
            int[] iArr2 = r2Var.f16765b;
            for (int i10 = 0; i10 < i4; i10++) {
                if (iArr[i10] == iArr2[i10]) {
                }
            }
            Object[] objArr = this.f16766c;
            Object[] objArr2 = r2Var.f16766c;
            int i11 = this.f16764a;
            for (int i12 = 0; i12 < i11; i12++) {
                if (objArr[i12].equals(objArr2[i12])) {
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i4 = this.f16764a;
        int i10 = (i4 + 527) * 31;
        int[] iArr = this.f16765b;
        int iHashCode = 17;
        int i11 = 17;
        for (int i12 = 0; i12 < i4; i12++) {
            i11 = (i11 * 31) + iArr[i12];
        }
        int i13 = (i10 + i11) * 31;
        Object[] objArr = this.f16766c;
        int i14 = this.f16764a;
        for (int i15 = 0; i15 < i14; i15++) {
            iHashCode = (iHashCode * 31) + objArr[i15].hashCode();
        }
        return i13 + iHashCode;
    }
}
