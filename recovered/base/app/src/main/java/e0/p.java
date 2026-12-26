package e0;

import a2.b0;
import af.x2;
import b2.x;
import cf.e1;
import cf.j5;
import cf.n5;
import cf.th;
import cf.v;
import d0.z0;
import d1.l0;
import d1.u;
import ea.z;
import java.util.LinkedHashMap;
import java.util.Map;
import kb.a2;
import l0.a1;
import l0.o0;
import q1.g0;
import q1.i0;
import q1.j0;
import q1.q0;
import s1.h0;
import s1.h1;
import s1.y;
import y1.q;
import y1.s;
import y1.t;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p extends x0.n implements y, s1.o, h1 {
    public String J;
    public b0 K;
    public f2.h L;
    public int M;
    public boolean N;
    public int O;
    public int P;
    public Map Q;
    public e R;
    public o S;
    public final a1 T = l0.p.M(null, o0.f26392e);

    public p(String str, b0 b0Var, f2.h hVar, int i4, boolean z2, int i10, int i11) {
        this.J = str;
        this.K = b0Var;
        this.L = hVar;
        this.M = i4;
        this.N = z2;
        this.O = i10;
        this.P = i11;
    }

    public final e A0(j0 j0Var) {
        e eVar;
        n nVarB0 = B0();
        if (nVarB0 != null && nVarB0.f20427c && (eVar = nVarB0.f20428d) != null) {
            eVar.c(j0Var);
            return eVar;
        }
        e eVarZ0 = z0();
        eVarZ0.c(j0Var);
        return eVarZ0;
    }

    public final n B0() {
        return (n) this.T.getValue();
    }

    @Override // s1.y
    public final int a(s1.o0 o0Var, g0 g0Var, int i4) {
        return A0(o0Var).a(i4, o0Var.getLayoutDirection());
    }

    @Override // s1.y
    public final int c(s1.o0 o0Var, g0 g0Var, int i4) {
        return z0.m(A0(o0Var).d(o0Var.getLayoutDirection()).b());
    }

    @Override // s1.y
    public final i0 e(j0 j0Var, g0 g0Var, long j) {
        long jA;
        boolean z2;
        a2.p pVar;
        e eVarA0 = A0(j0Var);
        m2.l layoutDirection = j0Var.getLayoutDirection();
        if (eVarA0.f20392g > 1) {
            b bVar = eVarA0.f20397m;
            b0 b0Var = eVarA0.f20387b;
            m2.b bVar2 = eVarA0.f20394i;
            kotlin.jvm.internal.m.c(bVar2);
            b bVarK = n5.k(bVar, layoutDirection, b0Var, bVar2, eVarA0.f20388c);
            eVarA0.f20397m = bVarK;
            jA = bVarK.a(eVarA0.f20392g, j);
        } else {
            jA = j;
        }
        a2.b bVar3 = eVarA0.j;
        if (bVar3 == null || (pVar = eVarA0.f20398n) == null || pVar.a() || layoutDirection != eVarA0.f20399o || (!m2.a.b(jA, eVarA0.f20400p) && (m2.a.h(jA) != m2.a.h(eVarA0.f20400p) || m2.a.g(jA) < bVar3.b() || bVar3.f56d.f1897b))) {
            a2.b bVarB = eVarA0.b(jA, layoutDirection);
            eVarA0.f20400p = jA;
            long jK = v.k(jA, e1.a(z0.m(bVarB.c()), z0.m(bVarB.b())));
            eVarA0.f20396l = jK;
            eVarA0.f20395k = eVarA0.f20389d != 3 && (((float) ((int) (jK >> 32))) < bVarB.c() || ((float) ((int) (jK & 4294967295L))) < bVarB.b());
            eVarA0.j = bVarB;
            z2 = true;
        } else {
            if (!m2.a.b(jA, eVarA0.f20400p)) {
                a2.b bVar4 = eVarA0.j;
                kotlin.jvm.internal.m.c(bVar4);
                long jK2 = v.k(jA, e1.a(z0.m(Math.min(bVar4.f53a.E.b(), bVar4.c())), z0.m(bVar4.b())));
                eVarA0.f20396l = jK2;
                eVarA0.f20395k = eVarA0.f20389d != 3 && (((float) ((int) (jK2 >> 32))) < bVar4.c() || ((float) ((int) (jK2 & 4294967295L))) < bVar4.b());
                eVarA0.f20400p = jA;
            }
            z2 = false;
        }
        a2.p pVar2 = eVarA0.f20398n;
        if (pVar2 != null) {
            pVar2.a();
        }
        a2.b bVar5 = eVarA0.j;
        kotlin.jvm.internal.m.c(bVar5);
        x xVar = bVar5.f56d;
        long j10 = eVarA0.f20396l;
        if (z2) {
            s1.f.z(this, 2).J0();
            Map linkedHashMap = this.Q;
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap(2);
            }
            linkedHashMap.put(q1.c.f30167a, Integer.valueOf(x2.q(xVar.c(0))));
            linkedHashMap.put(q1.c.f30168b, Integer.valueOf(x2.q(xVar.c(xVar.f1899d - 1))));
            this.Q = linkedHashMap;
        }
        int i4 = (int) (j10 >> 32);
        int i10 = (int) (j10 & 4294967295L);
        q0 q0VarB = g0Var.B(j5.o(i4, i10));
        Map map = this.Q;
        kotlin.jvm.internal.m.c(map);
        return j0Var.E(i4, i10, map, new a1.h(q0VarB, 3));
    }

    @Override // s1.y
    public final int g(s1.o0 o0Var, g0 g0Var, int i4) {
        return A0(o0Var).a(i4, o0Var.getLayoutDirection());
    }

    @Override // s1.h1
    public final void g0(y1.j jVar) {
        o oVar = this.S;
        if (oVar == null) {
            oVar = new o(this, 0);
            this.S = oVar;
        }
        a2.g gVar = new a2.g(6, this.J, null);
        qg.p[] pVarArr = s.f36466a;
        jVar.d(q.f36459u, th.E(gVar));
        n nVarB0 = B0();
        if (nVarB0 != null) {
            boolean z2 = nVarB0.f20427c;
            t tVar = q.f36461w;
            qg.p[] pVarArr2 = s.f36466a;
            qg.p pVar = pVarArr2[13];
            tVar.a(jVar, Boolean.valueOf(z2));
            a2.g gVar2 = new a2.g(6, nVarB0.f20426b, null);
            t tVar2 = q.f36460v;
            qg.p pVar2 = pVarArr2[12];
            tVar2.a(jVar, gVar2);
        }
        jVar.d(y1.i.f36406i, new y1.a(null, new o(this, 1)));
        jVar.d(y1.i.j, new y1.a(null, new o(this, 2)));
        jVar.d(y1.i.f36407k, new y1.a(null, new a2.a(this, 9)));
        s.c(jVar, oVar);
    }

    @Override // s1.y
    public final int h(s1.o0 o0Var, g0 g0Var, int i4) {
        return z0.m(A0(o0Var).d(o0Var.getLayoutDirection()).c());
    }

    @Override // s1.o
    public final void i(h0 h0Var) {
        if (this.I) {
            a2.b bVar = z0().j;
            if (bVar == null) {
                throw new IllegalArgumentException("no paragraph");
            }
            d1.s sVarH = h0Var.f31833a.f21508b.h();
            boolean z2 = z0().f20395k;
            if (z2) {
                c1.d dVarB = z.b(c1.c.f2936b, a2.a((int) (z0().f20396l >> 32), (int) (z0().f20396l & 4294967295L)));
                sVarH.g();
                d1.s.d(sVarH, dVarB);
            }
            try {
                a2.v vVar = this.K.f61a;
                l2.j jVar = vVar.f137m;
                if (jVar == null) {
                    jVar = l2.j.f26516b;
                }
                l2.j jVar2 = jVar;
                l0 l0Var = vVar.f138n;
                if (l0Var == null) {
                    l0Var = l0.f19329d;
                }
                l0 l0Var2 = l0Var;
                f1.e eVar = vVar.f140p;
                if (eVar == null) {
                    eVar = f1.g.f21512a;
                }
                f1.e eVar2 = eVar;
                d1.q qVarC = vVar.f126a.c();
                if (qVarC != null) {
                    bVar.f(sVarH, qVarC, this.K.f61a.f126a.a(), l0Var2, jVar2, eVar2);
                } else {
                    long jB = u.f19349g;
                    if (jB == jB) {
                        jB = this.K.b() != jB ? this.K.b() : u.f19344b;
                    }
                    bVar.e(sVarH, jB, l0Var2, jVar2, eVar2);
                }
            } finally {
                if (z2) {
                    sVarH.q();
                }
            }
        }
    }

    public final e z0() {
        if (this.R == null) {
            this.R = new e(this.J, this.K, this.L, this.M, this.N, this.O, this.P);
        }
        e eVar = this.R;
        kotlin.jvm.internal.m.c(eVar);
        return eVar;
    }
}
