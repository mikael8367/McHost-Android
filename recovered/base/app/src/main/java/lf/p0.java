package lf;

import com.fatfrog.mchost.R;
import com.unity3d.services.UnityAdsConstants;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class p0 implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f27304b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f27305c;

    public /* synthetic */ p0(l0.t0 t0Var, l0.t0 t0Var2, int i4) {
        this.f27303a = i4;
        this.f27304b = t0Var;
        this.f27305c = t0Var2;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        int i4 = this.f27303a;
        vf.r rVar = vf.r.f34459a;
        l0.o0 o0Var = l0.k.f26310a;
        l0.t0 t0Var = this.f27305c;
        l0.t0 t0Var2 = this.f27304b;
        switch (i4) {
            case 0:
                l0.o oVar = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar.E()) {
                    oVar.Q();
                } else {
                    x.d dVar = x.i.f35174a;
                    x.f fVar = new x.f(12);
                    oVar.W(-483455358);
                    q1.h0 h0VarA = x.s.a(fVar, x0.b.H, oVar);
                    oVar.W(-1323940314);
                    int i10 = oVar.P;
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
                    l0.p.V(h0VarA, s1.j.f31847f, oVar);
                    l0.p.V(e1VarO, s1.j.f31846e, oVar);
                    s1.h hVar = s1.j.f31848g;
                    if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i10))) {
                        l.c.r(i10, oVar, i10, hVar);
                    }
                    l.c.s(0, aVarH, new l0.r1(oVar), oVar, 2058660585);
                    j0.a7.b(qf.c.f(R.string.t_30c5d8a9e5, "Managed by the modpack. Individual changes can break its dependencies."), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 0, 0, 131070);
                    if (((Boolean) t0Var.getValue()).booleanValue()) {
                        oVar.W(1121894362);
                        j0.a7.b(qf.c.f(R.string.t_1bd608740c, "Unable to read the installed mod inventory."), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 0, 0, 131070);
                        oVar.s(false);
                    } else if (((List) t0Var2.getValue()) == null) {
                        oVar.W(1121898856);
                        of.f0.d(null, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0L, 0, oVar, 0, 31);
                        oVar.s(false);
                    } else {
                        List list = (List) t0Var2.getValue();
                        kotlin.jvm.internal.m.c(list);
                        if (list.isEmpty()) {
                            oVar.W(1121901057);
                            j0.a7.b(qf.c.f(R.string.t_1bd6a0907f, "No mod JARs found."), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 0, 0, 131070);
                            oVar.s(false);
                        } else {
                            oVar.W(1121904568);
                            x0.o oVarI = androidx.compose.foundation.layout.c.i(lVar, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 360, 1);
                            oVar.W(5004770);
                            boolean zG = oVar.g(t0Var2);
                            Object objM = oVar.M();
                            if (zG || objM == o0Var) {
                                objM = new af.z(t0Var2, 19);
                                oVar.i0(objM);
                            }
                            oVar.s(false);
                            cf.n5.a(oVarI, null, null, false, null, null, null, false, (kg.c) objM, oVar, 6, 254);
                            oVar = oVar;
                            oVar.s(false);
                        }
                    }
                    l.c.w(oVar, false, true, false, false);
                }
                break;
            case 1:
                l0.o oVar2 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    x0.o oVarI2 = androidx.compose.foundation.layout.c.i(androidx.compose.foundation.layout.c.f1153a, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 420, 1);
                    x.d dVar2 = x.i.f35174a;
                    x.f fVar2 = new x.f(8);
                    oVar2.W(-1633490746);
                    Object objM2 = oVar2.M();
                    if (objM2 == o0Var) {
                        objM2 = new hf.d(t0Var2, t0Var, 4);
                        oVar2.i0(objM2);
                    }
                    oVar2.s(false);
                    cf.n5.a(oVarI2, null, null, false, fVar2, null, null, false, (kg.c) objM2, oVar2, 100687878, 238);
                }
                break;
            default:
                l0.o oVar3 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar3.E()) {
                    oVar3.Q();
                } else {
                    oVar3.W(-1633490746);
                    Object objM3 = oVar3.M();
                    if (objM3 == o0Var) {
                        objM3 = new bf.t2(t0Var2, t0Var, 4);
                        oVar3.i0(objM3);
                    }
                    oVar3.s(false);
                    of.f0.o((kg.a) objM3, null, false, null, null, null, null, q.f27424x1, oVar3, 805306374, 510);
                }
                break;
        }
        return rVar;
    }
}
