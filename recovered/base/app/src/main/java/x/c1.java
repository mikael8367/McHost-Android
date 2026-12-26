package x;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c1 extends x0.n implements s1.y {
    public float J;
    public float K;
    public float L;
    public float M;
    public boolean N;

    @Override // s1.y
    public final int a(s1.o0 o0Var, q1.g0 g0Var, int i4) {
        long jZ0 = z0(o0Var);
        return m2.a.e(jZ0) ? m2.a.g(jZ0) : cf.v.m(g0Var.S(i4), jZ0);
    }

    @Override // s1.y
    public final int c(s1.o0 o0Var, q1.g0 g0Var, int i4) {
        long jZ0 = z0(o0Var);
        return m2.a.f(jZ0) ? m2.a.h(jZ0) : cf.v.n(g0Var.m(i4), jZ0);
    }

    @Override // s1.y
    public final q1.i0 e(q1.j0 j0Var, q1.g0 g0Var, long j) {
        int iJ;
        int iH;
        int i4;
        int iG;
        long jA;
        long jZ0 = z0(j0Var);
        if (this.N) {
            jA = cf.v.l(j, jZ0);
        } else {
            if (m2.e.a(this.J, Float.NaN)) {
                iJ = m2.a.j(j);
                int iH2 = m2.a.h(jZ0);
                if (iJ > iH2) {
                    iJ = iH2;
                }
            } else {
                iJ = m2.a.j(jZ0);
            }
            if (m2.e.a(this.L, Float.NaN)) {
                iH = m2.a.h(j);
                int iJ2 = m2.a.j(jZ0);
                if (iH < iJ2) {
                    iH = iJ2;
                }
            } else {
                iH = m2.a.h(jZ0);
            }
            if (m2.e.a(this.K, Float.NaN)) {
                i4 = m2.a.i(j);
                int iG2 = m2.a.g(jZ0);
                if (i4 > iG2) {
                    i4 = iG2;
                }
            } else {
                i4 = m2.a.i(jZ0);
            }
            if (m2.e.a(this.M, Float.NaN)) {
                iG = m2.a.g(j);
                int i10 = m2.a.i(jZ0);
                if (iG < i10) {
                    iG = i10;
                }
            } else {
                iG = m2.a.g(jZ0);
            }
            jA = cf.v.a(iJ, iH, i4, iG);
        }
        q1.q0 q0VarB = g0Var.B(jA);
        return j0Var.E(q0VarB.f30208a, q0VarB.f30209b, wf.u.f35061a, new a1.h(q0VarB, 14));
    }

    @Override // s1.y
    public final int g(s1.o0 o0Var, q1.g0 g0Var, int i4) {
        long jZ0 = z0(o0Var);
        return m2.a.e(jZ0) ? m2.a.g(jZ0) : cf.v.m(g0Var.c(i4), jZ0);
    }

    @Override // s1.y
    public final int h(s1.o0 o0Var, q1.g0 g0Var, int i4) {
        long jZ0 = z0(o0Var);
        return m2.a.f(jZ0) ? m2.a.h(jZ0) : cf.v.n(g0Var.r(i4), jZ0);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0043  */
    public final long z0(q1.j0 j0Var) {
        int iD0;
        int iD1;
        int iD2;
        int i4 = 0;
        if (m2.e.a(this.L, Float.NaN)) {
            iD0 = Integer.MAX_VALUE;
        } else {
            iD0 = j0Var.d0(this.L);
            if (iD0 < 0) {
                iD0 = 0;
            }
        }
        if (m2.e.a(this.M, Float.NaN)) {
            iD1 = Integer.MAX_VALUE;
        } else {
            iD1 = j0Var.d0(this.M);
            if (iD1 < 0) {
                iD1 = 0;
            }
        }
        if (m2.e.a(this.J, Float.NaN)) {
            iD2 = 0;
        } else {
            iD2 = j0Var.d0(this.J);
            if (iD2 > iD0) {
                iD2 = iD0;
            }
            if (iD2 < 0) {
                iD2 = 0;
            }
            if (iD2 == Integer.MAX_VALUE) {
                iD2 = 0;
            }
        }
        if (!m2.e.a(this.K, Float.NaN)) {
            int iD3 = j0Var.d0(this.K);
            if (iD3 > iD1) {
                iD3 = iD1;
            }
            if (iD3 < 0) {
                iD3 = 0;
            }
            if (iD3 != Integer.MAX_VALUE) {
                i4 = iD3;
            }
        }
        return cf.v.a(iD2, iD0, i4, iD1);
    }
}
