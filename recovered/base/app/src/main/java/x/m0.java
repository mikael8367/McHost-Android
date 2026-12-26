package x;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class m0 extends x0.n implements s1.y {
    public abstract boolean A0();

    public int a(s1.o0 o0Var, q1.g0 g0Var, int i4) {
        return g0Var.S(i4);
    }

    @Override // s1.y
    public int c(s1.o0 o0Var, q1.g0 g0Var, int i4) {
        return g0Var.m(i4);
    }

    @Override // s1.y
    public final q1.i0 e(q1.j0 j0Var, q1.g0 g0Var, long j) {
        long jZ0 = z0(g0Var, j);
        if (A0()) {
            jZ0 = cf.v.l(j, jZ0);
        }
        q1.q0 q0VarB = g0Var.B(jZ0);
        return j0Var.E(q0VarB.f30208a, q0VarB.f30209b, wf.u.f35061a, new a1.h(q0VarB, 13));
    }

    public int g(s1.o0 o0Var, q1.g0 g0Var, int i4) {
        return g0Var.c(i4);
    }

    @Override // s1.y
    public int h(s1.o0 o0Var, q1.g0 g0Var, int i4) {
        return g0Var.r(i4);
    }

    public abstract long z0(q1.g0 g0Var, long j);
}
