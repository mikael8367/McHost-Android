package d0;

import cf.l3;
import com.unity3d.services.UnityAdsConstants;
import l0.h2;
import lf.p3;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class y1 extends kotlin.jvm.internal.n implements kg.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f19259b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y1(Object obj, int i4) {
        super(3);
        this.f19258a = i4;
        this.f19259b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0086  */
    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
        long jA;
        int i4 = this.f19258a;
        x0.l lVar = x0.l.f35300a;
        int i10 = 3;
        int i11 = 8;
        int i12 = 1;
        wf.u uVar = wf.u.f35061a;
        l0.o0 o0Var = l0.k.f26310a;
        int i13 = 0;
        Object obj4 = this.f19259b;
        switch (i4) {
            case 0:
                long j = ((m2.a) obj3).f28095a;
                androidx.compose.foundation.layout.c.b(lVar, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 3);
                long j10 = ((x1) obj4).f19250f;
                q1.q0 q0VarB = ((q1.g0) obj2).B(m2.a.a(j, l3.n((int) (j10 >> 32), m2.a.j(j), m2.a.h(j)), 0, l3.n((int) (j10 & 4294967295L), m2.a.i(j), m2.a.g(j)), 0, 10));
                return ((q1.j0) obj).E(q0VarB.f30208a, q0VarB.f30209b, uVar, new a1.h(q0VarB, i12));
            case 1:
                l0.o oVar = (l0.o) obj2;
                ((Number) obj3).intValue();
                oVar.W(1582736677);
                m2.b bVar = (m2.b) oVar.l(t1.c1.f32534e);
                f2.h hVar = (f2.h) oVar.l(t1.c1.f32537h);
                m2.l lVar2 = (m2.l) oVar.l(t1.c1.f32539k);
                a2.b0 b0Var = (a2.b0) obj4;
                oVar.W(511388516);
                boolean zG = oVar.g(b0Var) | oVar.g(lVar2);
                Object objM = oVar.M();
                if (zG || objM == o0Var) {
                    objM = cf.g1.p(b0Var, lVar2);
                    oVar.i0(objM);
                }
                oVar.s(false);
                a2.b0 b0Var2 = (a2.b0) objM;
                oVar.W(511388516);
                boolean zG2 = oVar.g(hVar) | oVar.g(b0Var2);
                Object objM2 = oVar.M();
                if (zG2 || objM2 == o0Var) {
                    a2.v vVar = b0Var2.f61a;
                    f2.i iVar = vVar.f131f;
                    f2.s sVar = vVar.f128c;
                    if (sVar == null) {
                        sVar = f2.s.f21564e;
                    }
                    f2.o oVar2 = vVar.f129d;
                    int i14 = oVar2 != null ? oVar2.f21558a : 0;
                    f2.p pVar = vVar.f130e;
                    objM2 = ((f2.j) hVar).b(iVar, sVar, i14, pVar != null ? pVar.f21559a : 1);
                    oVar.i0(objM2);
                }
                oVar.s(false);
                h2 h2Var = (h2) objM2;
                oVar.W(-492369756);
                Object objM3 = oVar.M();
                Object obj5 = objM3;
                if (objM3 == o0Var) {
                    Object value = h2Var.getValue();
                    x1 x1Var = new x1();
                    x1Var.f19245a = lVar2;
                    x1Var.f19246b = bVar;
                    x1Var.f19247c = hVar;
                    x1Var.f19248d = b0Var;
                    x1Var.f19249e = value;
                    x1Var.f19250f = m1.a(b0Var, bVar, hVar, m1.f19138a, 1);
                    oVar.i0(x1Var);
                    obj5 = x1Var;
                }
                oVar.s(false);
                x1 x1Var2 = (x1) obj5;
                Object value2 = h2Var.getValue();
                if (lVar2 != x1Var2.f19245a || !kotlin.jvm.internal.m.a(bVar, x1Var2.f19246b) || !kotlin.jvm.internal.m.a(hVar, x1Var2.f19247c) || !kotlin.jvm.internal.m.a(b0Var2, x1Var2.f19248d) || !kotlin.jvm.internal.m.a(value2, x1Var2.f19249e)) {
                    x1Var2.f19245a = lVar2;
                    x1Var2.f19246b = bVar;
                    x1Var2.f19247c = hVar;
                    x1Var2.f19248d = b0Var2;
                    x1Var2.f19249e = value2;
                    x1Var2.f19250f = m1.a(b0Var2, bVar, hVar, m1.f19138a, 1);
                }
                x0.o oVarB = androidx.compose.ui.layout.a.b(lVar, new y1(x1Var2, i13));
                oVar.s(false);
                return oVarB;
            case 2:
                x0.o oVar3 = (x0.o) obj;
                l0.o oVar4 = (l0.o) obj2;
                ((Number) obj3).intValue();
                oVar4.W(-1914520728);
                m2.b bVar2 = (m2.b) oVar4.l(t1.c1.f32534e);
                oVar4.W(-492369756);
                Object objM4 = oVar4.M();
                if (objM4 == o0Var) {
                    objM4 = l0.p.M(new m2.k(0L), l0.o0.f26392e);
                    oVar4.i0(objM4);
                }
                oVar4.s(false);
                l0.t0 t0Var = (l0.t0) objM4;
                a0.g gVar = new a0.g(i11, (f0.w0) obj4, t0Var);
                oVar4.W(-1347892975);
                boolean zG3 = oVar4.g(t0Var) | oVar4.g(bVar2);
                Object objM5 = oVar4.M();
                if (zG3 || objM5 == o0Var) {
                    objM5 = new f0.a1(bVar2, t0Var, i12);
                    oVar4.i0(objM5);
                }
                oVar4.s(false);
                t.k kVar = f0.s0.f21442a;
                x0.o oVarB2 = x0.a.b(oVar3, new s1(gVar, (kg.c) objM5));
                oVar4.s(false);
                return oVarB2;
            case 3:
                x0.o oVar5 = (x0.o) obj;
                l0.o oVar6 = (l0.o) obj2;
                ((Number) obj3).intValue();
                oVar6.W(1980580247);
                m2.b bVar3 = (m2.b) oVar6.l(t1.c1.f32534e);
                oVar6.W(-492369756);
                Object objM6 = oVar6.M();
                if (objM6 == o0Var) {
                    objM6 = l0.p.M(new m2.k(0L), l0.o0.f26392e);
                    oVar6.i0(objM6);
                }
                oVar6.s(false);
                l0.t0 t0Var2 = (l0.t0) objM6;
                a0.g gVar2 = new a0.g(9, (f0.k1) obj4, t0Var2);
                oVar6.W(-753410549);
                boolean zG4 = oVar6.g(t0Var2) | oVar6.g(bVar3);
                Object objM7 = oVar6.M();
                if (zG4 || objM7 == o0Var) {
                    objM7 = new f0.a1(bVar3, t0Var2, i10);
                    oVar6.i0(objM7);
                }
                oVar6.s(false);
                t.k kVar2 = f0.s0.f21442a;
                x0.o oVarB3 = x0.a.b(oVar5, new s1(gVar2, (kg.c) objM7));
                oVar6.s(false);
                return oVarB3;
            case 4:
                l0.o oVar7 = ((l0.r1) obj).f26409a;
                l0.o oVar8 = (l0.o) obj2;
                ((Number) obj3).intValue();
                int i15 = oVar8.P;
                x0.o oVarC = x0.a.c(oVar8, (x0.o) obj4);
                oVar7.W(509942095);
                s1.k.f31854y.getClass();
                l0.p.V(oVarC, s1.j.f31845d, oVar7);
                s1.h hVar2 = s1.j.f31848g;
                if (oVar7.O || !kotlin.jvm.internal.m.a(oVar7.M(), Integer.valueOf(i15))) {
                    l.c.r(i15, oVar7, i15, hVar2);
                }
                oVar7.s(false);
                return vf.r.f34459a;
            case 5:
                q1.q0 q0VarB2 = ((q1.g0) obj2).B(((m2.a) obj3).f28095a);
                return ((q1.j0) obj).E(q0VarB2.f30208a, q0VarB2.f30209b, uVar, new p3(12, q0VarB2, (s.t) obj4));
            case 6:
                q1.j0 j0Var = (q1.j0) obj;
                q1.q0 q0VarB3 = ((q1.g0) obj2).B(((m2.a) obj3).f28095a);
                if (j0Var.V()) {
                    Boolean bool = (Boolean) ((t.y0) obj4).f32481c.getValue();
                    bool.booleanValue();
                    jA = bool.booleanValue() ? cf.e1.a(q0VarB3.f30208a, q0VarB3.f30209b) : 0L;
                }
                return j0Var.E((int) (jA >> 32), (int) (4294967295L & jA), uVar, new a1.h(q0VarB3, i11));
            default:
                l0.o oVar9 = (l0.o) obj2;
                ((Number) obj3).intValue();
                oVar9.W(-1608161351);
                kg.c cVar = (kg.c) obj4;
                oVar9.W(1157296644);
                boolean zG5 = oVar9.g(cVar);
                Object objM8 = oVar9.M();
                if (zG5 || objM8 == o0Var) {
                    objM8 = new x.u(cVar);
                    oVar9.i0(objM8);
                }
                oVar9.s(false);
                x.u uVar2 = (x.u) objM8;
                oVar9.s(false);
                return uVar2;
        }
    }
}
