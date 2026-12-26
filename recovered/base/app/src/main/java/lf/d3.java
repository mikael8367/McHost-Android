package lf;

import android.content.Context;
import androidx.compose.foundation.layout.FillElement;
import com.fatfrog.mchost.R;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d3 implements kg.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26833a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e.h f26834b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f26835c;

    public /* synthetic */ d3(e.h hVar, l0.t0 t0Var, int i4) {
        this.f26833a = i4;
        this.f26834b = hVar;
        this.f26835c = t0Var;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:85:0x0246  */
    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
        String str;
        Object objI;
        String str2;
        Object objI2;
        switch (this.f26833a) {
            case 0:
                e.h hVar = this.f26834b;
                l0.t0 t0Var = this.f26835c;
                y.c item = (y.c) obj;
                l0.o oVar = (l0.o) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(item, "$this$item");
                if ((iIntValue & 17) == 16 && oVar.E()) {
                    oVar.Q();
                } else {
                    oVar.W(-483455358);
                    x0.l lVar = x0.l.f35300a;
                    q1.h0 h0VarA = x.s.a(x.i.f35176c, x0.b.H, oVar);
                    oVar.W(-1323940314);
                    int i4 = oVar.P;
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
                    s1.h hVar2 = s1.j.f31848g;
                    if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i4))) {
                        l.c.r(i4, oVar, i4, hVar2);
                    }
                    l.c.s(0, aVarH, new l0.r1(oVar), oVar, 2058660585);
                    oVar.W(-1633490746);
                    boolean zI = oVar.i(hVar);
                    Object objM = oVar.M();
                    if (zI || objM == l0.k.f26310a) {
                        objM = new bf.a0(hVar, 6);
                        oVar.i0(objM);
                    }
                    oVar.s(false);
                    of.f0.o((kg.a) objM, null, !((gf.m) t0Var.getValue()).f22639k, null, null, null, null, q.I0, oVar, 805306368, 506);
                    Context context = qf.c.f30553c;
                    if (context != null) {
                        try {
                            objI = context.getString(R.string.lp_hint);
                        } catch (Throwable th2) {
                            objI = cf.n5.i(th2);
                        }
                        if (objI instanceof vf.h) {
                            objI = null;
                        }
                        str = (String) objI;
                        if (str == null) {
                            str = "For a plugin .jar you downloaded yourself. McHost does not test or update such plugins.";
                        }
                    } else {
                        str = "For a plugin .jar you downloaded yourself. McHost does not test or update such plugins.";
                    }
                    j0.a7.b(str, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar.l(j0.d7.f24060a)).f24017l, oVar, 384, 0, 65530);
                    l.c.w(oVar, false, true, false, false);
                }
                break;
            default:
                e.h hVar3 = this.f26834b;
                l0.t0 t0Var2 = this.f26835c;
                y.c item2 = (y.c) obj;
                l0.o oVar2 = (l0.o) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(item2, "$this$item");
                if ((iIntValue2 & 17) == 16 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    oVar2.W(-483455358);
                    x0.l lVar2 = x0.l.f35300a;
                    q1.h0 h0VarA2 = x.s.a(x.i.f35176c, x0.b.H, oVar2);
                    oVar2.W(-1323940314);
                    int i10 = oVar2.P;
                    l0.e1 e1VarO2 = oVar2.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar2 = s1.j.f31843b;
                    t0.a aVarH2 = q1.v0.h(lVar2);
                    oVar2.Z();
                    if (oVar2.O) {
                        oVar2.n(iVar2);
                    } else {
                        oVar2.l0();
                    }
                    l0.p.V(h0VarA2, s1.j.f31847f, oVar2);
                    l0.p.V(e1VarO2, s1.j.f31846e, oVar2);
                    s1.h hVar4 = s1.j.f31848g;
                    if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i10))) {
                        l.c.r(i10, oVar2, i10, hVar4);
                    }
                    l.c.s(0, aVarH2, new l0.r1(oVar2), oVar2, 2058660585);
                    boolean z2 = ((String) t0Var2.getValue()) == null;
                    FillElement fillElement = androidx.compose.foundation.layout.c.f1153a;
                    oVar2.W(5004770);
                    boolean zI2 = oVar2.i(hVar3);
                    Object objM2 = oVar2.M();
                    if (zI2 || objM2 == l0.k.f26310a) {
                        objM2 = new bf.a0(hVar3, 8);
                        oVar2.i0(objM2);
                    }
                    oVar2.s(false);
                    of.f0.j((kg.a) objM2, fillElement, z2, null, null, null, null, null, x.C, oVar2, 805306416, 504);
                    Context context2 = qf.c.f30553c;
                    if (context2 != null) {
                        try {
                            objI2 = context2.getString(R.string.t_2885ef35dd);
                        } catch (Throwable th3) {
                            objI2 = cf.n5.i(th3);
                        }
                        if (objI2 instanceof vf.h) {
                            objI2 = null;
                        }
                        str2 = (String) objI2;
                        if (str2 == null) {
                            str2 = "McHost world ZIP · same Paper version required";
                        }
                    } else {
                        str2 = "McHost world ZIP · same Paper version required";
                    }
                    j0.a7.b(str2, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar2.l(j0.d7.f24060a)).f24020o, oVar2, 384, 0, 65530);
                    if (kotlin.jvm.internal.m.a((String) t0Var2.getValue(), "import")) {
                        oVar2.W(-1792273857);
                        of.f0.h(androidx.compose.foundation.layout.c.f1153a, 0L, 0L, 0, oVar2, 6, 14);
                    } else {
                        oVar2.W(274131411);
                    }
                    oVar2.s(false);
                    l.c.w(oVar2, false, true, false, false);
                }
                break;
        }
        return vf.r.f34459a;
    }
}
