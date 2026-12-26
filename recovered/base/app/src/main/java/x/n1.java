package x;

import cf.l3;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n1 extends x0.n implements s1.y {
    public int J;
    public kotlin.jvm.internal.n K;

    @Override // s1.y
    public final q1.i0 e(q1.j0 j0Var, q1.g0 g0Var, long j) {
        q1.q0 q0VarB = g0Var.B(cf.v.a(this.J != 1 ? 0 : m2.a.j(j), m2.a.h(j), this.J == 2 ? m2.a.i(j) : 0, m2.a.g(j)));
        int iN = l3.n(q0VarB.f30208a, m2.a.j(j), m2.a.h(j));
        int iN2 = l3.n(q0VarB.f30209b, m2.a.i(j), m2.a.g(j));
        return j0Var.E(iN, iN2, wf.u.f35061a, new m1(this, iN, q0VarB, iN2, j0Var));
    }
}
