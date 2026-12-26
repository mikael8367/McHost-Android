package u;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o1 extends x0.n implements s1.y {
    public n1 J;
    public boolean K;

    @Override // s1.y
    public final int a(s1.o0 o0Var, q1.g0 g0Var, int i4) {
        return this.K ? g0Var.S(i4) : g0Var.S(Integer.MAX_VALUE);
    }

    @Override // s1.y
    public final int c(s1.o0 o0Var, q1.g0 g0Var, int i4) {
        return this.K ? g0Var.m(Integer.MAX_VALUE) : g0Var.m(i4);
    }

    @Override // s1.y
    public final q1.i0 e(q1.j0 j0Var, q1.g0 g0Var, long j) {
        d9.a.e(j, this.K ? v.r0.f33811a : v.r0.f33812b);
        q1.q0 q0VarB = g0Var.B(m2.a.a(j, 0, this.K ? m2.a.h(j) : Integer.MAX_VALUE, 0, this.K ? Integer.MAX_VALUE : m2.a.g(j), 5));
        int i4 = q0VarB.f30208a;
        int iH = m2.a.h(j);
        if (i4 > iH) {
            i4 = iH;
        }
        int i10 = q0VarB.f30209b;
        int iG = m2.a.g(j);
        if (i10 > iG) {
            i10 = iG;
        }
        int i11 = q0VarB.f30209b - i10;
        int i12 = q0VarB.f30208a - i4;
        if (!this.K) {
            i11 = i12;
        }
        n1 n1Var = this.J;
        l0.x0 x0Var = n1Var.f33137d;
        l0.x0 x0Var2 = n1Var.f33134a;
        x0Var.i(i11);
        v0.g gVarH = v0.m.h((v0.g) v0.m.f33946a.l(), null, false);
        try {
            v0.g gVarJ = gVarH.j();
            try {
                if (x0Var2.h() > i11) {
                    x0Var2.i(i11);
                }
                v0.g.p(gVarJ);
                gVarH.c();
                this.J.f33135b.i(this.K ? i10 : i4);
                return j0Var.E(i4, i10, wf.u.f35061a, new d0.n1(this, i11, 2, q0VarB));
            } catch (Throwable th2) {
                v0.g.p(gVarJ);
                throw th2;
            }
        } catch (Throwable th3) {
            gVarH.c();
            throw th3;
        }
    }

    @Override // s1.y
    public final int g(s1.o0 o0Var, q1.g0 g0Var, int i4) {
        return this.K ? g0Var.c(i4) : g0Var.c(Integer.MAX_VALUE);
    }

    @Override // s1.y
    public final int h(s1.o0 o0Var, q1.g0 g0Var, int i4) {
        return this.K ? g0Var.r(Integer.MAX_VALUE) : g0Var.r(i4);
    }
}
