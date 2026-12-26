package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h3 extends x0.n implements s1.l, s1.y {
    @Override // s1.y
    public final q1.i0 e(q1.j0 j0Var, q1.g0 g0Var, long j) {
        long j10 = o2.f24430b;
        q1.q0 q0VarB = g0Var.B(j);
        boolean z2 = this.I && ((Boolean) s1.f.p(this, o2.f24429a)).booleanValue();
        int iMax = z2 ? Math.max(q0VarB.f30208a, j0Var.d0(m2.g.b(j10))) : q0VarB.f30208a;
        int iMax2 = z2 ? Math.max(q0VarB.f30209b, j0Var.d0(m2.g.a(j10))) : q0VarB.f30209b;
        return j0Var.E(iMax, iMax2, wf.u.f35061a, new g3(iMax, iMax2, q0VarB));
    }
}
