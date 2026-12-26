package x;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v0 extends x0.n implements s1.y {
    public t0 J;

    @Override // s1.y
    public final q1.i0 e(q1.j0 j0Var, q1.g0 g0Var, long j) {
        float f10 = 0;
        if (Float.compare(this.J.b(j0Var.getLayoutDirection()), f10) < 0 || Float.compare(this.J.d(), f10) < 0 || Float.compare(this.J.c(j0Var.getLayoutDirection()), f10) < 0 || Float.compare(this.J.a(), f10) < 0) {
            throw new IllegalArgumentException("Padding must be non-negative");
        }
        int iD0 = j0Var.d0(this.J.c(j0Var.getLayoutDirection())) + j0Var.d0(this.J.b(j0Var.getLayoutDirection()));
        int iD1 = j0Var.d0(this.J.a()) + j0Var.d0(this.J.d());
        q1.q0 q0VarB = g0Var.B(cf.v.G(-iD0, j, -iD1));
        return j0Var.E(cf.v.n(q0VarB.f30208a + iD0, j), cf.v.m(q0VarB.f30209b + iD1, j), wf.u.f35061a, new b1.e(19, q0VarB, j0Var, this));
    }
}
