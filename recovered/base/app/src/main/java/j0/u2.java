package j0;

import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u2 extends kotlin.jvm.internal.n implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r2 f24612b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kg.e f24613c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u2(r2 r2Var, kg.e eVar, int i4) {
        super(2);
        this.f24611a = i4;
        this.f24612b = r2Var;
        this.f24613c = eVar;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        switch (this.f24611a) {
            case 0:
                l0.o oVar = (l0.o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && oVar.E()) {
                    oVar.Q();
                } else {
                    x0.o oVarN = androidx.compose.foundation.layout.a.n(x0.l.f35300a, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, x2.f24712e, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 11);
                    oVar.W(733328855);
                    q1.h0 h0VarC = x.n.c(x0.b.f35284a, false, oVar);
                    oVar.W(-1323940314);
                    int i4 = oVar.P;
                    l0.e1 e1VarO = oVar.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar = s1.j.f31843b;
                    t0.a aVarH = q1.v0.h(oVarN);
                    oVar.Z();
                    if (oVar.O) {
                        oVar.n(iVar);
                    } else {
                        oVar.l0();
                    }
                    l0.p.V(h0VarC, s1.j.f31847f, oVar);
                    l0.p.V(e1VarO, s1.j.f31846e, oVar);
                    s1.h hVar = s1.j.f31848g;
                    if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i4))) {
                        l.c.r(i4, oVar, i4, hVar);
                    }
                    l.c.s(0, aVarH, new l0.r1(oVar), oVar, 2058660585);
                    l0.p.a(s1.f24544a.a(new d1.u(this.f24612b.f24511c)), this.f24613c, oVar, 0);
                    l.c.w(oVar, false, true, false, false);
                }
                break;
            case 1:
                l0.o oVar2 = (l0.o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    x2.c(this.f24612b.f24512d, k0.p.f25332g, this.f24613c, oVar2, 48);
                }
                break;
            default:
                l0.o oVar3 = (l0.o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && oVar3.E()) {
                    oVar3.Q();
                } else {
                    x0.o oVarN2 = androidx.compose.foundation.layout.a.n(x0.l.f35300a, x2.f24713f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 14);
                    oVar3.W(733328855);
                    q1.h0 h0VarC2 = x.n.c(x0.b.f35284a, false, oVar3);
                    oVar3.W(-1323940314);
                    int i10 = oVar3.P;
                    l0.e1 e1VarO2 = oVar3.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar2 = s1.j.f31843b;
                    t0.a aVarH2 = q1.v0.h(oVarN2);
                    oVar3.Z();
                    if (oVar3.O) {
                        oVar3.n(iVar2);
                    } else {
                        oVar3.l0();
                    }
                    l0.p.V(h0VarC2, s1.j.f31847f, oVar3);
                    l0.p.V(e1VarO2, s1.j.f31846e, oVar3);
                    s1.h hVar2 = s1.j.f31848g;
                    if (oVar3.O || !kotlin.jvm.internal.m.a(oVar3.M(), Integer.valueOf(i10))) {
                        l.c.r(i10, oVar3, i10, hVar2);
                    }
                    l.c.s(0, aVarH2, new l0.r1(oVar3), oVar3, 2058660585);
                    x2.c(this.f24612b.f24513e, k0.p.f25334i, this.f24613c, oVar3, 48);
                    l.c.w(oVar3, false, true, false, false);
                }
                break;
        }
        return vf.r.f34459a;
    }
}
