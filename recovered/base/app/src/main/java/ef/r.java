package ef;

import android.content.Context;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import cf.n5;
import com.fatfrog.mchost.R;
import j0.a7;
import j0.c7;
import j0.d7;
import kb.a2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class r implements kg.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21106a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q1 f21107b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f21108c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kg.c f21109d;

    public /* synthetic */ r(q1 q1Var, boolean z2, kg.c cVar, int i4) {
        this.f21106a = i4;
        this.f21107b = q1Var;
        this.f21108c = z2;
        this.f21109d = cVar;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0291  */
    /* JADX WARN: Code duplicated, block: B:91:0x0240  */
    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
        String str;
        String str2;
        Object objI;
        Object objI2;
        switch (this.f21106a) {
            case 0:
                q1 q1Var = this.f21107b;
                boolean z2 = this.f21108c;
                kg.c cVar = this.f21109d;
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
                    s1.h hVar = s1.j.f31847f;
                    l0.p.V(h0VarA, hVar, oVar);
                    s1.h hVar2 = s1.j.f31846e;
                    l0.p.V(e1VarO, hVar2, oVar);
                    s1.h hVar3 = s1.j.f31848g;
                    if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i4))) {
                        l.c.r(i4, oVar, i4, hVar3);
                    }
                    aVarH.invoke(new l0.r1(oVar), oVar, 0);
                    oVar.W(2058660585);
                    of.f0.g(a2.f(), null, androidx.compose.foundation.layout.c.l(lVar, 28), of.k.f28729f, oVar, 3504, 0);
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
                    }
                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                    oVar.W(-483455358);
                    q1.h0 h0VarA2 = x.s.a(x.i.f35176c, x0.b.H, oVar);
                    oVar.W(-1323940314);
                    int i10 = oVar.P;
                    l0.e1 e1VarO2 = oVar.o();
                    t0.a aVarH2 = q1.v0.h(layoutWeightElement);
                    oVar.Z();
                    if (oVar.O) {
                        oVar.n(iVar);
                    } else {
                        oVar.l0();
                    }
                    l0.p.V(h0VarA2, hVar, oVar);
                    l0.p.V(e1VarO2, hVar2, oVar);
                    if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i10))) {
                        l.c.r(i10, oVar, i10, hVar3);
                    }
                    l.c.v(oVar, aVarH2, oVar, 0, 2058660585);
                    Context context = qf.c.f30553c;
                    if (context != null) {
                        try {
                            objI2 = context.getString(R.string.t_b658a8c82e);
                        } catch (Throwable th2) {
                            objI2 = n5.i(th2);
                        }
                        if (objI2 instanceof vf.h) {
                            objI2 = null;
                        }
                        str = (String) objI2;
                        if (str == null) {
                            str = "One more world";
                        }
                    } else {
                        str = "One more world";
                    }
                    a7.b(str, null, d1.u.f19345c, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar.l(d7.f24060a)).f24014h, oVar, 384, 0, 65530);
                    Context context2 = qf.c.f30553c;
                    if (context2 != null) {
                        try {
                            objI = context2.getString(R.string.t_d2c5717fa2);
                        } catch (Throwable th3) {
                            objI = n5.i(th3);
                        }
                        str2 = (String) (objI instanceof vf.h ? null : objI);
                        if (str2 == null) {
                            str2 = "Permanent server slot";
                        }
                    } else {
                        str2 = "Permanent server slot";
                    }
                    a7.b(str2, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar.l(d7.f24060a)).f24017l, oVar, 384, 0, 65530);
                    l.c.w(oVar, false, true, false, false);
                    boolean z8 = !z2;
                    oVar.W(5004770);
                    boolean zG = oVar.g(cVar);
                    Object objM = oVar.M();
                    if (zG || objM == l0.k.f26310a) {
                        objM = new bf.b0(cVar, 4);
                        oVar.i0(objM);
                    }
                    oVar.s(false);
                    p1.u(q1Var, "server_slot", z8, null, null, (kg.a) objM, oVar, 48, 24);
                    l.c.w(oVar, false, true, false, false);
                    break;
                } else {
                    oVar.Q();
                }
                return vf.r.f34459a;
            case 1:
                q1 q1Var2 = this.f21107b;
                boolean z10 = this.f21108c;
                kg.c cVar2 = this.f21109d;
                y.c item = (y.c) obj;
                l0.o oVar2 = (l0.o) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(item, "$this$item");
                if ((iIntValue2 & 17) == 16 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    oVar2.W(5004770);
                    boolean zG2 = oVar2.g(cVar2);
                    Object objM2 = oVar2.M();
                    if (zG2 || objM2 == l0.k.f26310a) {
                        objM2 = new bf.b0(cVar2, 6);
                        oVar2.i0(objM2);
                    }
                    oVar2.s(false);
                    p1.E(q1Var2, z10, (kg.a) objM2, oVar2, 0);
                }
                return vf.r.f34459a;
            case 2:
                q1 q1Var3 = this.f21107b;
                boolean z11 = this.f21108c;
                kg.c cVar3 = this.f21109d;
                y.c item2 = (y.c) obj;
                l0.o oVar3 = (l0.o) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(item2, "$this$item");
                if ((iIntValue3 & 17) == 16 && oVar3.E()) {
                    oVar3.Q();
                } else {
                    oVar3.W(5004770);
                    boolean zG3 = oVar3.g(cVar3);
                    Object objM3 = oVar3.M();
                    if (zG3 || objM3 == l0.k.f26310a) {
                        objM3 = new bf.b0(cVar3, 7);
                        oVar3.i0(objM3);
                    }
                    oVar3.s(false);
                    p1.d(q1Var3, z11, (kg.a) objM3, oVar3, 0);
                }
                return vf.r.f34459a;
            default:
                q1 q1Var4 = this.f21107b;
                boolean z12 = this.f21108c;
                kg.c cVar4 = this.f21109d;
                y.c item3 = (y.c) obj;
                l0.o oVar4 = (l0.o) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(item3, "$this$item");
                if ((iIntValue4 & 17) == 16 && oVar4.E()) {
                    oVar4.Q();
                } else {
                    oVar4.W(5004770);
                    boolean zG4 = oVar4.g(cVar4);
                    Object objM4 = oVar4.M();
                    if (zG4 || objM4 == l0.k.f26310a) {
                        objM4 = new bf.b0(cVar4, 5);
                        oVar4.i0(objM4);
                    }
                    oVar4.s(false);
                    p1.B(q1Var4, z12, (kg.a) objM4, oVar4, 0);
                }
                return vf.r.f34459a;
        }
    }
}
