package lf;

import androidx.compose.foundation.layout.LayoutWeightElement;
import com.unity3d.services.UnityAdsConstants;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class y2 extends kotlin.jvm.internal.n implements kg.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27771a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f27772b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f27773c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y2(List list, l0.t0 t0Var, int i4) {
        super(4);
        this.f27771a = i4;
        this.f27772b = list;
        this.f27773c = t0Var;
    }

    @Override // kg.g
    public final Object f(Object obj, Object obj2, Object obj3, Object obj4) throws Throwable {
        int i4;
        int i10;
        int i11 = this.f27771a;
        vf.r rVar = vf.r.f34459a;
        l0.t0 t0Var = this.f27773c;
        l0.o0 o0Var = l0.k.f26310a;
        List list = this.f27772b;
        switch (i11) {
            case 0:
                y.c cVar = (y.c) obj;
                int iIntValue = ((Number) obj2).intValue();
                l0.o oVar = (l0.o) obj3;
                int iIntValue2 = ((Number) obj4).intValue();
                if ((iIntValue2 & 14) == 0) {
                    i4 = iIntValue2 | (oVar.g(cVar) ? 4 : 2);
                } else {
                    i4 = iIntValue2;
                }
                if ((iIntValue2 & 112) == 0) {
                    i4 |= oVar.e(iIntValue) ? 32 : 16;
                }
                if ((i4 & 731) == 146 && oVar.E()) {
                    oVar.Q();
                } else {
                    String name = (String) list.get(iIntValue);
                    oVar.W(-1627183449);
                    x0.o oVarI = androidx.compose.foundation.layout.c.i(androidx.compose.foundation.layout.c.f1153a, 44, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2);
                    oVar.W(-1633490746);
                    boolean zG = oVar.g(name);
                    Object objM = oVar.M();
                    if (zG || objM == o0Var) {
                        objM = new bf.v2(6, name, t0Var);
                        oVar.i0(objM);
                    }
                    oVar.s(false);
                    x0.o oVarF = androidx.compose.foundation.a.f(oVarI, false, null, null, (kg.a) objM, 7);
                    x0.f fVar = x0.b.F;
                    oVar.W(693286680);
                    q1.h0 h0VarA = x.a1.a(x.i.f35174a, fVar, oVar);
                    oVar.W(-1323940314);
                    int i12 = oVar.P;
                    l0.e1 e1VarO = oVar.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar = s1.j.f31843b;
                    t0.a aVarH = q1.v0.h(oVarF);
                    oVar.Z();
                    if (oVar.O) {
                        oVar.n(iVar);
                    } else {
                        oVar.l0();
                    }
                    l0.p.V(h0VarA, s1.j.f31847f, oVar);
                    l0.p.V(e1VarO, s1.j.f31846e, oVar);
                    s1.h hVar = s1.j.f31848g;
                    if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i12))) {
                        l.c.r(i12, oVar, i12, hVar);
                    }
                    l.c.s(0, aVarH, new l0.r1(oVar), oVar, 2058660585);
                    sg.i iVar2 = v2.f27641a;
                    kotlin.jvm.internal.m.f(name, "name");
                    String strC0 = sg.k.C0(sg.k.C0(name, ".txt"), "-LICENSE");
                    long j = d1.u.f19345c;
                    a2.b0 b0Var = ((j0.c7) oVar.l(j0.d7.f24060a)).f24016k;
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
                    }
                    j0.a7.b(strC0, new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), j, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, b0Var, oVar, 384, 0, 65528);
                    of.f0.g(cf.n5.l(), null, androidx.compose.foundation.layout.c.l(x0.l.f35300a, 18), of.k.f28743u, oVar, 3504, 0);
                    l.c.w(oVar, false, true, false, false);
                    oVar.s(false);
                }
                return rVar;
            default:
                y.c cVar2 = (y.c) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                l0.o oVar2 = (l0.o) obj3;
                int iIntValue4 = ((Number) obj4).intValue();
                if ((iIntValue4 & 14) == 0) {
                    i10 = iIntValue4 | (oVar2.g(cVar2) ? 4 : 2);
                } else {
                    i10 = iIntValue4;
                }
                if ((iIntValue4 & 112) == 0) {
                    i10 |= oVar2.e(iIntValue3) ? 32 : 16;
                }
                if ((i10 & 731) == 146 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    ze.l lVar = (ze.l) list.get(iIntValue3);
                    oVar2.W(1100744612);
                    j0.v0 v0VarU = j0.t1.u(of.k.f28725b, oVar2);
                    d1.m0 m0VarA = of.h0.a(18);
                    oVar2.W(-1633490746);
                    boolean zG2 = oVar2.g(lVar);
                    Object objM2 = oVar2.M();
                    if (zG2 || objM2 == o0Var) {
                        objM2 = new bf.v2(14, lVar, t0Var);
                        oVar2.i0(objM2);
                    }
                    oVar2.s(false);
                    j0.t1.b((kg.a) objM2, null, false, m0VarA, v0VarU, null, null, null, t0.f.b(oVar2, -554234534, new ze.h0(lVar)), oVar2, 100663296, 230);
                    oVar2.s(false);
                }
                return rVar;
        }
    }
}
