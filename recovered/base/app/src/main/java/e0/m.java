package e0;

import a2.b0;
import a2.v;
import a2.x;
import af.x2;
import cf.j5;
import cf.n5;
import cf.th;
import com.unity3d.services.UnityAdsConstants;
import d0.z0;
import d1.l0;
import d1.u;
import f0.d1;
import f0.r;
import java.util.List;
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
import wf.z;
import y1.q;
import y1.s;
import y1.t;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m extends x0.n implements y, s1.o, h1 {
    public a2.g J;
    public b0 K;
    public f2.h L;
    public kg.c M;
    public int N;
    public boolean O;
    public int P;
    public int Q;
    public List R;
    public kg.c S;
    public h T;
    public Object U;
    public d V;
    public l W;
    public final a1 X = l0.p.M(null, o0.f26392e);

    public m(a2.g gVar, b0 b0Var, f2.h hVar, kg.c cVar, int i4, boolean z2, int i10, int i11, List list, kg.c cVar2, h hVar2) {
        this.J = gVar;
        this.K = b0Var;
        this.L = hVar;
        this.M = cVar;
        this.N = i4;
        this.O = z2;
        this.P = i10;
        this.Q = i11;
        this.R = list;
        this.S = cVar2;
        this.T = hVar2;
    }

    public final d A0() {
        if (this.V == null) {
            this.V = new d(this.J, this.K, this.L, this.N, this.O, this.P, this.Q, this.R);
        }
        d dVar = this.V;
        kotlin.jvm.internal.m.c(dVar);
        return dVar;
    }

    public final d B0(m2.b bVar) {
        d dVar;
        k kVarC0 = C0();
        if (kVarC0 != null && kVarC0.f20421c && (dVar = kVarC0.f20422d) != null) {
            dVar.c(bVar);
            return dVar;
        }
        d dVarA0 = A0();
        dVarA0.c(bVar);
        return dVarA0;
    }

    public final k C0() {
        return (k) this.X.getValue();
    }

    public final boolean D0(kg.c cVar, kg.c cVar2, h hVar) {
        boolean z2;
        if (kotlin.jvm.internal.m.a(this.M, cVar)) {
            z2 = false;
        } else {
            this.M = cVar;
            z2 = true;
        }
        if (!kotlin.jvm.internal.m.a(this.S, cVar2)) {
            this.S = cVar2;
            z2 = true;
        }
        if (kotlin.jvm.internal.m.a(this.T, hVar)) {
            return z2;
        }
        this.T = hVar;
        return true;
    }

    public final boolean E0(b0 b0Var, List list, int i4, int i10, boolean z2, f2.h hVar, int i11) {
        boolean z8 = !this.K.c(b0Var);
        this.K = b0Var;
        if (!kotlin.jvm.internal.m.a(this.R, list)) {
            this.R = list;
            z8 = true;
        }
        if (this.Q != i4) {
            this.Q = i4;
            z8 = true;
        }
        if (this.P != i10) {
            this.P = i10;
            z8 = true;
        }
        if (this.O != z2) {
            this.O = z2;
            z8 = true;
        }
        if (!kotlin.jvm.internal.m.a(this.L, hVar)) {
            this.L = hVar;
            z8 = true;
        }
        if (this.N == i11) {
            return z8;
        }
        this.N = i11;
        return true;
    }

    @Override // s1.y
    public final int a(s1.o0 o0Var, g0 g0Var, int i4) {
        return B0(o0Var).a(i4, o0Var.getLayoutDirection());
    }

    @Override // s1.y
    public final int c(s1.o0 o0Var, g0 g0Var, int i4) {
        return z0.m(B0(o0Var).d(o0Var.getLayoutDirection()).b());
    }

    /* JADX WARN: Code duplicated, block: B:30:0x007f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, java.util.Map] */
    @Override // s1.y
    public final i0 e(j0 j0Var, g0 g0Var, long j) {
        boolean z2;
        d dVarB0 = B0(j0Var);
        m2.l layoutDirection = j0Var.getLayoutDirection();
        if (dVarB0.f20377g > 1) {
            b bVar = dVarB0.f20379i;
            b0 b0Var = dVarB0.f20372b;
            m2.b bVar2 = dVarB0.f20380k;
            kotlin.jvm.internal.m.c(bVar2);
            b bVarK = n5.k(bVar, layoutDirection, b0Var, bVar2, dVarB0.f20373c);
            dVarB0.f20379i = bVarK;
            j = bVarK.a(dVarB0.f20377g, j);
        }
        a2.y yVar = dVarB0.f20383n;
        if (yVar == null) {
            dVarB0.f20383n = dVarB0.e(layoutDirection, j, dVarB0.b(j, layoutDirection));
            z2 = true;
        } else {
            x xVar = yVar.f155a;
            a2.l lVar = yVar.f156b;
            if (lVar.f90a.a()) {
                dVarB0.f20383n = dVarB0.e(layoutDirection, j, dVarB0.b(j, layoutDirection));
                z2 = true;
            } else {
                m2.l lVar2 = xVar.f153h;
                long j10 = xVar.j;
                if (layoutDirection == lVar2 && (m2.a.b(j, j10) || (m2.a.h(j) == m2.a.h(j10) && m2.a.g(j) >= lVar.f94e && !lVar.f92c))) {
                    a2.y yVar2 = dVarB0.f20383n;
                    kotlin.jvm.internal.m.c(yVar2);
                    if (m2.a.b(j, yVar2.f155a.j)) {
                        z2 = false;
                    } else {
                        a2.y yVar3 = dVarB0.f20383n;
                        kotlin.jvm.internal.m.c(yVar3);
                        dVarB0.f20383n = dVarB0.e(layoutDirection, j, yVar3.f156b);
                    }
                } else {
                    dVarB0.f20383n = dVarB0.e(layoutDirection, j, dVarB0.b(j, layoutDirection));
                }
                z2 = true;
            }
        }
        a2.y yVar4 = dVarB0.f20383n;
        if (yVar4 == null) {
            throw new IllegalStateException("You must call layoutWithConstraints first");
        }
        long j11 = yVar4.f157c;
        yVar4.f156b.f90a.a();
        if (z2) {
            s1.f.z(this, 2).J0();
            kg.c cVar = this.M;
            if (cVar != null) {
                cVar.invoke(yVar4);
            }
            h hVar = this.T;
            if (hVar != null) {
                hVar.f20408d = j.a(hVar.f20408d, null, yVar4, 1);
            }
            this.U = z.p0(new vf.g(q1.c.f30167a, Integer.valueOf(x2.q(yVar4.f158d))), new vf.g(q1.c.f30168b, Integer.valueOf(x2.q(yVar4.f159e))));
        }
        kg.c cVar2 = this.S;
        if (cVar2 != null) {
            cVar2.invoke(yVar4.f160f);
        }
        int i4 = (int) (j11 >> 32);
        int i10 = (int) (j11 & 4294967295L);
        q0 q0VarB = g0Var.B(j5.o(i4, i10));
        ?? r7 = this.U;
        kotlin.jvm.internal.m.c(r7);
        return j0Var.E(i4, i10, r7, new a1.h(q0VarB, 2));
    }

    @Override // s1.y
    public final int g(s1.o0 o0Var, g0 g0Var, int i4) {
        return B0(o0Var).a(i4, o0Var.getLayoutDirection());
    }

    @Override // s1.h1
    public final void g0(y1.j jVar) {
        l lVar = this.W;
        if (lVar == null) {
            lVar = new l(this, 0);
            this.W = lVar;
        }
        a2.g gVar = this.J;
        qg.p[] pVarArr = s.f36466a;
        jVar.d(q.f36459u, th.E(gVar));
        k kVarC0 = C0();
        if (kVarC0 != null) {
            a2.g gVar2 = kVarC0.f20420b;
            t tVar = q.f36460v;
            qg.p[] pVarArr2 = s.f36466a;
            qg.p pVar = pVarArr2[12];
            tVar.a(jVar, gVar2);
            boolean z2 = kVarC0.f20421c;
            t tVar2 = q.f36461w;
            qg.p pVar2 = pVarArr2[13];
            tVar2.a(jVar, Boolean.valueOf(z2));
        }
        jVar.d(y1.i.f36406i, new y1.a(null, new l(this, 1)));
        jVar.d(y1.i.j, new y1.a(null, new l(this, 2)));
        jVar.d(y1.i.f36407k, new y1.a(null, new a2.a(this, 8)));
        s.c(jVar, lVar);
    }

    @Override // s1.y
    public final int h(s1.o0 o0Var, g0 g0Var, int i4) {
        return z0.m(B0(o0Var).d(o0Var.getLayoutDirection()).c());
    }

    @Override // s1.o
    public final void i(h0 h0Var) {
        a2.y yVar;
        f1.b bVar = h0Var.f31833a;
        if (this.I) {
            h hVar = this.T;
            boolean z2 = false;
            if (hVar != null) {
                long j = hVar.f20407c;
                f0.s sVar = (f0.s) ((d1) hVar.f20406b).a().get(Long.valueOf(hVar.f20405a));
                if (sVar != null) {
                    r rVar = sVar.f21440b;
                    r rVar2 = sVar.f21439a;
                    boolean z8 = sVar.f21441c;
                    int i4 = !z8 ? rVar2.f21433b : rVar.f21433b;
                    int i10 = !z8 ? rVar.f21433b : rVar2.f21433b;
                    if (i4 != i10) {
                        f0.o oVar = hVar.f20409e;
                        int iB = (oVar == null || (yVar = (a2.y) oVar.f21410c.invoke()) == null) ? 0 : oVar.b(yVar);
                        if (i4 > iB) {
                            i4 = iB;
                        }
                        if (i10 > iB) {
                            i10 = iB;
                        }
                        a2.y yVar2 = hVar.f20408d.f20418b;
                        d1.i iVarO = yVar2 != null ? yVar2.o(i4, i10) : null;
                        if (iVarO != null) {
                            a2.y yVar3 = hVar.f20408d.f20418b;
                            if (yVar3 == null || yVar3.f155a.f151f == 3 || !yVar3.d()) {
                                h0Var.d(iVarO, j, f1.g.f21512a);
                            } else {
                                float fD = c1.f.d(bVar.f());
                                float fB = c1.f.b(bVar.f());
                                com.google.android.gms.internal.p000firebaseauthapi.f fVar = bVar.f21508b;
                                long jI = fVar.i();
                                fVar.h().g();
                                ((com.google.android.gms.internal.p000firebaseauthapi.f) ((r8.i) fVar.f16406b).f31512a).h().n(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, fD, fB, 1);
                                h0Var.d(iVarO, j, f1.g.f21512a);
                                fVar.h().q();
                                fVar.m(jI);
                            }
                        }
                    }
                }
            }
            d1.s sVarH = bVar.f21508b.h();
            a2.y yVar4 = B0(h0Var).f20383n;
            if (yVar4 == null) {
                throw new IllegalStateException("You must call layoutWithConstraints first");
            }
            a2.l lVar = yVar4.f156b;
            if (yVar4.d() && this.N != 3) {
                z2 = true;
            }
            if (z2) {
                long j10 = yVar4.f157c;
                c1.d dVarB = ea.z.b(c1.c.f2936b, a2.a((int) (j10 >> 32), (int) (j10 & 4294967295L)));
                sVarH.g();
                d1.s.d(sVarH, dVarB);
            }
            try {
                v vVar = this.K.f61a;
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
                    a2.l.b(lVar, sVarH, qVarC, this.K.f61a.f126a.a(), l0Var2, jVar2, eVar2);
                } else {
                    long jB = u.f19349g;
                    if (jB == jB) {
                        jB = this.K.b() != jB ? this.K.b() : u.f19344b;
                    }
                    a2.l.a(lVar, sVarH, jB, l0Var2, jVar2, eVar2);
                }
                if (z2) {
                    sVarH.q();
                }
                List list = this.R;
                if (list == null || list.isEmpty()) {
                    return;
                }
                h0Var.a();
            } catch (Throwable th2) {
                if (z2) {
                    sVarH.q();
                }
                throw th2;
            }
        }
    }

    public final void z0(boolean z2, boolean z8, boolean z10, boolean z11) {
        if (this.I) {
            if (z8 || (z2 && this.W != null)) {
                s1.f.v(this);
            }
            if (z8 || z10 || z11) {
                d dVarA0 = A0();
                a2.g gVar = this.J;
                b0 b0Var = this.K;
                f2.h hVar = this.L;
                int i4 = this.N;
                boolean z12 = this.O;
                int i10 = this.P;
                int i11 = this.Q;
                List list = this.R;
                dVarA0.f20371a = gVar;
                dVarA0.f20372b = b0Var;
                dVarA0.f20373c = hVar;
                dVarA0.f20374d = i4;
                dVarA0.f20375e = z12;
                dVarA0.f20376f = i10;
                dVarA0.f20377g = i11;
                dVarA0.f20378h = list;
                dVarA0.f20381l = null;
                dVarA0.f20383n = null;
                dVarA0.f20385p = -1;
                dVarA0.f20384o = -1;
                s1.f.u(this);
                s1.f.t(this);
            }
            if (z2) {
                s1.f.t(this);
            }
        }
    }
}
