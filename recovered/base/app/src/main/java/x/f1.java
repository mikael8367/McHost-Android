package x;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f1 extends x0.n implements s1.y {
    public float J;
    public float K;

    @Override // s1.y
    public final int a(s1.o0 o0Var, q1.g0 g0Var, int i4) {
        int iS = g0Var.S(i4);
        int iD0 = !m2.e.a(this.K, Float.NaN) ? o0Var.d0(this.K) : 0;
        return iS < iD0 ? iD0 : iS;
    }

    @Override // s1.y
    public final int c(s1.o0 o0Var, q1.g0 g0Var, int i4) {
        int iM = g0Var.m(i4);
        int iD0 = !m2.e.a(this.J, Float.NaN) ? o0Var.d0(this.J) : 0;
        return iM < iD0 ? iD0 : iM;
    }

    @Override // s1.y
    public final q1.i0 e(q1.j0 j0Var, q1.g0 g0Var, long j) {
        int iJ;
        int i4 = 0;
        if (m2.e.a(this.J, Float.NaN) || m2.a.j(j) != 0) {
            iJ = m2.a.j(j);
        } else {
            iJ = j0Var.d0(this.J);
            int iH = m2.a.h(j);
            if (iJ > iH) {
                iJ = iH;
            }
            if (iJ < 0) {
                iJ = 0;
            }
        }
        int iH2 = m2.a.h(j);
        if (m2.e.a(this.K, Float.NaN) || m2.a.i(j) != 0) {
            i4 = m2.a.i(j);
        } else {
            int iD0 = j0Var.d0(this.K);
            int iG = m2.a.g(j);
            if (iD0 > iG) {
                iD0 = iG;
            }
            if (iD0 >= 0) {
                i4 = iD0;
            }
        }
        q1.q0 q0VarB = g0Var.B(cf.v.a(iJ, iH2, i4, m2.a.g(j)));
        return j0Var.E(q0VarB.f30208a, q0VarB.f30209b, wf.u.f35061a, new a1.h(q0VarB, 15));
    }

    @Override // s1.y
    public final int g(s1.o0 o0Var, q1.g0 g0Var, int i4) {
        int iC = g0Var.c(i4);
        int iD0 = !m2.e.a(this.K, Float.NaN) ? o0Var.d0(this.K) : 0;
        return iC < iD0 ? iD0 : iC;
    }

    @Override // s1.y
    public final int h(s1.o0 o0Var, q1.g0 g0Var, int i4) {
        int iR = g0Var.r(i4);
        int iD0 = !m2.e.a(this.J, Float.NaN) ? o0Var.d0(this.J) : 0;
        return iR < iD0 ? iD0 : iR;
    }
}
