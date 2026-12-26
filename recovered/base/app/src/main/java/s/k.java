package s;

import cf.e1;
import j0.v3;
import lf.p3;
import q1.q0;
import s1.o0;
import t.s0;
import t.t0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k implements q1.t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t0 f31725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l0.t0 f31726b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l f31727c;

    public k(l lVar, t0 t0Var, l0.t0 t0Var2) {
        this.f31727c = lVar;
        this.f31725a = t0Var;
        this.f31726b = t0Var2;
    }

    @Override // q1.t
    public final int a(o0 o0Var, q1.g0 g0Var, int i4) {
        return g0Var.S(i4);
    }

    @Override // q1.t
    public final int c(o0 o0Var, q1.g0 g0Var, int i4) {
        return g0Var.m(i4);
    }

    @Override // q1.t
    public final q1.i0 e(q1.j0 j0Var, q1.g0 g0Var, long j) {
        q0 q0VarB = g0Var.B(j);
        l lVar = this.f31727c;
        s0 s0VarA = this.f31725a.a(new p3(13, lVar, this), new b0.d(lVar, 20));
        long jA = lVar.f31730b.a(e1.a(q0VarB.f30208a, q0VarB.f30209b), ((m2.k) s0VarA.getValue()).f28117a, m2.l.f28118a);
        return j0Var.E((int) (((m2.k) s0VarA.getValue()).f28117a >> 32), (int) (((m2.k) s0VarA.getValue()).f28117a & 4294967295L), wf.u.f35061a, new v3(q0VarB, jA));
    }

    @Override // q1.t
    public final int g(o0 o0Var, q1.g0 g0Var, int i4) {
        return g0Var.c(i4);
    }

    @Override // q1.t
    public final int h(o0 o0Var, q1.g0 g0Var, int i4) {
        return g0Var.r(i4);
    }
}
