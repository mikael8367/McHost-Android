package x;

import af.x2;
import cf.l3;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z extends x0.n implements s1.y {
    public int J;
    public float K;

    @Override // s1.y
    public final q1.i0 e(q1.j0 j0Var, q1.g0 g0Var, long j) {
        int iJ;
        int iH;
        int iG;
        int iN;
        if (!m2.a.d(j) || this.J == 1) {
            iJ = m2.a.j(j);
            iH = m2.a.h(j);
        } else {
            iJ = l3.n(x2.q(m2.a.h(j) * this.K), m2.a.j(j), m2.a.h(j));
            iH = iJ;
        }
        if (!m2.a.c(j) || this.J == 2) {
            int i4 = m2.a.i(j);
            iG = m2.a.g(j);
            iN = i4;
        } else {
            iN = l3.n(x2.q(m2.a.g(j) * this.K), m2.a.i(j), m2.a.g(j));
            iG = iN;
        }
        q1.q0 q0VarB = g0Var.B(cf.v.a(iJ, iH, iN, iG));
        return j0Var.E(q0VarB.f30208a, q0VarB.f30209b, wf.u.f35061a, new a1.h(q0VarB, 12));
    }
}
