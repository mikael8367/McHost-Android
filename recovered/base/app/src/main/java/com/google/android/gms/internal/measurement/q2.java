package com.google.android.gms.internal.measurement;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q2 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final q2 f17569f = new q2(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f17570a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f17571b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object[] f17572c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f17573d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f17574e;

    public q2(int i4, int[] iArr, Object[] objArr, boolean z2) {
        this.f17570a = i4;
        this.f17571b = iArr;
        this.f17572c = objArr;
        this.f17574e = z2;
    }

    public static q2 a() {
        return new q2(0, new int[8], new Object[8], true);
    }

    public final void b(m6 m6Var) {
        w0 w0Var = (w0) m6Var.f17458b;
        if (this.f17570a != 0) {
            for (int i4 = 0; i4 < this.f17570a; i4++) {
                int i10 = this.f17571b[i4];
                Object obj = this.f17572c[i4];
                int i11 = i10 & 7;
                int i12 = i10 >>> 3;
                if (i11 == 0) {
                    w0Var.v(i12, ((Long) obj).longValue());
                } else if (i11 == 1) {
                    w0Var.w(i12, ((Long) obj).longValue());
                } else if (i11 == 2) {
                    w0Var.z(i12, (r0) obj);
                } else if (i11 == 3) {
                    w0Var.r(i12, 3);
                    ((q2) obj).b(m6Var);
                    w0Var.r(i12, 4);
                } else {
                    if (i11 != 5) {
                        throw new RuntimeException(new q1());
                    }
                    w0Var.u(i12, ((Integer) obj).intValue());
                }
            }
        }
    }

    public final int c() {
        int iP;
        int iQ;
        int iP2;
        int i4 = this.f17573d;
        if (i4 != -1) {
            return i4;
        }
        int iY = 0;
        for (int i10 = 0; i10 < this.f17570a; i10++) {
            int i11 = this.f17571b[i10];
            int i12 = i11 >>> 3;
            int i13 = i11 & 7;
            if (i13 != 0) {
                if (i13 != 1) {
                    if (i13 == 2) {
                        int i14 = i12 << 3;
                        r0 r0Var = (r0) this.f17572c[i10];
                        int iP3 = w0.p(i14);
                        int iB = r0Var.b();
                        iY = com.google.android.gms.internal.ads.hc.y(iB, iB, iP3, iY);
                    } else if (i13 == 3) {
                        int iP4 = w0.p(i12 << 3);
                        iP = iP4 + iP4;
                        iQ = ((q2) this.f17572c[i10]).c();
                    } else {
                        if (i13 != 5) {
                            throw new IllegalStateException(new q1());
                        }
                        ((Integer) this.f17572c[i10]).getClass();
                        iP2 = w0.p(i12 << 3) + 4;
                    }
                } else {
                    ((Long) this.f17572c[i10]).getClass();
                    iP2 = w0.p(i12 << 3) + 8;
                }
                iY = iP2 + iY;
            } else {
                int i15 = i12 << 3;
                long jLongValue = ((Long) this.f17572c[i10]).longValue();
                iP = w0.p(i15);
                iQ = w0.q(jLongValue);
            }
            iY = iQ + iP + iY;
        }
        this.f17573d = iY;
        return iY;
    }

    public final void d(int i4, Object obj) {
        if (!this.f17574e) {
            throw new UnsupportedOperationException();
        }
        e(this.f17570a + 1);
        int[] iArr = this.f17571b;
        int i10 = this.f17570a;
        iArr[i10] = i4;
        this.f17572c[i10] = obj;
        this.f17570a = i10 + 1;
    }

    public final void e(int i4) {
        int[] iArr = this.f17571b;
        if (i4 > iArr.length) {
            int i10 = this.f17570a;
            int i11 = (i10 / 2) + i10;
            if (i11 >= i4) {
                i4 = i11;
            }
            if (i4 < 8) {
                i4 = 8;
            }
            this.f17571b = Arrays.copyOf(iArr, i4);
            this.f17572c = Arrays.copyOf(this.f17572c, i4);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof q2)) {
            return false;
        }
        q2 q2Var = (q2) obj;
        int i4 = this.f17570a;
        if (i4 == q2Var.f17570a) {
            int[] iArr = this.f17571b;
            int[] iArr2 = q2Var.f17571b;
            for (int i10 = 0; i10 < i4; i10++) {
                if (iArr[i10] == iArr2[i10]) {
                }
            }
            Object[] objArr = this.f17572c;
            Object[] objArr2 = q2Var.f17572c;
            int i11 = this.f17570a;
            for (int i12 = 0; i12 < i11; i12++) {
                if (objArr[i12].equals(objArr2[i12])) {
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i4 = this.f17570a;
        int i10 = i4 + 527;
        int[] iArr = this.f17571b;
        int iHashCode = 17;
        int i11 = 17;
        for (int i12 = 0; i12 < i4; i12++) {
            i11 = (i11 * 31) + iArr[i12];
        }
        int i13 = ((i10 * 31) + i11) * 31;
        Object[] objArr = this.f17572c;
        int i14 = this.f17570a;
        for (int i15 = 0; i15 < i14; i15++) {
            iHashCode = (iHashCode * 31) + objArr[i15].hashCode();
        }
        return i13 + iHashCode;
    }
}
