package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class qq1 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final qq1 f12148f = new qq1(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f12149a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f12150b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object[] f12151c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f12152d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f12153e;

    public qq1(int i4, int[] iArr, Object[] objArr, boolean z2) {
        this.f12149a = i4;
        this.f12150b = iArr;
        this.f12151c = objArr;
        this.f12153e = z2;
    }

    public static qq1 a() {
        return new qq1(0, new int[8], new Object[8], true);
    }

    public final void b(fl0 fl0Var) {
        xo1 xo1Var = (xo1) fl0Var.f8039b;
        if (this.f12149a != 0) {
            for (int i4 = 0; i4 < this.f12149a; i4++) {
                int i10 = this.f12150b[i4];
                Object obj = this.f12151c[i4];
                int i11 = i10 >>> 3;
                int i12 = i10 & 7;
                if (i12 == 0) {
                    xo1Var.a1(i11, ((Long) obj).longValue());
                } else if (i12 == 1) {
                    xo1Var.c1(i11, ((Long) obj).longValue());
                } else if (i12 == 2) {
                    xo1Var.i1(i11, (qo1) obj);
                } else if (i12 == 3) {
                    xo1Var.F(i11, 3);
                    ((qq1) obj).b(fl0Var);
                    xo1Var.F(i11, 4);
                } else {
                    if (i12 != 5) {
                        throw new RuntimeException(new pp1());
                    }
                    xo1Var.Z0(i11, ((Integer) obj).intValue());
                }
            }
        }
    }

    public final int c() {
        int iNumberOfLeadingZeros;
        int i4 = this.f12152d;
        if (i4 != -1) {
            return i4;
        }
        int iB = 0;
        for (int i10 = 0; i10 < this.f12149a; i10++) {
            int i11 = this.f12150b[i10];
            int i12 = i11 >>> 3;
            int i13 = i11 & 7;
            if (i13 == 0) {
                iNumberOfLeadingZeros = ((352 - (Integer.numberOfLeadingZeros(i12 << 3) * 9)) >>> 6) + ((640 - (Long.numberOfLeadingZeros(((Long) this.f12151c[i10]).longValue()) * 9)) >>> 6);
            } else if (i13 == 1) {
                ((Long) this.f12151c[i10]).getClass();
                iNumberOfLeadingZeros = ((352 - (Integer.numberOfLeadingZeros(i12 << 3) * 9)) >>> 6) + 8;
            } else if (i13 != 2) {
                if (i13 == 3) {
                    int iNumberOfLeadingZeros2 = (352 - (Integer.numberOfLeadingZeros(i12 << 3) * 9)) >>> 6;
                    iB = l.c.b(iNumberOfLeadingZeros2, iNumberOfLeadingZeros2, ((qq1) this.f12151c[i10]).c(), iB);
                } else {
                    if (i13 != 5) {
                        throw new IllegalStateException(new pp1());
                    }
                    ((Integer) this.f12151c[i10]).getClass();
                    iNumberOfLeadingZeros = ((352 - (Integer.numberOfLeadingZeros(i12 << 3) * 9)) >>> 6) + 4;
                }
            } else {
                int i14 = i12 << 3;
                qo1 qo1Var = (qo1) this.f12151c[i10];
                int iNumberOfLeadingZeros3 = Integer.numberOfLeadingZeros(i14) * 9;
                int iF = qo1Var.f();
                iNumberOfLeadingZeros = ((352 - iNumberOfLeadingZeros3) >>> 6) + (a4.a.a(iF, 9, 352) >>> 6) + iF;
            }
            iB = iNumberOfLeadingZeros + iB;
        }
        this.f12152d = iB;
        return iB;
    }

    public final void d(int i4, Object obj) {
        if (!this.f12153e) {
            throw new UnsupportedOperationException();
        }
        e(this.f12149a + 1);
        int[] iArr = this.f12150b;
        int i10 = this.f12149a;
        iArr[i10] = i4;
        this.f12151c[i10] = obj;
        this.f12149a = i10 + 1;
    }

    public final void e(int i4) {
        int[] iArr = this.f12150b;
        if (i4 > iArr.length) {
            int i10 = this.f12149a;
            int i11 = (i10 / 2) + i10;
            if (i11 >= i4) {
                i4 = i11;
            }
            if (i4 < 8) {
                i4 = 8;
            }
            this.f12150b = Arrays.copyOf(iArr, i4);
            this.f12151c = Arrays.copyOf(this.f12151c, i4);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof qq1)) {
            return false;
        }
        qq1 qq1Var = (qq1) obj;
        int i4 = this.f12149a;
        if (i4 == qq1Var.f12149a) {
            int[] iArr = this.f12150b;
            int[] iArr2 = qq1Var.f12150b;
            for (int i10 = 0; i10 < i4; i10++) {
                if (iArr[i10] == iArr2[i10]) {
                }
            }
            Object[] objArr = this.f12151c;
            Object[] objArr2 = qq1Var.f12151c;
            int i11 = this.f12149a;
            for (int i12 = 0; i12 < i11; i12++) {
                if (objArr[i12].equals(objArr2[i12])) {
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i4 = this.f12149a;
        int i10 = i4 + 527;
        int[] iArr = this.f12150b;
        int iHashCode = 17;
        int i11 = 17;
        for (int i12 = 0; i12 < i4; i12++) {
            i11 = (i11 * 31) + iArr[i12];
        }
        int i13 = ((i10 * 31) + i11) * 31;
        Object[] objArr = this.f12151c;
        int i14 = this.f12149a;
        for (int i15 = 0; i15 < i14; i15++) {
            iHashCode = (iHashCode * 31) + objArr[i15].hashCode();
        }
        return i13 + iHashCode;
    }
}
