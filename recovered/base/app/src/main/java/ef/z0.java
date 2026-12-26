package ef;

import androidx.compose.foundation.layout.LayoutWeightElement;
import cf.j5;
import com.fatfrog.mchost.R;
import j0.a7;
import j0.c7;
import j0.d7;
import kb.a2;
import l0.i2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class z0 implements kg.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q1 f21217b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f21218c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kg.a f21219d;

    public /* synthetic */ z0(q1 q1Var, boolean z2, kg.a aVar) {
        this.f21216a = 1;
        this.f21217b = q1Var;
        this.f21218c = z2;
        this.f21219d = aVar;
    }

    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
        boolean z2;
        boolean z8;
        boolean z10;
        boolean z11;
        int i4 = this.f21216a;
        vf.r rVar = vf.r.f34459a;
        x0.l lVar = x0.l.f35300a;
        boolean z12 = this.f21218c;
        switch (i4) {
            case 0:
                x.t ShopCard = (x.t) obj;
                l0.o oVar = (l0.o) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(ShopCard, "$this$ShopCard");
                if ((iIntValue & 17) == 16 && oVar.E()) {
                    oVar.Q();
                } else {
                    x0.f fVar = x0.b.F;
                    x.d dVar = x.i.f35174a;
                    x.f fVar2 = new x.f(12);
                    oVar.W(693286680);
                    q1.h0 h0VarA = x.a1.a(fVar2, fVar, oVar);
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
                    aVarH.invoke(new l0.r1(oVar), oVar, 0);
                    oVar.W(2058660585);
                    h1.f fVarR = j5.r();
                    long j = of.k.A;
                    p1.z(fVarR, j, oVar, 48, 0);
                    String strF = qf.c.f(R.string.c109s_month_title, "Premium for 30 days");
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
                    }
                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                    long j10 = of.k.f28742t;
                    i2 i2Var = d7.f24060a;
                    a7.b(strF, layoutWeightElement, j10, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar.l(i2Var)).f24014h, oVar, 384, 0, 65528);
                    p1.u(this.f21217b, "premium_month", true, null, of.a.Gold, this.f21219d, oVar, 25008, 8);
                    l.c.w(oVar, false, true, false, false);
                    a7.b(qf.c.f(R.string.c109s_month_terms, "30 days · one-time payment · does not renew"), null, j, 0L, f2.s.D, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar.l(i2Var)).f24015i, oVar, 196992, 0, 65498);
                    if (z12) {
                        oVar.W(524375984);
                        a7.b(qf.c.f(R.string.c109s_pass_added_after, "Bought days are added after your current Premium ends."), null, j10, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar.l(i2Var)).f24017l, oVar, 384, 0, 65530);
                        z2 = false;
                    } else {
                        z2 = false;
                        oVar.W(-924032049);
                    }
                    oVar.s(z2);
                }
                return rVar;
            case 1:
                x.t ShopCard2 = (x.t) obj;
                l0.o oVar2 = (l0.o) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(ShopCard2, "$this$ShopCard");
                if ((iIntValue2 & 17) == 16 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    x0.f fVar3 = x0.b.F;
                    x.d dVar2 = x.i.f35174a;
                    x.f fVar4 = new x.f(12);
                    oVar2.W(693286680);
                    q1.h0 h0VarA2 = x.a1.a(fVar4, fVar3, oVar2);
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
                    s1.h hVar2 = s1.j.f31847f;
                    l0.p.V(h0VarA2, hVar2, oVar2);
                    s1.h hVar3 = s1.j.f31846e;
                    l0.p.V(e1VarO2, hVar3, oVar2);
                    s1.h hVar4 = s1.j.f31848g;
                    if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i11))) {
                        l.c.r(i11, oVar2, i11, hVar4);
                    }
                    aVarH2.invoke(new l0.r1(oVar2), oVar2, 0);
                    oVar2.W(2058660585);
                    p1.z(a2.f(), 0L, oVar2, 0, 2);
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
                    }
                    LayoutWeightElement layoutWeightElement2 = new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                    oVar2.W(-483455358);
                    q1.h0 h0VarA3 = x.s.a(x.i.f35176c, x0.b.H, oVar2);
                    oVar2.W(-1323940314);
                    int i12 = oVar2.P;
                    l0.e1 e1VarO3 = oVar2.o();
                    t0.a aVarH3 = q1.v0.h(layoutWeightElement2);
                    oVar2.Z();
                    if (oVar2.O) {
                        oVar2.n(iVar2);
                    } else {
                        oVar2.l0();
                    }
                    l0.p.V(h0VarA3, hVar2, oVar2);
                    l0.p.V(e1VarO3, hVar3, oVar2);
                    if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i12))) {
                        l.c.r(i12, oVar2, i12, hVar4);
                    }
                    l.c.v(oVar2, aVarH3, oVar2, 0, 2058660585);
                    String strF2 = qf.c.f(R.string.t_aa862645db, "Extra server slot");
                    i2 i2Var2 = d7.f24060a;
                    a7.b(strF2, null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(i2Var2)).f24014h, oVar2, 384, 0, 65530);
                    String strF3 = qf.c.f(R.string.t_3ff76ddf2c, "One more saved server. One server runs at a time.");
                    a2.b0 b0Var = ((c7) oVar2.l(i2Var2)).f24017l;
                    long j11 = of.k.f28743u;
                    a7.b(strF3, null, j11, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, b0Var, oVar2, 384, 0, 65530);
                    l.c.w(oVar2, false, true, false, false);
                    q1 q1Var = this.f21217b;
                    p1.u(q1Var, "server_slot", !z12, null, null, this.f21219d, oVar2, 48, 24);
                    int i13 = q1Var.f21095h;
                    l.c.w(oVar2, false, true, false, false);
                    String strF4 = qf.c.f(R.string.t_e791ba0284, "Permanent · One-time purchase");
                    a2.b0 b0Var2 = ((c7) oVar2.l(i2Var2)).f24015i;
                    long j12 = of.k.f28729f;
                    a7.b(strF4, null, j12, 0L, f2.s.D, null, 0L, null, 0L, 0, false, 0, 0, b0Var2, oVar2, 196992, 0, 65498);
                    if (i13 > 0) {
                        oVar2.W(-2069729294);
                        a7.b(qf.c.b(new Object[]{Integer.valueOf(i13)}, R.string.t_fc4c2d5aa8, "%1$s purchased slots"), null, j12, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(i2Var2)).f24018m, oVar2, 384, 0, 65530);
                        z8 = false;
                    } else {
                        z8 = false;
                        oVar2.W(263055088);
                    }
                    oVar2.s(z8);
                    if (z12) {
                        oVar2.W(-2069723527);
                        a7.b(qf.c.f(R.string.t_c2af4d48ba, "More slots are already included with Premium."), null, j11, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(i2Var2)).f24017l, oVar2, 384, 0, 65530);
                        z10 = false;
                    } else {
                        z10 = false;
                        oVar2.W(263240592);
                    }
                    oVar2.s(z10);
                }
                return rVar;
            default:
                x.t ShopCard3 = (x.t) obj;
                l0.o oVar3 = (l0.o) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(ShopCard3, "$this$ShopCard");
                if ((iIntValue3 & 17) == 16 && oVar3.E()) {
                    oVar3.Q();
                } else {
                    x0.f fVar5 = x0.b.F;
                    x.d dVar3 = x.i.f35174a;
                    x.f fVar6 = new x.f(12);
                    oVar3.W(693286680);
                    q1.h0 h0VarA4 = x.a1.a(fVar6, fVar5, oVar3);
                    oVar3.W(-1323940314);
                    int i14 = oVar3.P;
                    l0.e1 e1VarO4 = oVar3.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar3 = s1.j.f31843b;
                    t0.a aVarH4 = q1.v0.h(lVar);
                    oVar3.Z();
                    if (oVar3.O) {
                        oVar3.n(iVar3);
                    } else {
                        oVar3.l0();
                    }
                    l0.p.V(h0VarA4, s1.j.f31847f, oVar3);
                    l0.p.V(e1VarO4, s1.j.f31846e, oVar3);
                    s1.h hVar5 = s1.j.f31848g;
                    if (oVar3.O || !kotlin.jvm.internal.m.a(oVar3.M(), Integer.valueOf(i14))) {
                        l.c.r(i14, oVar3, i14, hVar5);
                    }
                    aVarH4.invoke(new l0.r1(oVar3), oVar3, 0);
                    oVar3.W(2058660585);
                    h1.f fVarR2 = j5.r();
                    long j13 = of.k.A;
                    p1.z(fVarR2, j13, oVar3, 48, 0);
                    String strF5 = qf.c.f(R.string.shop_week_title, "Premium for 7 days");
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
                    }
                    LayoutWeightElement layoutWeightElement3 = new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                    long j14 = of.k.f28742t;
                    i2 i2Var3 = d7.f24060a;
                    a7.b(strF5, layoutWeightElement3, j14, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar3.l(i2Var3)).f24014h, oVar3, 384, 0, 65528);
                    p1.u(this.f21217b, "premium_week", true, null, of.a.Gold, this.f21219d, oVar3, 25008, 8);
                    l.c.w(oVar3, false, true, false, false);
                    a7.b(qf.c.f(R.string.shop_week_terms, "7 days · one-time payment · does not renew"), null, j13, 0L, f2.s.D, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar3.l(i2Var3)).f24015i, oVar3, 196992, 0, 65498);
                    if (z12) {
                        oVar3.W(389187016);
                        a7.b(qf.c.f(R.string.c109s_pass_added_after, "Bought days are added after your current Premium ends."), null, j14, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar3.l(i2Var3)).f24017l, oVar3, 384, 0, 65530);
                        z11 = false;
                    } else {
                        z11 = false;
                        oVar3.W(-819922761);
                    }
                    oVar3.s(z11);
                }
                return rVar;
        }
    }

    public /* synthetic */ z0(boolean z2, q1 q1Var, kg.a aVar, int i4) {
        this.f21216a = i4;
        this.f21218c = z2;
        this.f21217b = q1Var;
        this.f21219d = aVar;
    }
}
