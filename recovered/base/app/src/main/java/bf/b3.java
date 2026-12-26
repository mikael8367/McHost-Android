package bf;

import cf.u5;
import com.unity3d.services.UnityAdsConstants;
import j0.a5;
import j0.a7;
import j0.b5;
import j0.c7;
import j0.d7;
import j0.k6;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class b3 extends kotlin.jvm.internal.n implements kg.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2354a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f2355b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b3(int i4, List list) {
        super(4);
        this.f2354a = i4;
        this.f2355b = list;
    }

    @Override // kg.g
    public final Object f(Object obj, Object obj2, Object obj3, Object obj4) throws Throwable {
        int i4;
        int i10;
        int i11;
        int i12;
        int i13;
        switch (this.f2354a) {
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
                    String str = (String) this.f2355b.get(iIntValue);
                    oVar.W(1480129191);
                    a7.b(str, androidx.compose.foundation.layout.a.l(x0.l.f35300a, 4, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2), of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar.l(d7.f24060a)).f24017l, oVar, 432, 0, 65528);
                    oVar.s(false);
                }
                break;
            case 1:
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
                    String str2 = (String) this.f2355b.get(iIntValue3);
                    oVar2.W(403266038);
                    a7.b(str2, androidx.compose.foundation.layout.a.l(x0.l.f35300a, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 8, 1), 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar2, 48, 0, 131068);
                    oVar2.s(false);
                }
                break;
            case 2:
                y.c cVar3 = (y.c) obj;
                int iIntValue5 = ((Number) obj2).intValue();
                l0.o oVar3 = (l0.o) obj3;
                int iIntValue6 = ((Number) obj4).intValue();
                if ((iIntValue6 & 14) == 0) {
                    i11 = (oVar3.g(cVar3) ? 4 : 2) | iIntValue6;
                } else {
                    i11 = iIntValue6;
                }
                if ((iIntValue6 & 112) == 0) {
                    i11 |= oVar3.e(iIntValue5) ? 32 : 16;
                }
                if ((i11 & 731) == 146 && oVar3.E()) {
                    oVar3.Q();
                } else {
                    String str3 = (String) this.f2355b.get(iIntValue5);
                    oVar3.W(1780672210);
                    lf.x.G(str3, oVar3, 0);
                    oVar3.s(false);
                }
                break;
            case 3:
                y.c cVar4 = (y.c) obj;
                int iIntValue7 = ((Number) obj2).intValue();
                l0.o oVar4 = (l0.o) obj3;
                int iIntValue8 = ((Number) obj4).intValue();
                if ((iIntValue8 & 14) == 0) {
                    i12 = (oVar4.g(cVar4) ? 4 : 2) | iIntValue8;
                } else {
                    i12 = iIntValue8;
                }
                if ((iIntValue8 & 112) == 0) {
                    i12 |= oVar4.e(iIntValue7) ? 32 : 16;
                }
                if ((i12 & 731) == 146 && oVar4.E()) {
                    oVar4.Q();
                } else {
                    u5 u5Var = (u5) this.f2355b.get(iIntValue7);
                    oVar4.W(-187060218);
                    k6.a(androidx.compose.foundation.layout.c.f1153a, ((a5) oVar4.l(b5.f23960a)).f23926d, of.k.f28725b, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, t0.f.b(oVar4, 1370036082, new af.q1(u5Var, 1)), oVar4, 12583302, 120);
                    oVar4.s(false);
                }
                break;
            default:
                y.c cVar5 = (y.c) obj;
                int iIntValue9 = ((Number) obj2).intValue();
                l0.o oVar5 = (l0.o) obj3;
                int iIntValue10 = ((Number) obj4).intValue();
                if ((iIntValue10 & 14) == 0) {
                    i13 = (oVar5.g(cVar5) ? 4 : 2) | iIntValue10;
                } else {
                    i13 = iIntValue10;
                }
                if ((iIntValue10 & 112) == 0) {
                    i13 |= oVar5.e(iIntValue9) ? 32 : 16;
                }
                if ((i13 & 731) == 146 && oVar5.E()) {
                    oVar5.Q();
                } else {
                    String str4 = (String) this.f2355b.get(iIntValue9);
                    oVar5.W(539765653);
                    a7.b(str4, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar5.l(d7.f24060a)).f24017l, oVar5, 384, 0, 65530);
                    oVar5.s(false);
                }
                break;
        }
        return vf.r.f34459a;
    }
}
