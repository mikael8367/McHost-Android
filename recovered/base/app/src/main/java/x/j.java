package x;

import af.x2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j extends x0.n implements s1.y {
    public float J;

    public final long A0(boolean z2, long j) {
        int iQ;
        int iH = m2.a.h(j);
        if (iH == Integer.MAX_VALUE || (iQ = x2.q(iH / this.J)) <= 0) {
            return 0L;
        }
        long jA = cf.e1.a(iH, iQ);
        if (!z2 || cf.v.F(j, jA)) {
            return jA;
        }
        return 0L;
    }

    public final long B0(boolean z2, long j) {
        int i4 = m2.a.i(j);
        int iQ = x2.q(i4 * this.J);
        if (iQ <= 0) {
            return 0L;
        }
        long jA = cf.e1.a(iQ, i4);
        if (!z2 || cf.v.F(j, jA)) {
            return jA;
        }
        return 0L;
    }

    public final long C0(boolean z2, long j) {
        int iJ = m2.a.j(j);
        int iQ = x2.q(iJ / this.J);
        if (iQ <= 0) {
            return 0L;
        }
        long jA = cf.e1.a(iJ, iQ);
        if (!z2 || cf.v.F(j, jA)) {
            return jA;
        }
        return 0L;
    }

    @Override // s1.y
    public final int a(s1.o0 o0Var, q1.g0 g0Var, int i4) {
        return i4 != Integer.MAX_VALUE ? x2.q(i4 / this.J) : g0Var.S(i4);
    }

    @Override // s1.y
    public final int c(s1.o0 o0Var, q1.g0 g0Var, int i4) {
        return i4 != Integer.MAX_VALUE ? x2.q(i4 * this.J) : g0Var.m(i4);
    }

    @Override // s1.y
    public final q1.i0 e(q1.j0 j0Var, q1.g0 g0Var, long j) {
        long jA0 = A0(true, j);
        if (m2.k.a(jA0, 0L)) {
            jA0 = z0(true, j);
            if (m2.k.a(jA0, 0L)) {
                jA0 = C0(true, j);
                if (m2.k.a(jA0, 0L)) {
                    jA0 = B0(true, j);
                    if (m2.k.a(jA0, 0L)) {
                        jA0 = A0(false, j);
                        if (m2.k.a(jA0, 0L)) {
                            jA0 = z0(false, j);
                            if (m2.k.a(jA0, 0L)) {
                                jA0 = C0(false, j);
                                if (m2.k.a(jA0, 0L)) {
                                    jA0 = B0(false, j);
                                    if (m2.k.a(jA0, 0L)) {
                                        jA0 = 0;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        if (!m2.k.a(jA0, 0L)) {
            j = kj.d.j((int) (jA0 >> 32), (int) (jA0 & 4294967295L));
        }
        q1.q0 q0VarB = g0Var.B(j);
        return j0Var.E(q0VarB.f30208a, q0VarB.f30209b, wf.u.f35061a, new a1.h(q0VarB, 10));
    }

    @Override // s1.y
    public final int g(s1.o0 o0Var, q1.g0 g0Var, int i4) {
        return i4 != Integer.MAX_VALUE ? x2.q(i4 / this.J) : g0Var.c(i4);
    }

    @Override // s1.y
    public final int h(s1.o0 o0Var, q1.g0 g0Var, int i4) {
        return i4 != Integer.MAX_VALUE ? x2.q(i4 * this.J) : g0Var.r(i4);
    }

    public final long z0(boolean z2, long j) {
        int iQ;
        int iG = m2.a.g(j);
        if (iG == Integer.MAX_VALUE || (iQ = x2.q(iG * this.J)) <= 0) {
            return 0L;
        }
        long jA = cf.e1.a(iQ, iG);
        if (!z2 || cf.v.F(j, jA)) {
            return jA;
        }
        return 0L;
    }
}
