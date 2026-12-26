package u;

import af.t3;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c0 extends s1.n implements b1.c, s1.x, s1.h1, s1.p {
    public b1.n L;
    public final e0 M;
    public final b0 N;
    public final d0 O;
    public final h0 P;
    public final a0.f Q;
    public final a0.h R;

    public c0(w.k kVar) {
        e0 e0Var = new e0();
        new LinkedHashMap();
        z0(e0Var);
        this.M = e0Var;
        b0 b0Var = new b0();
        b0Var.J = kVar;
        z0(b0Var);
        this.N = b0Var;
        d0 d0Var = new d0();
        z0(d0Var);
        this.O = d0Var;
        h0 h0Var = new h0();
        z0(h0Var);
        this.P = h0Var;
        a0.f fVar = new a0.f();
        this.Q = fVar;
        a0.h hVar = new a0.h(fVar);
        z0(hVar);
        this.R = hVar;
    }

    @Override // s1.p
    public final void D(s1.w0 w0Var) {
        this.P.D(w0Var);
    }

    @Override // s1.x
    public final void a0(q1.r rVar) {
        this.R.K = rVar;
    }

    @Override // s1.h1
    public final void g0(y1.j jVar) {
        this.M.g0(jVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // b1.c
    public final void y(b1.n nVar) {
        if (kotlin.jvm.internal.m.a(this.L, nVar)) {
            return;
        }
        boolean zA = nVar.a();
        z.v vVar = null;
        Object[] objArr = 0;
        if (zA) {
            ug.e0.D(o0(), null, null, new t3((Object) this, (ag.c) (objArr == true ? 1 : 0), 21), 3);
        }
        if (this.I) {
            s1.f.v(this);
        }
        b0 b0Var = this.N;
        w.k kVar = b0Var.J;
        if (kVar != null) {
            if (zA) {
                w.d dVar = b0Var.K;
                if (dVar != null) {
                    b0Var.z0(kVar, new w.e(dVar));
                    b0Var.K = null;
                }
                w.d dVar2 = new w.d();
                b0Var.z0(kVar, dVar2);
                b0Var.K = dVar2;
            } else {
                w.d dVar3 = b0Var.K;
                if (dVar3 != null) {
                    b0Var.z0(kVar, new w.e(dVar3));
                    b0Var.K = null;
                }
            }
        }
        h0 h0Var = this.P;
        if (zA != h0Var.J) {
            if (zA) {
                s1.w0 w0Var = h0Var.K;
                if (w0Var != null && w0Var.E0().I) {
                    kg.c cVar = h0Var.I ? (kg.c) h0Var.d(g0.f33087a) : null;
                    if (cVar != null) {
                        cVar.invoke(h0Var.K);
                    }
                }
            } else {
                kg.c cVar2 = h0Var.I ? (kg.c) h0Var.d(g0.f33087a) : null;
                if (cVar2 != null) {
                    cVar2.invoke(null);
                }
            }
            h0Var.J = zA;
        }
        d0 d0Var = this.O;
        if (zA) {
            d0Var.getClass();
            kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
            s1.f.y(d0Var, new a0.g(23, c0Var, d0Var));
            z.v vVar2 = (z.v) c0Var.f26126a;
            if (vVar2 != null) {
                vVar2.a();
                vVar = vVar2;
            }
            d0Var.J = vVar;
        } else {
            z.v vVar3 = d0Var.J;
            if (vVar3 != null) {
                vVar3.b();
            }
            d0Var.J = null;
        }
        d0Var.K = zA;
        this.M.J = zA;
        this.L = nVar;
    }
}
