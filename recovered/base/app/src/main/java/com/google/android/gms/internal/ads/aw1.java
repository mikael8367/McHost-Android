package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class aw1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final yy1 f6354a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6355b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final yy1 f6356c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6357d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f6358e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f6359f = false;

    public aw1(yy1 yy1Var, yy1 yy1Var2, int i4) {
        this.f6354a = yy1Var;
        this.f6355b = i4;
        this.f6356c = yy1Var2;
    }

    public static boolean k(yy1 yy1Var) {
        return yy1Var.D != 0;
    }

    public static final void m(yy1 yy1Var) {
        int i4 = yy1Var.D;
        if (i4 == 2) {
            iz.N(i4 == 2);
            yy1Var.D = 1;
            yy1Var.e();
        }
    }

    public final void a() {
        if (!k(this.f6354a)) {
            i(true);
        }
        yy1 yy1Var = this.f6356c;
        if (yy1Var == null || yy1Var.D != 0) {
            return;
        }
        i(false);
    }

    public final void b() {
        yy1 yy1Var = this.f6354a;
        iz.N(yy1Var.D == 0);
        yy1Var.h();
        this.f6358e = false;
        yy1 yy1Var2 = this.f6356c;
        if (yy1Var2 != null) {
            iz.N(yy1Var2.D == 0);
            yy1Var2.h();
            this.f6359f = false;
        }
    }

    public final void c(Object obj) {
        yy1 yy1Var = this.f6354a;
        if (yy1Var.f15441b != 2) {
            return;
        }
        int i4 = this.f6357d;
        if (i4 != 5 && i4 != 3 && i4 != 1) {
            yy1Var.b(1, obj);
            return;
        }
        yy1 yy1Var2 = this.f6356c;
        yy1Var2.getClass();
        yy1Var2.b(1, obj);
    }

    public final void d(i1 i1Var) {
        yy1 yy1Var = this.f6354a;
        if (yy1Var.f15441b != 2) {
            return;
        }
        yy1Var.b(7, i1Var);
        yy1 yy1Var2 = this.f6356c;
        if (yy1Var2 != null) {
            yy1Var2.b(7, i1Var);
        }
    }

    public final void e(int i4) {
        yy1 yy1Var = this.f6354a;
        int i10 = yy1Var.f15441b;
        if (i10 == 1 || i10 == 2) {
            Integer numValueOf = Integer.valueOf(i4);
            yy1Var.b(10, numValueOf);
            yy1 yy1Var2 = this.f6356c;
            if (yy1Var2 != null) {
                yy1Var2.b(10, numValueOf);
            }
        }
    }

    public final boolean f() {
        int i4 = this.f6357d;
        if (i4 == 0 || i4 == 2 || i4 == 5) {
            return k(this.f6354a);
        }
        yy1 yy1Var = this.f6356c;
        yy1Var.getClass();
        return yy1Var.D != 0;
    }

    public final boolean g(jv1 jv1Var, yy1 yy1Var) {
        if (yy1Var == null) {
            return true;
        }
        s02[] s02VarArr = jv1Var.f9501c;
        int i4 = this.f6355b;
        s02 s02Var = s02VarArr[i4];
        s02 s02Var2 = yy1Var.E;
        if (s02Var2 == null) {
            return true;
        }
        if (s02Var2 == s02Var && (s02Var == null || yy1Var.p0())) {
            return true;
        }
        for (jv1 jv1Var2 = jv1Var.f9510m; jv1Var2 != null; jv1Var2 = jv1Var2.f9510m) {
            if (Objects.equals(jv1Var2.f9501c[i4], yy1Var.E)) {
                return true;
            }
        }
        return false;
    }

    public final void h(yy1 yy1Var, zn0 zn0Var) {
        iz.N(this.f6354a == yy1Var || this.f6356c == yy1Var);
        if (k(yy1Var)) {
            if (yy1Var == ((yy1) zn0Var.f15723e)) {
                zn0Var.f15724f = null;
                zn0Var.f15723e = null;
                zn0Var.f15719a = true;
            }
            m(yy1Var);
            iz.N(yy1Var.D == 1);
            u50 u50Var = yy1Var.f15443c;
            u50Var.f13491b = null;
            u50Var.f13492c = null;
            yy1Var.D = 0;
            yy1Var.E = null;
            yy1Var.F = null;
            yy1Var.J = false;
            yy1Var.f();
            yy1Var.M = null;
            yy1Var.N = -9223372036854775807L;
        }
    }

    public final void i(boolean z2) {
        if (z2) {
            if (this.f6358e) {
                yy1 yy1Var = this.f6354a;
                iz.N(yy1Var.D == 0);
                u50 u50Var = yy1Var.f15443c;
                u50Var.f13491b = null;
                u50Var.f13492c = null;
                yy1Var.g();
                this.f6358e = false;
                return;
            }
            return;
        }
        if (this.f6359f) {
            yy1 yy1Var2 = this.f6356c;
            yy1Var2.getClass();
            iz.N(yy1Var2.D == 0);
            u50 u50Var2 = yy1Var2.f15443c;
            u50Var2.f13491b = null;
            u50Var2.f13492c = null;
            yy1Var2.g();
            this.f6359f = false;
        }
    }

    public final int j(yy1 yy1Var, jv1 jv1Var, u uVar, zn0 zn0Var) {
        int i4;
        int i10;
        if (yy1Var != null && yy1Var.D != 0) {
            yy1 yy1Var2 = this.f6354a;
            boolean z2 = yy1Var != yy1Var2;
            if (yy1Var == yy1Var2 && ((i10 = this.f6357d) == 2 || i10 == 5)) {
                return 1;
            }
            if (yy1Var == this.f6356c && ((i4 = this.f6357d) == 3 || i4 == 4)) {
                return 1;
            }
            s02 s02Var = yy1Var.E;
            s02[] s02VarArr = jv1Var.f9501c;
            int i11 = this.f6355b;
            s02 s02Var2 = s02VarArr[i11];
            boolean zC = uVar.c(i11);
            if (!zC || s02Var != s02Var2) {
                if (!yy1Var.J) {
                    s sVar = ((s[]) uVar.f13384c)[i11];
                    int iZze = sVar != null ? sVar.zze() : 0;
                    jy1[] jy1VarArr = new jy1[iZze];
                    for (int i12 = 0; i12 < iZze; i12++) {
                        sVar.getClass();
                        jy1VarArr[i12] = sVar.f(i12);
                    }
                    s02 s02Var3 = s02VarArr[i11];
                    s02Var3.getClass();
                    yy1Var.n0(jy1VarArr, s02Var3, jv1Var.a(), jv1Var.f9513p, jv1Var.f9505g.f9928a);
                    return 3;
                }
                if (!yy1Var.G()) {
                    return 0;
                }
                h(yy1Var, zn0Var);
                if (!zC || n()) {
                    i(!z2);
                    return 1;
                }
            }
        }
        return 1;
    }

    public final yy1 l(jv1 jv1Var) {
        if (jv1Var != null) {
            s02 s02Var = jv1Var.f9501c[this.f6355b];
            if (s02Var != null) {
                yy1 yy1Var = this.f6354a;
                if (yy1Var.E == s02Var) {
                    return yy1Var;
                }
                yy1 yy1Var2 = this.f6356c;
                if (yy1Var2 != null && yy1Var2.E == s02Var) {
                    return yy1Var2;
                }
            }
        }
        return null;
    }

    public final boolean n() {
        int i4 = this.f6357d;
        return i4 == 2 || i4 == 5 || i4 == 3 || i4 == 4;
    }

    public final int o() {
        boolean zK = k(this.f6354a);
        int i4 = 0;
        yy1 yy1Var = this.f6356c;
        if (yy1Var != null && yy1Var.D != 0) {
            i4 = 1;
        }
        return (zK ? 1 : 0) + i4;
    }

    public final void p() {
        int i4 = this.f6354a.f15441b;
    }

    public final boolean q(jv1 jv1Var) {
        return l(jv1Var) != null;
    }

    public final boolean r(jv1 jv1Var) {
        int i4 = this.f6357d;
        boolean z2 = (i4 == 2 || i4 == 5) && l(jv1Var) == this.f6354a;
        int i10 = this.f6357d;
        return z2 || ((i10 == 3 || i10 == 4) && l(jv1Var) == this.f6356c);
    }

    public final void s() {
        int i4;
        yy1 yy1Var = this.f6354a;
        int i10 = yy1Var.D;
        if (i10 == 1 && this.f6357d != 5) {
            iz.N(i10 == 1);
            yy1Var.D = 2;
            yy1Var.d();
            return;
        }
        yy1 yy1Var2 = this.f6356c;
        if (yy1Var2 == null || (i4 = yy1Var2.D) != 1 || this.f6357d == 4) {
            return;
        }
        iz.N(i4 == 1);
        yy1Var2.D = 2;
        yy1Var2.d();
    }
}
