package d0;

import androidx.compose.foundation.layout.LayoutWeightElement;
import cf.pj;
import com.unity3d.services.UnityAdsConstants;
import j0.d3;
import j0.i4;
import j0.v3;
import j0.y5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m0 extends kotlin.jvm.internal.n implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19134a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f19135b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f19136c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f19137d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(y5 y5Var, x0.o oVar, kg.f fVar, int i4) {
        super(2);
        this.f19134a = 4;
        this.f19137d = y5Var;
        this.f19135b = oVar;
        this.f19136c = fVar;
    }

    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v21 */
    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        ?? r7;
        float f10;
        int i4 = this.f19134a;
        int i10 = 6;
        x0.o oVarB = x0.l.f35300a;
        int i11 = 3;
        int i12 = 2;
        vf.r rVar = vf.r.f34459a;
        Object obj3 = this.f19136c;
        Object obj4 = this.f19137d;
        Object obj5 = this.f19135b;
        switch (i4) {
            case 0:
                ((Number) obj2).intValue();
                z0.f((x0.o) obj5, (f0.k1) obj4, (t0.a) obj3, (l0.o) obj, l0.p.X(449));
                return rVar;
            case 1:
                l0.o oVar = (l0.o) obj;
                f0.w0 w0Var = (f0.w0) obj4;
                if ((((Number) obj2).intValue() & 11) == 2 && oVar.E()) {
                    oVar.Q();
                } else {
                    x0.o oVar2 = (x0.o) obj5;
                    x0.o oVarA = androidx.compose.ui.input.key.a.a(n1.x.a(androidx.compose.foundation.b.a(androidx.compose.ui.focus.a.b(androidx.compose.ui.focus.a.a(androidx.compose.ui.layout.a.d(w0Var.e() ? n1.x.a(oVarB, rVar, new a0.j(w0Var, new f0.z(w0Var, 3), (ag.c) null, 24)) : oVarB, new f0.b0(w0Var, i11)), w0Var.f21474h), new f0.b0(w0Var, 4)), true, null), 8675309, new e5.a(new f0.b0(w0Var, 5), null)), new f0.b0(w0Var, i10));
                    if (w0Var.d() != null && w0Var.g()) {
                        f0.s sVarF = w0Var.f();
                        if (!(sVarF != null ? kotlin.jvm.internal.m.a(sVarF.f21439a, sVarF.f21440b) : true) && u.w0.a()) {
                            oVarB = x0.a.b(oVarB, new y1(w0Var, i12));
                        }
                    }
                    f0.y0.f(oVar2.j(oVarA.j(oVarB)), t0.f.b(oVar, 1375295262, new f0.a0(0, (t0.a) obj3, w0Var)), oVar, 48);
                }
                return rVar;
            case 2:
                l0.o oVar3 = (l0.o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && oVar3.E()) {
                    oVar3.Q();
                } else {
                    x0.o oVarO = kb.a2.o(androidx.compose.foundation.layout.a.o(androidx.compose.foundation.layout.a.l((x0.o) obj5, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, d3.f24041c, 1)), (u.n1) obj4);
                    t0.a aVar = (t0.a) obj3;
                    oVar3.W(-483455358);
                    q1.h0 h0VarA = x.s.a(x.i.f35176c, x0.b.H, oVar3);
                    oVar3.W(-1323940314);
                    int i13 = oVar3.P;
                    l0.e1 e1VarO = oVar3.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar = s1.j.f31843b;
                    t0.a aVarH = q1.v0.h(oVarO);
                    oVar3.Z();
                    if (oVar3.O) {
                        oVar3.n(iVar);
                    } else {
                        oVar3.l0();
                    }
                    l0.p.V(h0VarA, s1.j.f31847f, oVar3);
                    l0.p.V(e1VarO, s1.j.f31846e, oVar3);
                    s1.h hVar = s1.j.f31848g;
                    if (oVar3.O || !kotlin.jvm.internal.m.a(oVar3.M(), Integer.valueOf(i13))) {
                        l.c.r(i13, oVar3, i13, hVar);
                    }
                    l.c.s(0, aVarH, new l0.r1(oVar3), oVar3, 2058660585);
                    aVar.invoke(x.t.f35249a, oVar3, 6);
                    oVar3.s(false);
                    com.google.android.recaptcha.internal.a.t(oVar3, true, false, false);
                }
                return rVar;
            case 3:
                l0.o oVar4 = (l0.o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && oVar4.E()) {
                    oVar4.Q();
                } else {
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
                    }
                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                    if (((kg.e) obj5) != null) {
                        f10 = d3.f24040b;
                        r7 = 0;
                    } else {
                        r7 = 0;
                        f10 = 0;
                    }
                    x0.o oVarN = androidx.compose.foundation.layout.a.n(layoutWeightElement, f10, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, ((kg.e) obj4) != null ? d3.f24040b : (float) r7, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 10);
                    t0.a aVar2 = (t0.a) obj3;
                    oVar4.W(733328855);
                    q1.h0 h0VarC = x.n.c(x0.b.f35284a, r7, oVar4);
                    oVar4.W(-1323940314);
                    int i14 = oVar4.P;
                    l0.e1 e1VarO2 = oVar4.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar2 = s1.j.f31843b;
                    t0.a aVarH2 = q1.v0.h(oVarN);
                    oVar4.Z();
                    if (oVar4.O) {
                        oVar4.n(iVar2);
                    } else {
                        oVar4.l0();
                    }
                    l0.p.V(h0VarC, s1.j.f31847f, oVar4);
                    l0.p.V(e1VarO2, s1.j.f31846e, oVar4);
                    s1.h hVar2 = s1.j.f31848g;
                    if (oVar4.O || !kotlin.jvm.internal.m.a(oVar4.M(), Integer.valueOf(i14))) {
                        l.c.r(i14, oVar4, i14, hVar2);
                    }
                    l.c.v(oVar4, aVarH2, oVar4, 0, 2058660585);
                    aVar2.invoke(oVar4, 0);
                    oVar4.s(false);
                    oVar4.s(true);
                    oVar4.s(false);
                    oVar4.s(false);
                }
                return rVar;
            case 4:
                ((Number) obj2).intValue();
                j0.t1.p((y5) obj4, (x0.o) obj5, (kg.f) obj3, (l0.o) obj, l0.p.X(7));
                return rVar;
            case 5:
                l0.o oVar5 = (l0.o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && oVar5.E()) {
                    oVar5.Q();
                } else {
                    x0.o oVarC = androidx.compose.ui.layout.a.c(oVarB, "Container");
                    long j = ((c1.f) ((l0.t0) obj5).getValue()).f2957a;
                    float f11 = i4.f24233a;
                    x0.o oVarC2 = androidx.compose.ui.draw.a.c(oVarC, new v3((x.t0) obj4, 1 == true ? 1 : 0, j));
                    t0.a aVar3 = (t0.a) obj3;
                    oVar5.W(733328855);
                    q1.h0 h0VarC2 = x.n.c(x0.b.f35284a, true, oVar5);
                    oVar5.W(-1323940314);
                    int i15 = oVar5.P;
                    l0.e1 e1VarO3 = oVar5.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar3 = s1.j.f31843b;
                    t0.a aVarH3 = q1.v0.h(oVarC2);
                    oVar5.Z();
                    if (oVar5.O) {
                        oVar5.n(iVar3);
                    } else {
                        oVar5.l0();
                    }
                    l0.p.V(h0VarC2, s1.j.f31847f, oVar5);
                    l0.p.V(e1VarO3, s1.j.f31846e, oVar5);
                    s1.h hVar3 = s1.j.f31848g;
                    if (oVar5.O || !kotlin.jvm.internal.m.a(oVar5.M(), Integer.valueOf(i15))) {
                        l.c.r(i15, oVar5, i15, hVar3);
                    }
                    l.c.v(oVar5, aVarH3, oVar5, 0, 2058660585);
                    aVar3.invoke(oVar5, 0);
                    oVar5.s(false);
                    oVar5.s(true);
                    oVar5.s(false);
                    oVar5.s(false);
                }
                return rVar;
            case 6:
                ((Number) obj2).intValue();
                v6.a.a((r4.k) obj5, (u0.c) obj4, (t0.a) obj3, (l0.o) obj, l0.p.X(457));
                return rVar;
            case 7:
                l0.o oVar6 = (l0.o) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && oVar6.E()) {
                    oVar6.Q();
                } else {
                    t1.c1.a((t1.s) obj5, (t1.r0) obj4, (kg.e) obj3, oVar6, 72);
                }
                return rVar;
            case 8:
                ((Number) obj2).intValue();
                t1.c1.a((s1.b1) obj5, (t1.r0) obj4, (kg.e) obj3, (l0.o) obj, l0.p.X(73));
                return rVar;
            default:
                ((Number) obj2).intValue();
                pj.f((oj.a) obj5, (z.r) obj4, (q1.y0) obj3, (l0.o) obj, l0.p.X(577));
                return rVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m0(Object obj, Object obj2, Object obj3, int i4, int i10) {
        super(2);
        this.f19134a = i10;
        this.f19135b = obj;
        this.f19137d = obj2;
        this.f19136c = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m0(Object obj, Object obj2, kg.e eVar, int i4) {
        super(2);
        this.f19134a = i4;
        this.f19135b = obj;
        this.f19137d = obj2;
        this.f19136c = eVar;
    }
}
