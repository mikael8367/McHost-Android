package j0;

import cf.sj;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e extends kotlin.jvm.internal.n implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t0.a f24062b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(t0.a aVar, int i4, byte b10) {
        super(2);
        this.f24061a = i4;
        this.f24062b = aVar;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        int i4 = this.f24061a;
        x.t tVar = x.t.f35249a;
        x0.l lVar = x0.l.f35300a;
        vf.r rVar = vf.r.f34459a;
        t0.a aVar = this.f24062b;
        switch (i4) {
            case 0:
                ((Number) obj2).intValue();
                float f10 = w.f24663a;
                float f11 = w.f24663a;
                f.b(aVar, (l0.o) obj, l0.p.X(439));
                break;
            case 1:
                l0.o oVar = (l0.o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && oVar.E()) {
                    oVar.Q();
                } else {
                    oVar.W(-483455358);
                    q1.h0 h0VarA = x.s.a(x.i.f35176c, x0.b.H, oVar);
                    oVar.W(-1323940314);
                    int i10 = oVar.P;
                    l0.e1 e1VarO = oVar.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar = s1.j.f31843b;
                    t0.a aVarH = q1.v0.h(lVar);
                    oVar.Z();
                    if (oVar.O) {
                        oVar.n(iVar);
                    } else {
                        oVar.l0();
                    }
                    l0.p.V(h0VarA, s1.j.f31847f, oVar);
                    l0.p.V(e1VarO, s1.j.f31846e, oVar);
                    s1.h hVar = s1.j.f31848g;
                    if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i10))) {
                        l.c.r(i10, oVar, i10, hVar);
                    }
                    l.c.s(0, aVarH, new l0.r1(oVar), oVar, 2058660585);
                    aVar.invoke(tVar, oVar, 6);
                    oVar.s(false);
                    com.google.android.recaptcha.internal.a.t(oVar, true, false, false);
                }
                break;
            case 2:
                l0.o oVar2 = (l0.o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    oVar2.W(-483455358);
                    q1.h0 h0VarA2 = x.s.a(x.i.f35176c, x0.b.H, oVar2);
                    oVar2.W(-1323940314);
                    int i11 = oVar2.P;
                    l0.e1 e1VarO2 = oVar2.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar2 = s1.j.f31843b;
                    t0.a aVarH2 = q1.v0.h(lVar);
                    oVar2.Z();
                    if (oVar2.O) {
                        oVar2.n(iVar2);
                    } else {
                        oVar2.l0();
                    }
                    l0.p.V(h0VarA2, s1.j.f31847f, oVar2);
                    l0.p.V(e1VarO2, s1.j.f31846e, oVar2);
                    s1.h hVar2 = s1.j.f31848g;
                    if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i11))) {
                        l.c.r(i11, oVar2, i11, hVar2);
                    }
                    l.c.s(0, aVarH2, new l0.r1(oVar2), oVar2, 2058660585);
                    aVar.invoke(tVar, oVar2, 6);
                    oVar2.s(false);
                    com.google.android.recaptcha.internal.a.t(oVar2, true, false, false);
                }
                break;
            case 3:
                l0.o oVar3 = (l0.o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && oVar3.E()) {
                    oVar3.Q();
                } else {
                    x0.o oVarA = androidx.compose.foundation.layout.c.a(lVar, k0.j.f25295c, k0.j.f25294b);
                    x0.g gVar = x0.b.f35287d;
                    oVar3.W(733328855);
                    q1.h0 h0VarC = x.n.c(gVar, false, oVar3);
                    oVar3.W(-1323940314);
                    int i12 = oVar3.P;
                    l0.e1 e1VarO3 = oVar3.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar3 = s1.j.f31843b;
                    t0.a aVarH3 = q1.v0.h(oVarA);
                    oVar3.Z();
                    if (oVar3.O) {
                        oVar3.n(iVar3);
                    } else {
                        oVar3.l0();
                    }
                    l0.p.V(h0VarC, s1.j.f31847f, oVar3);
                    l0.p.V(e1VarO3, s1.j.f31846e, oVar3);
                    s1.h hVar3 = s1.j.f31848g;
                    if (oVar3.O || !kotlin.jvm.internal.m.a(oVar3.M(), Integer.valueOf(i12))) {
                        l.c.r(i12, oVar3, i12, hVar3);
                    }
                    l.c.v(oVar3, aVarH3, oVar3, 0, 2058660585);
                    aVar.invoke(oVar3, 0);
                    oVar3.s(false);
                    oVar3.s(true);
                    oVar3.s(false);
                    oVar3.s(false);
                }
                break;
            case 4:
                l0.o oVar4 = (l0.o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && oVar4.E()) {
                    oVar4.Q();
                } else {
                    x0.o oVarL = androidx.compose.foundation.layout.c.l(lVar, k0.m.f25310a);
                    x0.g gVar2 = x0.b.f35287d;
                    oVar4.W(733328855);
                    q1.h0 h0VarC2 = x.n.c(gVar2, false, oVar4);
                    oVar4.W(-1323940314);
                    int i13 = oVar4.P;
                    l0.e1 e1VarO4 = oVar4.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar4 = s1.j.f31843b;
                    t0.a aVarH4 = q1.v0.h(oVarL);
                    oVar4.Z();
                    if (oVar4.O) {
                        oVar4.n(iVar4);
                    } else {
                        oVar4.l0();
                    }
                    l0.p.V(h0VarC2, s1.j.f31847f, oVar4);
                    l0.p.V(e1VarO4, s1.j.f31846e, oVar4);
                    s1.h hVar4 = s1.j.f31848g;
                    if (oVar4.O || !kotlin.jvm.internal.m.a(oVar4.M(), Integer.valueOf(i13))) {
                        l.c.r(i13, oVar4, i13, hVar4);
                    }
                    l.c.v(oVar4, aVarH4, oVar4, 0, 2058660585);
                    aVar.invoke(oVar4, 0);
                    oVar4.s(false);
                    oVar4.s(true);
                    oVar4.s(false);
                    oVar4.s(false);
                }
                break;
            default:
                ((Number) obj2).intValue();
                sj.b(aVar, (l0.o) obj, l0.p.X(7));
                break;
        }
        return rVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(t0.a aVar, int i4, int i10) {
        super(2);
        this.f24061a = i10;
        switch (i10) {
            case 5:
                this.f24062b = aVar;
                super(2);
                break;
            default:
                float f10 = w.f24663a;
                float f11 = w.f24663a;
                this.f24062b = aVar;
                break;
        }
    }
}
