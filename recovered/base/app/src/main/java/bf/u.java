package bf;

import androidx.compose.foundation.layout.LayoutWeightElement;
import com.fatfrog.mchost.R;
import j0.a7;
import j0.c7;
import j0.d7;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class u implements kg.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2747a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kg.a f2748b;

    public /* synthetic */ u(int i4, kg.a aVar) {
        this.f2747a = i4;
        this.f2748b = aVar;
    }

    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
        switch (this.f2747a) {
            case 0:
                x.t BlockCard = (x.t) obj;
                l0.o oVar = (l0.o) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(BlockCard, "$this$BlockCard");
                if ((iIntValue & 17) == 16 && oVar.E()) {
                    oVar.Q();
                } else {
                    x0.f fVar = x0.b.F;
                    oVar.W(693286680);
                    q1.h0 h0VarA = x.a1.a(x.i.f35174a, fVar, oVar);
                    oVar.W(-1323940314);
                    int i4 = oVar.P;
                    l0.e1 e1VarO = oVar.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar = s1.j.f31843b;
                    x0.l lVar = x0.l.f35300a;
                    t0.a aVarH = q1.v0.h(lVar);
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
                    l.c.v(oVar, aVarH, oVar, 0, 2058660585);
                    of.l.g(null, 40, oVar, 48);
                    we.c.c(oVar, androidx.compose.foundation.layout.c.o(lVar, 12));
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
                    String strF = qf.c.f(R.string.hr_own_title, "Create your own server");
                    l0.i2 i2Var = d7.f24060a;
                    a7.b(strF, null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar.l(i2Var)).f24014h, oVar, 384, 0, 65530);
                    a7.b(qf.c.f(R.string.hr_own_text, "Your phone can host a server for your friends too. It takes a minute."), null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar.l(i2Var)).f24017l, oVar, 384, 0, 65530);
                    l.c.w(oVar, false, true, false, false);
                    l.c.w(oVar, false, true, false, false);
                    we.c.c(oVar, androidx.compose.foundation.layout.c.g(lVar, 10));
                    of.l.b(qf.c.f(R.string.hr_own_button, "Create server"), this.f2748b, androidx.compose.foundation.layout.c.f1153a, null, androidx.datastore.preferences.protobuf.l1.f(), false, 48, false, false, oVar, 1573248, 424);
                }
                return vf.r.f34459a;
            default:
                x.t ServerWizardSection = (x.t) obj;
                l0.o oVar2 = (l0.o) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(ServerWizardSection, "$this$ServerWizardSection");
                if ((iIntValue2 & 17) == 16 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    kg.a aVar = this.f2748b;
                    if (aVar == null) {
                        oVar2.W(-1687388890);
                    } else {
                        oVar2.W(-1687388889);
                        lf.x.p0(aVar, null, oVar2, 0, 2);
                    }
                    oVar2.s(false);
                }
                return vf.r.f34459a;
        }
    }
}
