package com.google.android.gms.internal.play_billing;

import com.google.android.gms.internal.ads.hc;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k3 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final k3 f18020f = new k3(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f18021a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f18022b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object[] f18023c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f18024d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f18025e;

    public k3(int i4, int[] iArr, Object[] objArr, boolean z2) {
        this.f18021a = i4;
        this.f18022b = iArr;
        this.f18023c = objArr;
        this.f18025e = z2;
    }

    public static k3 b() {
        return new k3(0, new int[8], new Object[8], true);
    }

    public final int a() {
        int iF;
        int iG;
        int iF2;
        int i4 = this.f18024d;
        if (i4 != -1) {
            return i4;
        }
        int iA = 0;
        for (int i10 = 0; i10 < this.f18021a; i10++) {
            int i11 = this.f18022b[i10];
            int i12 = i11 >>> 3;
            int i13 = i11 & 7;
            if (i13 != 0) {
                if (i13 != 1) {
                    if (i13 == 2) {
                        int i14 = i12 << 3;
                        s1 s1Var = (s1) this.f18023c[i10];
                        int iF3 = u1.F(i14);
                        int iE = s1Var.e();
                        iA = hc.A(iE, iE, iF3, iA);
                    } else if (i13 == 3) {
                        int iF4 = u1.F(i12 << 3);
                        iF = iF4 + iF4;
                        iG = ((k3) this.f18023c[i10]).a();
                    } else {
                        if (i13 != 5) {
                            throw new IllegalStateException(new k2());
                        }
                        ((Integer) this.f18023c[i10]).getClass();
                        iF2 = u1.F(i12 << 3) + 4;
                    }
                } else {
                    ((Long) this.f18023c[i10]).getClass();
                    iF2 = u1.F(i12 << 3) + 8;
                }
                iA = iF2 + iA;
            } else {
                int i15 = i12 << 3;
                long jLongValue = ((Long) this.f18023c[i10]).longValue();
                iF = u1.F(i15);
                iG = u1.G(jLongValue);
            }
            iA = iG + iF + iA;
        }
        this.f18024d = iA;
        return iA;
    }

    public final void c(int i4, Object obj) {
        if (!this.f18025e) {
            throw new UnsupportedOperationException();
        }
        e(this.f18021a + 1);
        int[] iArr = this.f18022b;
        int i10 = this.f18021a;
        iArr[i10] = i4;
        this.f18023c[i10] = obj;
        this.f18021a = i10 + 1;
    }

    public final void d(p2 p2Var) throws androidx.datastore.preferences.protobuf.l {
        u1 u1Var = (u1) p2Var.f18072a;
        if (this.f18021a != 0) {
            for (int i4 = 0; i4 < this.f18021a; i4++) {
                int i10 = this.f18022b[i4];
                Object obj = this.f18023c[i4];
                int i11 = i10 & 7;
                int i12 = i10 >>> 3;
                if (i11 == 0) {
                    u1Var.D(i12, ((Long) obj).longValue());
                } else if (i11 == 1) {
                    u1Var.v(i12, ((Long) obj).longValue());
                } else if (i11 == 2) {
                    s1 s1Var = (s1) obj;
                    u1Var.C((i12 << 3) | 2);
                    u1Var.C(s1Var.e());
                    s1Var.g(u1Var);
                } else if (i11 == 3) {
                    u1Var.A(i12, 3);
                    ((k3) obj).d(p2Var);
                    u1Var.A(i12, 4);
                } else {
                    if (i11 != 5) {
                        throw new RuntimeException(new k2());
                    }
                    u1Var.t(i12, ((Integer) obj).intValue());
                }
            }
        }
    }

    public final void e(int i4) {
        int[] iArr = this.f18022b;
        if (i4 > iArr.length) {
            int i10 = this.f18021a;
            int i11 = (i10 / 2) + i10;
            if (i11 >= i4) {
                i4 = i11;
            }
            if (i4 < 8) {
                i4 = 8;
            }
            this.f18022b = Arrays.copyOf(iArr, i4);
            this.f18023c = Arrays.copyOf(this.f18023c, i4);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof k3)) {
            return false;
        }
        k3 k3Var = (k3) obj;
        int i4 = this.f18021a;
        if (i4 == k3Var.f18021a) {
            int[] iArr = this.f18022b;
            int[] iArr2 = k3Var.f18022b;
            for (int i10 = 0; i10 < i4; i10++) {
                if (iArr[i10] == iArr2[i10]) {
                }
            }
            Object[] objArr = this.f18023c;
            Object[] objArr2 = k3Var.f18023c;
            int i11 = this.f18021a;
            for (int i12 = 0; i12 < i11; i12++) {
                if (objArr[i12].equals(objArr2[i12])) {
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i4 = this.f18021a;
        int i10 = i4 + 527;
        int[] iArr = this.f18022b;
        int iHashCode = 17;
        int i11 = 17;
        for (int i12 = 0; i12 < i4; i12++) {
            i11 = (i11 * 31) + iArr[i12];
        }
        int i13 = ((i10 * 31) + i11) * 31;
        Object[] objArr = this.f18023c;
        int i14 = this.f18021a;
        for (int i15 = 0; i15 < i14; i15++) {
            iHashCode = (iHashCode * 31) + objArr[i15].hashCode();
        }
        return i13 + iHashCode;
    }
}
