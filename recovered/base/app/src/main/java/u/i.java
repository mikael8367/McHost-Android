package u;

import cf.pj;
import com.unity3d.services.UnityAdsConstants;
import kb.a2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i extends x0.n implements s1.o {
    public long J;
    public d1.q K;
    public float L;
    public d1.m0 M;
    public c1.f N;
    public m2.l O;
    public d1.h0 P;
    public d1.m0 Q;

    /* JADX WARN: Code duplicated, block: B:26:0x0082  */
    /* JADX WARN: Code duplicated, block: B:28:0x0088  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:33:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:35:0x011b  */
    /* JADX WARN: Code duplicated, block: B:37:0x011f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0128  */
    /* JADX WARN: Code duplicated, block: B:40:0x012e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0133  */
    /* JADX WARN: Code duplicated, block: B:45:0x0139  */
    /* JADX WARN: Code duplicated, block: B:46:0x015b  */
    /* JADX WARN: Code duplicated, block: B:48:0x0160  */
    /* JADX WARN: Code duplicated, block: B:51:0x016e  */
    /* JADX WARN: Code duplicated, block: B:52:0x019d  */
    /* JADX WARN: Code duplicated, block: B:54:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:55:0x01a9  */
    @Override // s1.o
    public final void i(s1.h0 h0Var) {
        d1.h0 h0VarE;
        d1.h0 h0Var2;
        boolean zD;
        f1.g gVar;
        s1.h0 h0Var3;
        d1.q qVar;
        float f10;
        d1.q qVar2;
        d1.i iVar;
        d1.f0 f0Var;
        long j;
        d1.f0 f0Var2;
        d1.i iVar2;
        f1.b bVar = h0Var.f31833a;
        if (this.M == d1.h0.f19312a) {
            if (!d1.u.d(this.J, d1.u.f19349g)) {
                f1.d.s(h0Var, this.J, 0L, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, 126);
            }
            d1.q qVar3 = this.K;
            if (qVar3 != null) {
                f1.d.j(h0Var, qVar3, 0L, 0L, this.L, null, 118);
            }
        } else {
            long jF = bVar.f();
            c1.f fVar = this.N;
            if (fVar == null) {
                int i4 = c1.f.f2956d;
            } else {
                if (jF == fVar.f2957a && h0Var.getLayoutDirection() == this.O && kotlin.jvm.internal.m.a(this.Q, this.M)) {
                    h0VarE = this.P;
                    kotlin.jvm.internal.m.c(h0VarE);
                }
                h0Var2 = h0VarE;
                zD = d1.u.d(this.J, d1.u.f19349g);
                gVar = f1.g.f21512a;
                if (zD) {
                    h0Var3 = h0Var;
                } else {
                    j = this.J;
                    if (h0Var2 instanceof d1.e0) {
                        c1.d dVar = ((d1.e0) h0Var2).f19300e;
                        h0Var.u(j, d9.a.a(dVar.f2942a, dVar.f2943b), a2.a(dVar.d(), dVar.c()), 1.0f, gVar, 3);
                        h0Var3 = h0Var;
                        gVar = gVar;
                    } else {
                        h0Var3 = h0Var;
                        if (h0Var2 instanceof d1.f0) {
                            f0Var2 = (d1.f0) h0Var2;
                            iVar2 = f0Var2.f19303f;
                            if (iVar2 != null) {
                                h0Var3.d(iVar2, j, gVar);
                            } else {
                                c1.e eVar = f0Var2.f19302e;
                                float fB = c1.a.b(eVar.f2953h);
                                long jA = d9.a.a(eVar.f2946a, eVar.f2947b);
                                long jA2 = a2.a(eVar.b(), eVar.a());
                                long jD = pj.d(fB, fB);
                                d1.s sVar = bVar.f21507a.f21505c;
                                float fD = c1.c.d(jA);
                                float fE = c1.c.e(jA);
                                float fD2 = c1.f.d(jA2) + c1.c.d(jA);
                                float fB2 = c1.f.b(jA2) + c1.c.e(jA);
                                float fB3 = c1.a.b(jD);
                                float fC = c1.a.c(jD);
                                d1.g gVarA = f1.b.a(bVar, j, gVar, 1.0f, 3);
                                gVar = gVar;
                                sVar.e(fD, fE, fD2, fB2, fB3, fC, gVarA);
                            }
                        } else {
                            if (h0Var2 instanceof d1.d0) {
                                throw new bb.m(false);
                            }
                            h0Var3.d(((d1.d0) h0Var2).f19298e, j, gVar);
                        }
                    }
                }
                qVar = this.K;
                if (qVar != null) {
                    f10 = this.L;
                    if (h0Var2 instanceof d1.e0) {
                        c1.d dVar2 = ((d1.e0) h0Var2).f19300e;
                        h0Var3.e(qVar, d9.a.a(dVar2.f2942a, dVar2.f2943b), a2.a(dVar2.d(), dVar2.c()), f10, gVar);
                    } else {
                        if (h0Var2 instanceof d1.f0) {
                            f0Var = (d1.f0) h0Var2;
                            qVar2 = qVar;
                            iVar = f0Var.f19303f;
                            if (iVar != null) {
                                c1.e eVar2 = f0Var.f19302e;
                                float fB4 = c1.a.b(eVar2.f2953h);
                                h0Var.g(qVar2, d9.a.a(eVar2.f2946a, eVar2.f2947b), a2.a(eVar2.b(), eVar2.a()), pj.d(fB4, fB4), f10, gVar);
                            }
                        } else {
                            if (h0Var2 instanceof d1.d0) {
                                throw new bb.m(false);
                            }
                            qVar2 = qVar;
                            iVar = ((d1.d0) h0Var2).f19298e;
                        }
                        h0Var.A(iVar, qVar2, f10, gVar, 3);
                    }
                }
                this.P = h0Var2;
                this.N = new c1.f(bVar.f());
                this.O = h0Var.getLayoutDirection();
                this.Q = this.M;
            }
            h0VarE = this.M.e(bVar.f(), h0Var.getLayoutDirection(), h0Var);
            h0Var2 = h0VarE;
            zD = d1.u.d(this.J, d1.u.f19349g);
            gVar = f1.g.f21512a;
            if (zD) {
                j = this.J;
                if (h0Var2 instanceof d1.e0) {
                    c1.d dVar3 = ((d1.e0) h0Var2).f19300e;
                    h0Var.u(j, d9.a.a(dVar3.f2942a, dVar3.f2943b), a2.a(dVar3.d(), dVar3.c()), 1.0f, gVar, 3);
                    h0Var3 = h0Var;
                    gVar = gVar;
                } else {
                    h0Var3 = h0Var;
                    if (h0Var2 instanceof d1.f0) {
                        f0Var2 = (d1.f0) h0Var2;
                        iVar2 = f0Var2.f19303f;
                        if (iVar2 != null) {
                            h0Var3.d(iVar2, j, gVar);
                        } else {
                            c1.e eVar3 = f0Var2.f19302e;
                            float fB5 = c1.a.b(eVar3.f2953h);
                            long jA3 = d9.a.a(eVar3.f2946a, eVar3.f2947b);
                            long jA4 = a2.a(eVar3.b(), eVar3.a());
                            long jD2 = pj.d(fB5, fB5);
                            d1.s sVar2 = bVar.f21507a.f21505c;
                            float fD3 = c1.c.d(jA3);
                            float fE2 = c1.c.e(jA3);
                            float fD4 = c1.f.d(jA4) + c1.c.d(jA3);
                            float fB6 = c1.f.b(jA4) + c1.c.e(jA3);
                            float fB7 = c1.a.b(jD2);
                            float fC2 = c1.a.c(jD2);
                            d1.g gVarA2 = f1.b.a(bVar, j, gVar, 1.0f, 3);
                            gVar = gVar;
                            sVar2.e(fD3, fE2, fD4, fB6, fB7, fC2, gVarA2);
                        }
                    } else {
                        if (h0Var2 instanceof d1.d0) {
                            throw new bb.m(false);
                        }
                        h0Var3.d(((d1.d0) h0Var2).f19298e, j, gVar);
                    }
                }
            } else {
                h0Var3 = h0Var;
            }
            qVar = this.K;
            if (qVar != null) {
                f10 = this.L;
                if (h0Var2 instanceof d1.e0) {
                    c1.d dVar4 = ((d1.e0) h0Var2).f19300e;
                    h0Var3.e(qVar, d9.a.a(dVar4.f2942a, dVar4.f2943b), a2.a(dVar4.d(), dVar4.c()), f10, gVar);
                } else {
                    if (h0Var2 instanceof d1.f0) {
                        f0Var = (d1.f0) h0Var2;
                        qVar2 = qVar;
                        iVar = f0Var.f19303f;
                        if (iVar != null) {
                            c1.e eVar4 = f0Var.f19302e;
                            float fB8 = c1.a.b(eVar4.f2953h);
                            h0Var.g(qVar2, d9.a.a(eVar4.f2946a, eVar4.f2947b), a2.a(eVar4.b(), eVar4.a()), pj.d(fB8, fB8), f10, gVar);
                        }
                    } else {
                        if (h0Var2 instanceof d1.d0) {
                            throw new bb.m(false);
                        }
                        qVar2 = qVar;
                        iVar = ((d1.d0) h0Var2).f19298e;
                    }
                    h0Var.A(iVar, qVar2, f10, gVar, 3);
                }
            }
            this.P = h0Var2;
            this.N = new c1.f(bVar.f());
            this.O = h0Var.getLayoutDirection();
            this.Q = this.M;
        }
        h0Var.a();
    }
}
