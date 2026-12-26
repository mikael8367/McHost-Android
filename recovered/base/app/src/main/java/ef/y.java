package ef;

import android.content.Context;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import cf.j5;
import cf.n5;
import com.fatfrog.mchost.R;
import j0.a7;
import j0.c7;
import j0.d7;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class y implements kg.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21199a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q1 f21200b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kg.a f21201c;

    public /* synthetic */ y(q1 q1Var, kg.a aVar, int i4) {
        this.f21199a = i4;
        this.f21200b = q1Var;
        this.f21201c = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:116:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:48:0x00df  */
    /* JADX WARN: Code duplicated, block: B:94:0x0232  */
    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
        String str;
        String str2;
        Object objI;
        Object objI2;
        String str3;
        Object objI3;
        Object objI4;
        switch (this.f21199a) {
            case 0:
                q1 q1Var = this.f21200b;
                kg.a aVar = this.f21201c;
                x.t PurchaseSurface = (x.t) obj;
                l0.o oVar = (l0.o) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(PurchaseSurface, "$this$PurchaseSurface");
                if ((iIntValue & 17) != 16 || !oVar.E()) {
                    x0.l lVar = x0.l.f35300a;
                    FillElement fillElement = androidx.compose.foundation.layout.c.f1153a;
                    x0.f fVar = x0.b.F;
                    x.d dVar = x.i.f35174a;
                    x.f fVar2 = new x.f(12);
                    oVar.W(693286680);
                    q1.h0 h0VarA = x.a1.a(fVar2, fVar, oVar);
                    oVar.W(-1323940314);
                    int i4 = oVar.P;
                    l0.e1 e1VarO = oVar.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar = s1.j.f31843b;
                    t0.a aVarH = q1.v0.h(fillElement);
                    oVar.Z();
                    if (oVar.O) {
                        oVar.n(iVar);
                    } else {
                        oVar.l0();
                    }
                    l0.p.V(h0VarA, s1.j.f31847f, oVar);
                    l0.p.V(e1VarO, s1.j.f31846e, oVar);
                    s1.h hVar = s1.j.f31848g;
                    if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i4))) {
                        l.c.r(i4, oVar, i4, hVar);
                    }
                    aVarH.invoke(new l0.r1(oVar), oVar, 0);
                    oVar.W(2058660585);
                    h1.f fVarR = j5.r();
                    long j = of.k.A;
                    of.l.e(fVarR, j, of.k.D, null, 40, oVar, 25008, 8);
                    Context context = qf.c.f30553c;
                    if (context != null) {
                        try {
                            objI2 = context.getString(R.string.shop_week_title);
                        } catch (Throwable th2) {
                            objI2 = n5.i(th2);
                        }
                        if (objI2 instanceof vf.h) {
                            objI2 = null;
                        }
                        str = (String) objI2;
                        if (str == null) {
                            str = "Premium for 7 days";
                        }
                    } else {
                        str = "Premium for 7 days";
                    }
                    String str4 = str;
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
                    }
                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                    long j10 = d1.u.f19345c;
                    a2.b0 b0Var = ((c7) oVar.l(d7.f24060a)).f24014h;
                    f2.s sVar = f2.s.D;
                    a7.b(str4, layoutWeightElement, j10, 0L, sVar, null, 0L, null, 0L, 0, false, 0, 0, b0Var, oVar, 196992, 0, 65496);
                    p1.u(q1Var, "premium_week", true, t1.f0.A(lVar, "week_pass_offer"), of.a.Gold, aVar, oVar, 28080, 0);
                    l.c.w(oVar, false, true, false, false);
                    Context context2 = qf.c.f30553c;
                    if (context2 != null) {
                        try {
                            objI = context2.getString(R.string.c109s_pay_once);
                        } catch (Throwable th3) {
                            objI = n5.i(th3);
                        }
                        if (objI instanceof vf.h) {
                            objI = null;
                        }
                        str2 = (String) objI;
                        if (str2 == null) {
                            str2 = "Pay once. Does not renew.";
                        }
                    } else {
                        str2 = "Pay once. Does not renew.";
                    }
                    a7.b(str2, null, j, 0L, sVar, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar.l(d7.f24060a)).f24015i, oVar, 196992, 0, 65498);
                    break;
                    break;
                } else {
                    oVar.Q();
                }
                return vf.r.f34459a;
            default:
                q1 q1Var2 = this.f21200b;
                kg.a aVar2 = this.f21201c;
                y.c item = (y.c) obj;
                l0.o oVar2 = (l0.o) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(item, "$this$item");
                if ((iIntValue2 & 17) != 16 || !oVar2.E()) {
                    FillElement fillElement2 = androidx.compose.foundation.layout.c.f1153a;
                    x0.f fVar3 = x0.b.F;
                    oVar2.W(693286680);
                    q1.h0 h0VarA2 = x.a1.a(x.i.f35174a, fVar3, oVar2);
                    oVar2.W(-1323940314);
                    int i10 = oVar2.P;
                    l0.e1 e1VarO2 = oVar2.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar2 = s1.j.f31843b;
                    t0.a aVarH2 = q1.v0.h(fillElement2);
                    oVar2.Z();
                    if (oVar2.O) {
                        oVar2.n(iVar2);
                    } else {
                        oVar2.l0();
                    }
                    l0.p.V(h0VarA2, s1.j.f31847f, oVar2);
                    l0.p.V(e1VarO2, s1.j.f31846e, oVar2);
                    s1.h hVar2 = s1.j.f31848g;
                    if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i10))) {
                        l.c.r(i10, oVar2, i10, hVar2);
                    }
                    l.c.s(0, aVarH2, new l0.r1(oVar2), oVar2, 2058660585);
                    if (q1Var2.f21093f) {
                        Context context3 = qf.c.f30553c;
                        if (context3 != null) {
                            try {
                                objI3 = context3.getString(R.string.t_b1ea5cff62);
                            } catch (Throwable th4) {
                                objI3 = n5.i(th4);
                            }
                            str3 = (String) (objI3 instanceof vf.h ? null : objI3);
                            if (str3 == null) {
                                str3 = "Purchases stay with your account";
                            }
                        } else {
                            str3 = "Purchases stay with your account";
                        }
                    } else {
                        Context context4 = qf.c.f30553c;
                        if (context4 != null) {
                            try {
                                objI4 = context4.getString(R.string.t_1c654b12ad);
                            } catch (Throwable th5) {
                                objI4 = n5.i(th5);
                            }
                            str3 = (String) (objI4 instanceof vf.h ? null : objI4);
                            if (str3 == null) {
                                str3 = "Sign in in Profile to shop";
                            }
                        } else {
                            str3 = "Sign in in Profile to shop";
                        }
                    }
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
                    }
                    a7.b(str3, new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(d7.f24060a)).f24017l, oVar2, 384, 0, 65528);
                    of.f0.o(aVar2, null, (q1Var2.f21088a || q1Var2.f21089b) ? false : true, null, null, null, null, a.f20892n, oVar2, 805306368, 506);
                    l.c.w(oVar2, false, true, false, false);
                    break;
                } else {
                    oVar2.Q();
                }
                return vf.r.f34459a;
        }
    }
}
