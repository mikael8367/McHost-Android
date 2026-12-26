package af;

import com.unity3d.services.UnityAdsConstants;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c2 extends kotlin.jvm.internal.n implements kg.g {
    public final /* synthetic */ l0.t0 C;
    public final /* synthetic */ l0.t0 D;
    public final /* synthetic */ l0.t0 E;
    public final /* synthetic */ long F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f478a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p3 f479b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ug.c0 f480c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ jf.i f481d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f482e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f483f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2(List list, p3 p3Var, ug.c0 c0Var, jf.i iVar, l0.t0 t0Var, l0.t0 t0Var2, l0.t0 t0Var3, l0.t0 t0Var4, l0.t0 t0Var5, long j) {
        super(4);
        this.f478a = list;
        this.f479b = p3Var;
        this.f480c = c0Var;
        this.f481d = iVar;
        this.f482e = t0Var;
        this.f483f = t0Var2;
        this.C = t0Var3;
        this.D = t0Var4;
        this.E = t0Var5;
        this.F = j;
    }

    @Override // kg.g
    public final Object f(Object obj, Object obj2, Object obj3, Object obj4) throws Throwable {
        int i4;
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
            a3 a3Var = (a3) this.f478a.get(iIntValue);
            oVar.W(83047666);
            oVar.W(-1224400529);
            boolean zG = oVar.g(this.f479b) | oVar.i(this.f480c) | oVar.g(this.f481d) | oVar.g(this.f482e) | oVar.g(a3Var);
            Object objM = oVar.M();
            if (zG || objM == l0.k.f26310a) {
                p1 p1Var = new p1(a3Var, this.f479b, this.f480c, this.f483f, this.C, this.f481d, this.f482e, this.D, this.E);
                oVar.i0(p1Var);
                objM = p1Var;
            }
            oVar.s(false);
            x0.o oVarF = androidx.compose.foundation.a.f(x0.l.f35300a, false, null, null, (kg.a) objM, 7);
            float f10 = j0.s2.f24545a;
            j0.x2.a(t0.f.b(oVar, 415502959, new q1(a3Var, 0)), oVarF, t0.f.b(oVar, -436325518, new r1(a3Var, this.F)), c.f459m, null, j0.s2.a(of.k.f28725b, oVar, 510), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, oVar, 27654, 420);
            oVar.s(false);
        }
        return vf.r.f34459a;
    }
}
