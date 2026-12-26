package u;

import af.t3;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v0 extends x0.n implements s1.l, s1.p, s1.o, s1.h1, s1.x0 {
    public kotlin.jvm.internal.n J;
    public kotlin.jvm.internal.n K;
    public long L;
    public g1 M;
    public View N;
    public m2.b O;
    public f1 P;
    public final l0.a1 Q;
    public long R;
    public m2.k S;

    /* JADX WARN: Multi-variable type inference failed */
    public v0(kg.c cVar, kg.c cVar2, long j, g1 g1Var) {
        this.J = (kotlin.jvm.internal.n) cVar;
        this.K = (kotlin.jvm.internal.n) cVar2;
        this.L = j;
        this.M = g1Var;
        long j10 = c1.c.f2938d;
        this.Q = l0.p.M(new c1.c(j10), l0.o0.f26392e);
        this.R = j10;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [kg.c, kotlin.jvm.internal.n] */
    public final void A0() {
        m2.b bVar;
        f1 f1Var = this.P;
        if (f1Var == null || (bVar = this.O) == null) {
            return;
        }
        long j = ((c1.c) this.J.invoke(bVar)).f2940a;
        l0.a1 a1Var = this.Q;
        long jG = (d9.a.o(((c1.c) a1Var.getValue()).f2940a) && d9.a.o(j)) ? c1.c.g(((c1.c) a1Var.getValue()).f2940a, j) : c1.c.f2938d;
        this.R = jG;
        if (!d9.a.o(jG)) {
            ((h1) f1Var).b();
        } else {
            f1Var.a(this.R, c1.c.f2938d);
            B0();
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [kg.c, kotlin.jvm.internal.n] */
    public final void B0() {
        m2.b bVar;
        f1 f1Var = this.P;
        if (f1Var == null || (bVar = this.O) == null) {
            return;
        }
        h1 h1Var = (h1) f1Var;
        long jC = h1Var.c();
        m2.k kVar = this.S;
        if (kVar != null && jC == kVar.f28117a) {
            return;
        }
        this.K.invoke(new m2.g(bVar.o(cf.e1.K(h1Var.c()))));
        this.S = new m2.k(h1Var.c());
    }

    @Override // s1.p
    public final void D(s1.w0 w0Var) {
        this.Q.setValue(new c1.c(q1.v0.j(w0Var)));
    }

    @Override // s1.x0
    public final void b0() {
        s1.f.y(this, new u0(this, 1));
    }

    @Override // s1.h1
    public final void g0(y1.j jVar) {
        jVar.d(w0.f33178a, new u0(this, 0));
    }

    @Override // s1.o
    public final void i(s1.h0 h0Var) {
        h0Var.a();
        ug.e0.D(o0(), null, null, new t3(this, (ag.c) null, 22), 3);
    }

    @Override // x0.n
    public final void s0() {
        b0();
    }

    @Override // x0.n
    public final void t0() {
        f1 f1Var = this.P;
        if (f1Var != null) {
            ((h1) f1Var).b();
        }
        this.P = null;
    }

    public final void z0() {
        m2.b bVar;
        f1 f1Var = this.P;
        if (f1Var != null) {
            ((h1) f1Var).b();
        }
        View view = this.N;
        if (view == null || (bVar = this.O) == null) {
            return;
        }
        this.P = this.M.b(view, this.L, bVar);
        B0();
    }
}
