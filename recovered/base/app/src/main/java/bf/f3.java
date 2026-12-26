package bf;

import androidx.compose.foundation.layout.FillElement;
import cf.pj;
import com.unity3d.services.UnityAdsConstants;
import j0.k6;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import lf.k5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class f3 extends kotlin.jvm.internal.n implements kg.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2436a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f2437b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2438c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f2439d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f3(List list, Object obj, Object obj2, int i4) {
        super(4);
        this.f2436a = i4;
        this.f2437b = list;
        this.f2438c = obj;
        this.f2439d = obj2;
    }

    @Override // kg.g
    public final Object f(Object obj, Object obj2, Object obj3, Object obj4) throws Throwable {
        int i4;
        int i10;
        int i11;
        int i12;
        switch (this.f2436a) {
            case 0:
                y.c cVar = (y.c) obj;
                int iIntValue = ((Number) obj2).intValue();
                l0.o oVar = (l0.o) obj3;
                int iIntValue2 = ((Number) obj4).intValue();
                if ((iIntValue2 & 14) == 0) {
                    i4 = (oVar.g(cVar) ? 4 : 2) | iIntValue2;
                } else {
                    i4 = iIntValue2;
                }
                if ((iIntValue2 & 112) == 0) {
                    i4 |= oVar.e(iIntValue) ? 32 : 16;
                }
                if ((i4 & 731) == 146 && oVar.E()) {
                    oVar.Q();
                } else {
                    g3 g3Var = (g3) ((ArrayList) this.f2437b).get(iIntValue);
                    oVar.W(-1427672407);
                    float f10 = 16;
                    of.l.c(null, null, new x.u0(f10, f10, f10, f10), t0.f.b(oVar, -175157686, new y2(g3Var, (p3) this.f2438c, (l0.t0) this.f2439d)), oVar, 3456, 3);
                    oVar.s(false);
                }
                break;
            case 1:
                y.c cVar2 = (y.c) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                l0.o oVar2 = (l0.o) obj3;
                int iIntValue4 = ((Number) obj4).intValue();
                kg.c cVar3 = (kg.c) this.f2439d;
                if ((iIntValue4 & 14) == 0) {
                    i10 = (oVar2.g(cVar2) ? 4 : 2) | iIntValue4;
                } else {
                    i10 = iIntValue4;
                }
                if ((iIntValue4 & 112) == 0) {
                    i10 |= oVar2.e(iIntValue3) ? 32 : 16;
                }
                if ((i10 & 731) == 146 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    String str = (String) this.f2437b.get(iIntValue3);
                    oVar2.W(1813253955);
                    ef.q1 q1Var = (ef.q1) this.f2438c;
                    oVar2.W(-1633490746);
                    boolean zG = oVar2.g(cVar3) | oVar2.g(str);
                    Object objM = oVar2.M();
                    if (zG || objM == l0.k.f26310a) {
                        objM = new v2(2, cVar3, str);
                        oVar2.i0(objM);
                    }
                    oVar2.s(false);
                    ef.p1.D(q1Var, str, (kg.a) objM, oVar2, 0);
                    oVar2.s(false);
                }
                break;
            case 2:
                y.c cVar4 = (y.c) obj;
                int iIntValue5 = ((Number) obj2).intValue();
                l0.o oVar3 = (l0.o) obj3;
                int iIntValue6 = ((Number) obj4).intValue();
                if ((iIntValue6 & 14) == 0) {
                    i11 = (oVar3.g(cVar4) ? 4 : 2) | iIntValue6;
                } else {
                    i11 = iIntValue6;
                }
                if ((iIntValue6 & 112) == 0) {
                    i11 |= oVar3.e(iIntValue5) ? 32 : 16;
                }
                if ((i11 & 731) == 146 && oVar3.E()) {
                    oVar3.Q();
                } else {
                    lf.a0 a0Var = (lf.a0) this.f2437b.get(iIntValue5);
                    oVar3.W(1840668444);
                    FillElement fillElement = androidx.compose.foundation.layout.c.f1153a;
                    oVar3.W(-1746271574);
                    boolean zG2 = oVar3.g(a0Var);
                    Object objM2 = oVar3.M();
                    if (zG2 || objM2 == l0.k.f26310a) {
                        objM2 = new af.l1(6, (Object) a0Var, this.f2439d, this.f2438c);
                        oVar3.i0(objM2);
                    }
                    oVar3.s(false);
                    k6.a(androidx.compose.foundation.a.f(fillElement, false, null, null, (kg.a) objM2, 7), of.h0.a(12), of.k.f28724a, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, pj.b(1, of.k.f28727d), t0.f.b(oVar3, -405399493, new af.q1(a0Var, 2)), oVar3, 14156160, 56);
                    oVar3.s(false);
                }
                break;
            default:
                y.c cVar5 = (y.c) obj;
                int iIntValue7 = ((Number) obj2).intValue();
                l0.o oVar4 = (l0.o) obj3;
                int iIntValue8 = ((Number) obj4).intValue();
                if ((iIntValue8 & 14) == 0) {
                    i12 = (oVar4.g(cVar5) ? 4 : 2) | iIntValue8;
                } else {
                    i12 = iIntValue8;
                }
                if ((iIntValue8 & 112) == 0) {
                    i12 |= oVar4.e(iIntValue7) ? 32 : 16;
                }
                if ((i12 & 731) == 146 && oVar4.E()) {
                    oVar4.Q();
                } else {
                    xe.g gVar = (xe.g) ((ArrayList) this.f2437b).get(iIntValue7);
                    oVar4.W(-1270982028);
                    long j = of.k.f28724a;
                    d1.m0 m0VarA = of.h0.a(16);
                    FillElement fillElement2 = androidx.compose.foundation.layout.c.f1153a;
                    oVar4.W(-1633490746);
                    boolean zG3 = oVar4.g(gVar);
                    Object objM3 = oVar4.M();
                    if (zG3 || objM3 == l0.k.f26310a) {
                        objM3 = new k5(gVar, (l0.t0) this.f2439d, 3);
                        oVar4.i0(objM3);
                    }
                    oVar4.s(false);
                    k6.b((kg.a) objM3, fillElement2, false, m0VarA, j, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, null, t0.f.b(oVar4, 284272258, new lf.j3(2, gVar, (Map) this.f2438c)), oVar4, 24624, 996);
                    oVar4.s(false);
                }
                break;
        }
        return vf.r.f34459a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f3(List list, l0.t0 t0Var, Object obj, int i4) {
        super(4);
        this.f2436a = i4;
        this.f2437b = list;
        this.f2439d = t0Var;
        this.f2438c = obj;
    }
}
