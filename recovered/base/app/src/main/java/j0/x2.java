package j0;

import cf.th;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class x2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f24708a = 8;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f24709b = 12;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f24710c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f24711d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float f24712e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final float f24713f;

    static {
        float f10 = 16;
        f24710c = f10;
        f24711d = f10;
        f24712e = f10;
        f24713f = f10;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0044  */
    /* JADX WARN: Code duplicated, block: B:20:0x0047  */
    /* JADX WARN: Code duplicated, block: B:27:0x0067  */
    /* JADX WARN: Code duplicated, block: B:29:0x006e  */
    /* JADX WARN: Code duplicated, block: B:33:0x007d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x007f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0098  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:44:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:49:0x0113  */
    /* JADX WARN: Code duplicated, block: B:51:? A[RETURN, SYNTHETIC] */
    public static final void a(t0.a aVar, x0.o oVar, kg.e eVar, kg.e eVar2, kg.e eVar3, r2 r2Var, float f10, float f11, l0.o oVar2, int i4, int i10) {
        kg.e eVar4;
        int i11;
        float f12;
        float f13;
        int i12;
        t0.a aVarB;
        t0.a aVarB2;
        t0.a aVarB3;
        kg.e eVar5;
        float f14;
        float f15;
        l0.i1 i1VarW;
        oVar2.X(-1647707763);
        int i13 = i4 | (oVar2.g(oVar) ? 32 : 16);
        int i14 = i13 | 384;
        int i15 = i10 & 32;
        if (i15 == 0) {
            if ((i4 & 196608) == 0) {
                eVar4 = eVar3;
                i14 |= oVar2.i(eVar4) ? 131072 : 65536;
            }
            if (oVar2.g(r2Var)) {
                i11 = 1048576;
            } else {
                i11 = 524288;
            }
            if (((i14 | i11 | 113246208) & 38347923) == 38347922 || !oVar2.E()) {
                oVar2.S();
                if ((i4 & 1) != 0 || oVar2.C()) {
                    if (i15 != 0) {
                        eVar4 = null;
                    }
                    f12 = s2.f24545a;
                    f13 = f12;
                } else {
                    oVar2.Q();
                    f12 = f10;
                    f13 = f11;
                }
                oVar2.t();
                t0.a aVarB4 = t0.f.b(oVar2, -403249643, new f0.a0(r2Var, aVar, 4));
                i12 = 1;
                if (eVar != null) {
                    aVarB = t0.f.b(oVar2, -1020860251, new u2(r2Var, eVar, i12));
                } else {
                    aVarB = null;
                }
                if (eVar2 != null) {
                    aVarB2 = t0.f.b(oVar2, 1400509200, new u2(r2Var, eVar2, 0));
                } else {
                    aVarB2 = null;
                }
                if (eVar4 != null) {
                    aVarB3 = t0.f.b(oVar2, 1512306332, new u2(r2Var, eVar4, 2));
                } else {
                    aVarB3 = null;
                }
                x0.o oVarJ = y1.l.a(x0.l.f35300a, true, r0.f24506f).j(oVar);
                float f16 = s2.f24545a;
                d1.m0 m0VarA = b5.a(k0.p.f25335k, oVar2);
                long j = r2Var.f24509a;
                kg.e eVar6 = eVar4;
                long j10 = r2Var.f24510b;
                t0.a aVarB5 = t0.f.b(oVar2, 1502590376, new e0(aVarB2, aVarB3, aVarB4, (t0.a) null, aVarB));
                float f17 = f12;
                k6.a(oVarJ, m0VarA, j, j10, f17, f13, null, aVarB5, oVar2, 12804096, 64);
                eVar5 = eVar6;
                f14 = f17;
                f15 = f13;
            } else {
                oVar2.Q();
                f14 = f10;
                f15 = f11;
                eVar5 = eVar4;
            }
            i1VarW = oVar2.w();
            if (i1VarW != null) {
                i1VarW.f26296d = new t2(aVar, oVar, eVar, eVar2, eVar5, r2Var, f14, f15, i4, i10);
            }
        }
        i14 = 196992 | i13;
        eVar4 = eVar3;
        if (oVar2.g(r2Var)) {
            i11 = 1048576;
        } else {
            i11 = 524288;
        }
        if (((i14 | i11 | 113246208) & 38347923) == 38347922) {
            oVar2.S();
            if ((i4 & 1) != 0) {
                if (i15 != 0) {
                    eVar4 = null;
                }
                f12 = s2.f24545a;
                f13 = f12;
            } else {
                if (i15 != 0) {
                    eVar4 = null;
                }
                f12 = s2.f24545a;
                f13 = f12;
            }
            oVar2.t();
            t0.a aVarB6 = t0.f.b(oVar2, -403249643, new f0.a0(r2Var, aVar, 4));
            i12 = 1;
            if (eVar != null) {
                aVarB = t0.f.b(oVar2, -1020860251, new u2(r2Var, eVar, i12));
            } else {
                aVarB = null;
            }
            if (eVar2 != null) {
                aVarB2 = t0.f.b(oVar2, 1400509200, new u2(r2Var, eVar2, 0));
            } else {
                aVarB2 = null;
            }
            if (eVar4 != null) {
                aVarB3 = t0.f.b(oVar2, 1512306332, new u2(r2Var, eVar4, 2));
            } else {
                aVarB3 = null;
            }
            x0.o oVarJ2 = y1.l.a(x0.l.f35300a, true, r0.f24506f).j(oVar);
            float f18 = s2.f24545a;
            d1.m0 m0VarA2 = b5.a(k0.p.f25335k, oVar2);
            long j11 = r2Var.f24509a;
            kg.e eVar7 = eVar4;
            long j12 = r2Var.f24510b;
            t0.a aVarB7 = t0.f.b(oVar2, 1502590376, new e0(aVarB2, aVarB3, aVarB6, (t0.a) null, aVarB));
            float f19 = f12;
            k6.a(oVarJ2, m0VarA2, j11, j12, f19, f13, null, aVarB7, oVar2, 12804096, 64);
            eVar5 = eVar7;
            f14 = f19;
            f15 = f13;
        } else {
            oVar2.S();
            if ((i4 & 1) != 0) {
                if (i15 != 0) {
                    eVar4 = null;
                }
                f12 = s2.f24545a;
                f13 = f12;
            } else {
                if (i15 != 0) {
                    eVar4 = null;
                }
                f12 = s2.f24545a;
                f13 = f12;
            }
            oVar2.t();
            t0.a aVarB8 = t0.f.b(oVar2, -403249643, new f0.a0(r2Var, aVar, 4));
            i12 = 1;
            if (eVar != null) {
                aVarB = t0.f.b(oVar2, -1020860251, new u2(r2Var, eVar, i12));
            } else {
                aVarB = null;
            }
            if (eVar2 != null) {
                aVarB2 = t0.f.b(oVar2, 1400509200, new u2(r2Var, eVar2, 0));
            } else {
                aVarB2 = null;
            }
            if (eVar4 != null) {
                aVarB3 = t0.f.b(oVar2, 1512306332, new u2(r2Var, eVar4, 2));
            } else {
                aVarB3 = null;
            }
            x0.o oVarJ3 = y1.l.a(x0.l.f35300a, true, r0.f24506f).j(oVar);
            float f110 = s2.f24545a;
            d1.m0 m0VarA3 = b5.a(k0.p.f25335k, oVar2);
            long j13 = r2Var.f24509a;
            kg.e eVar8 = eVar4;
            long j14 = r2Var.f24510b;
            t0.a aVarB9 = t0.f.b(oVar2, 1502590376, new e0(aVarB2, aVarB3, aVarB8, (t0.a) null, aVarB));
            float f111 = f12;
            k6.a(oVarJ3, m0VarA3, j13, j14, f111, f13, null, aVarB9, oVar2, 12804096, 64);
            eVar5 = eVar8;
            f14 = f111;
            f15 = f13;
        }
        i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new t2(aVar, oVar, eVar, eVar2, eVar5, r2Var, f14, f15, i4, i10);
        }
    }

    public static final void b(kg.e eVar, kg.e eVar2, t0.a aVar, kg.e eVar3, kg.e eVar4, l0.o oVar, int i4) {
        int i10;
        int i11 = 0;
        oVar.X(2052297037);
        if ((i4 & 6) == 0) {
            i10 = (oVar.i(eVar) ? 4 : 2) | i4;
        } else {
            i10 = i4;
        }
        if ((i4 & 48) == 0) {
            i10 |= oVar.i(eVar2) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i10 |= oVar.i(aVar) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i10 |= oVar.i(eVar3) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i10 |= oVar.i(eVar4) ? 16384 : 8192;
        }
        if ((i10 & 9363) == 9362 && oVar.E()) {
            oVar.Q();
        } else {
            m2.l lVar = (m2.l) oVar.l(t1.c1.f32539k);
            List listF = th.F(aVar, eVar3 == null ? o1.f24425a : eVar3, eVar4 == null ? o1.f24426b : eVar4, eVar == null ? o1.f24427c : eVar, eVar2 == null ? o1.f24428d : eVar2);
            oVar.W(1361340338);
            boolean zG = oVar.g(lVar);
            Object objM = oVar.M();
            Object obj = l0.k.f26310a;
            if (zG || objM == obj) {
                objM = new v2(lVar);
                oVar.i0(objM);
            }
            Object obj2 = (v2) objM;
            oVar.s(false);
            oVar.W(1399185516);
            t0.a aVar2 = new t0.a(-1953651383, new d0.s(listF, 8), true);
            oVar.W(1157296644);
            boolean zG2 = oVar.g(obj2);
            Object objM2 = oVar.M();
            if (zG2 || objM2 == obj) {
                objM2 = new q1.k0(obj2, i11);
                oVar.i0(objM2);
            }
            oVar.s(false);
            q1.h0 h0Var = (q1.h0) objM2;
            oVar.W(-1323940314);
            int i12 = oVar.P;
            l0.e1 e1VarO = oVar.o();
            s1.k.f31854y.getClass();
            kg.a aVar3 = s1.j.f31843b;
            t0.a aVarH = q1.v0.h(x0.l.f35300a);
            oVar.Z();
            if (oVar.O) {
                oVar.n(aVar3);
            } else {
                oVar.l0();
            }
            l0.p.V(h0Var, s1.j.f31847f, oVar);
            l0.p.V(e1VarO, s1.j.f31846e, oVar);
            s1.h hVar = s1.j.f31848g;
            if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i12))) {
                l.c.r(i12, oVar, i12, hVar);
            }
            l.c.v(oVar, aVarH, oVar, 0, 2058660585);
            aVar2.invoke(oVar, 0);
            oVar.s(false);
            oVar.s(true);
            oVar.s(false);
            oVar.s(false);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new f6.d(eVar, eVar2, aVar, eVar3, eVar4, i4, 1);
        }
    }

    public static final void c(long j, k0.d0 d0Var, kg.e eVar, l0.o oVar, int i4) {
        int i10;
        oVar.X(1133967795);
        if ((i4 & 6) == 0) {
            i10 = (oVar.f(j) ? 4 : 2) | i4;
        } else {
            i10 = i4;
        }
        if ((i4 & 48) == 0) {
            i10 |= oVar.g(d0Var) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i10 |= oVar.i(eVar) ? 256 : 128;
        }
        if ((i10 & 147) == 146 && oVar.E()) {
            oVar.Q();
        } else {
            t1.o(j, d7.a((c7) oVar.l(d7.f24060a), d0Var), eVar, oVar, i10 & 910);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new l4(j, d0Var, eVar, i4, 2);
        }
    }
}
