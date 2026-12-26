package kf;

import l0.e1;
import q1.v0;
import x.t0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class o implements kg.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26024a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t0.a f26025b;

    public /* synthetic */ o(t0.a aVar, int i4) {
        this.f26024a = i4;
        this.f26025b = aVar;
    }

    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
        int i4 = this.f26024a;
        x0.l lVar = x0.l.f35300a;
        vf.r rVar = vf.r.f34459a;
        t0.a aVar = this.f26025b;
        switch (i4) {
            case 0:
                t0 padding = (t0) obj;
                l0.o oVar = (l0.o) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(padding, "padding");
                if ((iIntValue & 6) == 0) {
                    iIntValue |= oVar.g(padding) ? 4 : 2;
                }
                if ((iIntValue & 19) == 18 && oVar.E()) {
                    oVar.Q();
                } else {
                    x0.o oVarI = androidx.compose.foundation.layout.a.i(lVar, padding);
                    oVar.W(733328855);
                    q1.h0 h0VarC = x.n.c(x0.b.f35284a, false, oVar);
                    oVar.W(-1323940314);
                    int i10 = oVar.P;
                    e1 e1VarO = oVar.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar = s1.j.f31843b;
                    t0.a aVarH = v0.h(oVarI);
                    oVar.Z();
                    if (oVar.O) {
                        oVar.n(iVar);
                    } else {
                        oVar.l0();
                    }
                    l0.p.V(h0VarC, s1.j.f31847f, oVar);
                    l0.p.V(e1VarO, s1.j.f31846e, oVar);
                    s1.h hVar = s1.j.f31848g;
                    if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i10))) {
                        l.c.r(i10, oVar, i10, hVar);
                    }
                    l.c.v(oVar, aVarH, oVar, 0, 2058660585);
                    aVar.invoke(oVar, 0);
                    oVar.s(false);
                    oVar.s(true);
                    oVar.s(false);
                    oVar.s(false);
                }
                break;
            case 1:
                y.c item = (y.c) obj;
                l0.o oVar2 = (l0.o) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(item, "$this$item");
                if ((iIntValue2 & 17) == 16 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    aVar.invoke(Boolean.TRUE, oVar2, 54);
                }
                break;
            case 2:
                x.t SlotBox = (x.t) obj;
                l0.o oVar3 = (l0.o) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(SlotBox, "$this$SlotBox");
                if ((iIntValue3 & 17) == 16 && oVar3.E()) {
                    oVar3.Q();
                } else {
                    aVar.invoke(oVar3, 0);
                }
                break;
            case 3:
                x.t SlotBox2 = (x.t) obj;
                l0.o oVar4 = (l0.o) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(SlotBox2, "$this$SlotBox");
                if ((iIntValue4 & 17) == 16 && oVar4.E()) {
                    oVar4.Q();
                } else {
                    aVar.invoke(oVar4, 0);
                }
                break;
            case 4:
                s.p AnimatedVisibility = (s.p) obj;
                l0.o oVar5 = (l0.o) obj2;
                ((Integer) obj3).getClass();
                kotlin.jvm.internal.m.f(AnimatedVisibility, "$this$AnimatedVisibility");
                x.d dVar = x.i.f35174a;
                x.f fVar = new x.f(8);
                oVar5.W(-483455358);
                q1.h0 h0VarA = x.s.a(fVar, x0.b.H, oVar5);
                oVar5.W(-1323940314);
                int i11 = oVar5.P;
                e1 e1VarO2 = oVar5.o();
                s1.k.f31854y.getClass();
                s1.i iVar2 = s1.j.f31843b;
                t0.a aVarH2 = v0.h(lVar);
                oVar5.Z();
                if (oVar5.O) {
                    oVar5.n(iVar2);
                } else {
                    oVar5.l0();
                }
                l0.p.V(h0VarA, s1.j.f31847f, oVar5);
                l0.p.V(e1VarO2, s1.j.f31846e, oVar5);
                s1.h hVar2 = s1.j.f31848g;
                if (oVar5.O || !kotlin.jvm.internal.m.a(oVar5.M(), Integer.valueOf(i11))) {
                    l.c.r(i11, oVar5, i11, hVar2);
                }
                l.c.v(oVar5, aVarH2, oVar5, 0, 2058660585);
                aVar.invoke(oVar5, 0);
                oVar5.s(false);
                oVar5.s(true);
                oVar5.s(false);
                oVar5.s(false);
                break;
            case 5:
                s.p AnimatedVisibility2 = (s.p) obj;
                l0.o oVar6 = (l0.o) obj2;
                ((Integer) obj3).getClass();
                kotlin.jvm.internal.m.f(AnimatedVisibility2, "$this$AnimatedVisibility");
                x.d dVar2 = x.i.f35174a;
                x.f fVar2 = new x.f(8);
                oVar6.W(-483455358);
                q1.h0 h0VarA2 = x.s.a(fVar2, x0.b.H, oVar6);
                oVar6.W(-1323940314);
                int i12 = oVar6.P;
                e1 e1VarO3 = oVar6.o();
                s1.k.f31854y.getClass();
                s1.i iVar3 = s1.j.f31843b;
                t0.a aVarH3 = v0.h(lVar);
                oVar6.Z();
                if (oVar6.O) {
                    oVar6.n(iVar3);
                } else {
                    oVar6.l0();
                }
                l0.p.V(h0VarA2, s1.j.f31847f, oVar6);
                l0.p.V(e1VarO3, s1.j.f31846e, oVar6);
                s1.h hVar3 = s1.j.f31848g;
                if (oVar6.O || !kotlin.jvm.internal.m.a(oVar6.M(), Integer.valueOf(i12))) {
                    l.c.r(i12, oVar6, i12, hVar3);
                }
                l.c.v(oVar6, aVarH3, oVar6, 0, 2058660585);
                aVar.invoke(oVar6, 0);
                oVar6.s(false);
                oVar6.s(true);
                oVar6.s(false);
                oVar6.s(false);
                break;
            default:
                s.p AnimatedVisibility3 = (s.p) obj;
                l0.o oVar7 = (l0.o) obj2;
                ((Integer) obj3).getClass();
                kotlin.jvm.internal.m.f(AnimatedVisibility3, "$this$AnimatedVisibility");
                x.d dVar3 = x.i.f35174a;
                x.f fVar3 = new x.f(8);
                oVar7.W(-483455358);
                q1.h0 h0VarA3 = x.s.a(fVar3, x0.b.H, oVar7);
                oVar7.W(-1323940314);
                int i13 = oVar7.P;
                e1 e1VarO4 = oVar7.o();
                s1.k.f31854y.getClass();
                s1.i iVar4 = s1.j.f31843b;
                t0.a aVarH4 = v0.h(lVar);
                oVar7.Z();
                if (oVar7.O) {
                    oVar7.n(iVar4);
                } else {
                    oVar7.l0();
                }
                l0.p.V(h0VarA3, s1.j.f31847f, oVar7);
                l0.p.V(e1VarO4, s1.j.f31846e, oVar7);
                s1.h hVar4 = s1.j.f31848g;
                if (oVar7.O || !kotlin.jvm.internal.m.a(oVar7.M(), Integer.valueOf(i13))) {
                    l.c.r(i13, oVar7, i13, hVar4);
                }
                l.c.v(oVar7, aVarH4, oVar7, 0, 2058660585);
                aVar.invoke(oVar7, 0);
                oVar7.s(false);
                oVar7.s(true);
                oVar7.s(false);
                oVar7.s(false);
                break;
        }
        return rVar;
    }
}
