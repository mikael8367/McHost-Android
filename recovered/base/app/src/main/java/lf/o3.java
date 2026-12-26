package lf;

import androidx.compose.foundation.layout.FillElement;
import cf.ge;
import com.unity3d.services.UnityAdsConstants;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class o3 extends kotlin.jvm.internal.n implements kg.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27264a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f27265b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ gf.u f27266c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f27267d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o3(List list, gf.u uVar, l0.t0 t0Var, int i4) {
        super(4);
        this.f27264a = i4;
        this.f27265b = list;
        this.f27266c = uVar;
        this.f27267d = t0Var;
    }

    @Override // kg.g
    public final Object f(Object obj, Object obj2, Object obj3, Object obj4) throws Throwable {
        int i4;
        int i10;
        switch (this.f27264a) {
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
                    ge geVar = (ge) this.f27265b.get(iIntValue);
                    oVar.W(-306084859);
                    c0.d dVar = ((j0.a5) oVar.l(j0.b5.f23960a)).f23926d;
                    long j = of.k.f28725b;
                    FillElement fillElement = androidx.compose.foundation.layout.c.f1153a;
                    oVar.W(-1633490746);
                    gf.u uVar = this.f27266c;
                    boolean zI = oVar.i(uVar) | oVar.g(geVar);
                    Object objM = oVar.M();
                    if (zI || objM == l0.k.f26310a) {
                        objM = new bf.v2(7, uVar, geVar);
                        oVar.i0(objM);
                    }
                    oVar.s(false);
                    j0.k6.a(androidx.compose.foundation.a.f(fillElement, false, null, null, (kg.a) objM, 7), dVar, j, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, t0.f.b(oVar, 2131276620, new j3(0, geVar, this.f27267d)), oVar, 12583296, 120);
                    oVar.s(false);
                }
                break;
            default:
                y.c cVar2 = (y.c) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                l0.o oVar2 = (l0.o) obj3;
                int iIntValue4 = ((Number) obj4).intValue();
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
                    cf.k0 k0Var = (cf.k0) this.f27265b.get(iIntValue3);
                    oVar2.W(728378395);
                    c0.d dVar2 = ((j0.a5) oVar2.l(j0.b5.f23960a)).f23926d;
                    long j10 = of.k.f28725b;
                    FillElement fillElement2 = androidx.compose.foundation.layout.c.f1153a;
                    oVar2.W(-1633490746);
                    gf.u uVar2 = this.f27266c;
                    boolean zI2 = oVar2.i(uVar2) | oVar2.i(k0Var);
                    Object objM2 = oVar2.M();
                    if (zI2 || objM2 == l0.k.f26310a) {
                        objM2 = new bf.v2(8, uVar2, k0Var);
                        oVar2.i0(objM2);
                    }
                    oVar2.s(false);
                    j0.k6.a(androidx.compose.foundation.a.f(fillElement2, false, null, null, (kg.a) objM2, 7), dVar2, j10, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, t0.f.b(oVar2, 1192433804, new j3(1, k0Var, this.f27267d)), oVar2, 12583296, 120);
                    oVar2.s(false);
                }
                break;
        }
        return vf.r.f34459a;
    }
}
