package lf;

import android.content.Context;
import androidx.compose.foundation.layout.LayoutWeightElement;
import com.fatfrog.mchost.R;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class m6 implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27209a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f27210b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h6 f27211c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kg.a f27212d;

    public /* synthetic */ m6(String str, h6 h6Var, kg.a aVar, int i4) {
        this.f27210b = str;
        this.f27211c = h6Var;
        this.f27212d = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:125:0x0475  */
    /* JADX WARN: Code duplicated, block: B:62:0x01d1  */
    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        s1.h hVar;
        String str;
        s1.i iVar;
        s1.h hVar2;
        h6 h6Var;
        String str2;
        Object objI;
        Object objI2;
        switch (this.f27209a) {
            case 0:
                kg.a aVar = this.f27212d;
                String str3 = this.f27210b;
                h6 h6Var2 = this.f27211c;
                l0.o oVar = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar.E()) {
                    x0.l lVar = x0.l.f35300a;
                    x0.o oVarP = z7.e0.p(androidx.compose.foundation.layout.c.d(1.0f));
                    oVar.W(-483455358);
                    x.b bVar = x.i.f35176c;
                    x0.e eVar = x0.b.H;
                    q1.h0 h0VarA = x.s.a(bVar, eVar, oVar);
                    oVar.W(-1323940314);
                    int i4 = oVar.P;
                    l0.e1 e1VarO = oVar.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar2 = s1.j.f31843b;
                    t0.a aVarH = q1.v0.h(oVarP);
                    oVar.Z();
                    if (oVar.O) {
                        oVar.n(iVar2);
                    } else {
                        oVar.l0();
                    }
                    s1.h hVar3 = s1.j.f31847f;
                    l0.p.V(h0VarA, hVar3, oVar);
                    s1.h hVar4 = s1.j.f31846e;
                    l0.p.V(e1VarO, hVar4, oVar);
                    s1.h hVar5 = s1.j.f31848g;
                    if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i4))) {
                        l.c.r(i4, oVar, i4, hVar5);
                    }
                    l.c.v(oVar, aVarH, oVar, 0, 2058660585);
                    float f10 = 8;
                    float f11 = 16;
                    float f12 = 12;
                    x0.o oVarM = androidx.compose.foundation.layout.a.m(androidx.compose.foundation.layout.c.f1153a, f10, f12, f11, f10);
                    x0.f fVar = x0.b.F;
                    oVar.W(693286680);
                    q1.h0 h0VarA2 = x.a1.a(x.i.f35174a, fVar, oVar);
                    oVar.W(-1323940314);
                    int i10 = oVar.P;
                    l0.e1 e1VarO2 = oVar.o();
                    t0.a aVarH2 = q1.v0.h(oVarM);
                    oVar.Z();
                    if (oVar.O) {
                        oVar.n(iVar2);
                    } else {
                        oVar.l0();
                    }
                    l0.p.V(h0VarA2, hVar3, oVar);
                    l0.p.V(e1VarO2, hVar4, oVar);
                    if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i10))) {
                        l.c.r(i10, oVar, i10, hVar5);
                    }
                    l.c.v(oVar, aVarH2, oVar, 0, 2058660585);
                    j0.t1.i(aVar, null, false, null, null, q.f27351b2, oVar, 196608, 30);
                    we.c.c(oVar, androidx.compose.foundation.layout.c.o(lVar, 4));
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
                    }
                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true);
                    oVar.W(-483455358);
                    q1.h0 h0VarA3 = x.s.a(bVar, eVar, oVar);
                    oVar.W(-1323940314);
                    int i11 = oVar.P;
                    l0.e1 e1VarO3 = oVar.o();
                    t0.a aVarH3 = q1.v0.h(layoutWeightElement);
                    oVar.Z();
                    if (oVar.O) {
                        oVar.n(iVar2);
                    } else {
                        oVar.l0();
                    }
                    l0.p.V(h0VarA3, hVar3, oVar);
                    l0.p.V(e1VarO3, hVar4, oVar);
                    if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i11))) {
                        hVar = hVar5;
                        l.c.r(i11, oVar, i11, hVar);
                    } else {
                        hVar = hVar5;
                    }
                    l.c.v(oVar, aVarH3, oVar, 0, 2058660585);
                    Context context = qf.c.f30553c;
                    if (context != null) {
                        try {
                            objI2 = context.getString(R.string.sst_title);
                        } catch (Throwable th2) {
                            objI2 = cf.n5.i(th2);
                        }
                        if (objI2 instanceof vf.h) {
                            objI2 = null;
                        }
                        str = (String) objI2;
                        if (str == null) {
                            str = "Server statistics";
                        }
                    } else {
                        str = "Server statistics";
                    }
                    l0.i2 i2Var = j0.d7.f24060a;
                    j0.a7.b(str, null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar.l(i2Var)).f24012f, oVar, 384, 0, 65530);
                    a2.b0 b0Var = ((j0.c7) oVar.l(i2Var)).f24017l;
                    long j = of.k.f28743u;
                    s1.h hVar6 = hVar;
                    j0.a7.b(str3, null, j, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, b0Var, oVar, 384, 3120, 55290);
                    l0.o oVar2 = oVar;
                    l.c.w(oVar2, false, true, false, false);
                    l.c.w(oVar2, false, true, false, false);
                    x0.o oVarN = androidx.compose.foundation.layout.a.n(androidx.compose.foundation.layout.a.l(kb.a2.o(androidx.compose.foundation.layout.c.d(1.0f), kb.a2.l(oVar2)), f11, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 24, 7);
                    x.f fVar2 = new x.f(f12);
                    oVar2.W(-483455358);
                    q1.h0 h0VarA4 = x.s.a(fVar2, eVar, oVar2);
                    oVar2.W(-1323940314);
                    int i12 = oVar2.P;
                    l0.e1 e1VarO4 = oVar2.o();
                    t0.a aVarH4 = q1.v0.h(oVarN);
                    oVar2.Z();
                    if (oVar2.O) {
                        iVar = iVar2;
                        oVar2.n(iVar);
                    } else {
                        iVar = iVar2;
                        oVar2.l0();
                    }
                    l0.p.V(h0VarA4, hVar3, oVar2);
                    l0.p.V(e1VarO4, hVar4, oVar2);
                    if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i12))) {
                        hVar2 = hVar6;
                        l.c.r(i12, oVar2, i12, hVar2);
                    } else {
                        hVar2 = hVar6;
                    }
                    l.c.v(oVar2, aVarH4, oVar2, 0, 2058660585);
                    if (h6Var2 == null) {
                        oVar2.W(1531321410);
                        x0.o oVarJ = androidx.compose.foundation.layout.a.j(androidx.compose.foundation.layout.c.f1153a, 40);
                        x0.g gVar = x0.b.f35287d;
                        oVar2.W(733328855);
                        q1.h0 h0VarC = x.n.c(gVar, false, oVar2);
                        oVar2.W(-1323940314);
                        int i13 = oVar2.P;
                        l0.e1 e1VarO5 = oVar2.o();
                        t0.a aVarH5 = q1.v0.h(oVarJ);
                        oVar2.Z();
                        if (oVar2.O) {
                            oVar2.n(iVar);
                        } else {
                            oVar2.l0();
                        }
                        l0.p.V(h0VarC, hVar3, oVar2);
                        l0.p.V(e1VarO5, hVar4, oVar2);
                        if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i13))) {
                            l.c.r(i13, oVar2, i13, hVar2);
                        }
                        l.c.v(oVar2, aVarH5, oVar2, 0, 2058660585);
                        of.l.h(of.k.f28729f, null, oVar2, 6, 2);
                        oVar2 = oVar2;
                        l.c.w(oVar2, false, true, false, false);
                        oVar2.s(false);
                        h6Var = h6Var2;
                    } else {
                        h6Var = h6Var2;
                        if (h6Var.f27008a.f30976f.isEmpty()) {
                            oVar2.W(226484749);
                            qf.q5 q5Var = h6Var.f27008a;
                            if (q5Var.f30976f.isEmpty() && q5Var.f30972b == 0 && q5Var.f30971a == 0) {
                                oVar2.W(226548268);
                            } else {
                                oVar2.W(1531328104);
                                x.F0(h6Var, oVar2, 0);
                            }
                            oVar2.s(false);
                            x.t(0, oVar2);
                            oVar2.s(false);
                        } else {
                            oVar2.W(226640400);
                            x.F0(h6Var, oVar2, 0);
                            x.K0(h6Var.f27008a.f30975e, oVar2, 0);
                            x.r0(h6Var, oVar2, 0);
                            oVar2.s(false);
                        }
                    }
                    if (h6Var != null) {
                        oVar2.W(1531338592);
                        x.f fVar3 = new x.f(f10);
                        oVar2.W(693286680);
                        q1.h0 h0VarA5 = x.a1.a(fVar3, fVar, oVar2);
                        oVar2.W(-1323940314);
                        int i14 = oVar2.P;
                        l0.e1 e1VarO6 = oVar2.o();
                        t0.a aVarH6 = q1.v0.h(lVar);
                        oVar2.Z();
                        if (oVar2.O) {
                            oVar2.n(iVar);
                        } else {
                            oVar2.l0();
                        }
                        l0.p.V(h0VarA5, hVar3, oVar2);
                        l0.p.V(e1VarO6, hVar4, oVar2);
                        if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i14))) {
                            l.c.r(i14, oVar2, i14, hVar2);
                        }
                        aVarH6.invoke(new l0.r1(oVar2), oVar2, 0);
                        oVar2.W(2058660585);
                        of.f0.g(z7.e0.h(), null, androidx.compose.foundation.layout.c.l(lVar, 14), of.k.f28744v, oVar2, 3504, 0);
                        Context context2 = qf.c.f30553c;
                        if (context2 != null) {
                            try {
                                objI = context2.getString(R.string.sst_private);
                            } catch (Throwable th3) {
                                objI = cf.n5.i(th3);
                            }
                            if (objI instanceof vf.h) {
                                objI = null;
                            }
                            str2 = (String) objI;
                            if (str2 == null) {
                                str2 = "Statistics stay on this phone and are never sent anywhere.";
                            }
                        } else {
                            str2 = "Statistics stay on this phone and are never sent anywhere.";
                        }
                        j0.a7.b(str2, null, j, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar2.l(j0.d7.f24060a)).f24017l, oVar2, 384, 0, 65530);
                        l.c.w(oVar2, false, true, false, false);
                        oVar2.s(false);
                    } else {
                        oVar2.W(227265484);
                        oVar2.s(false);
                    }
                    l.c.w(oVar2, false, true, false, false);
                    l.c.w(oVar2, false, true, false, false);
                    break;
                } else {
                    oVar.Q();
                }
                return vf.r.f34459a;
            default:
                ((Integer) obj2).getClass();
                x.A0(this.f27210b, this.f27211c, this.f27212d, (l0.o) obj, l0.p.X(1));
                return vf.r.f34459a;
        }
    }

    public /* synthetic */ m6(kg.a aVar, String str, h6 h6Var) {
        this.f27212d = aVar;
        this.f27210b = str;
        this.f27211c = h6Var;
    }
}
