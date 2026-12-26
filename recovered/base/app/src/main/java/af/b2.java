package af;

import com.unity3d.services.UnityAdsConstants;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b2 extends kotlin.jvm.internal.n implements kg.g {
    public final /* synthetic */ l0.t0 C;
    public final /* synthetic */ l0.t0 D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f434a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ug.c0 f435b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ jf.i f436c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f437d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f438e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f439f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2(List list, ug.c0 c0Var, jf.i iVar, l0.t0 t0Var, l0.t0 t0Var2, l0.t0 t0Var3, l0.t0 t0Var4, l0.t0 t0Var5) {
        super(4);
        this.f434a = list;
        this.f435b = c0Var;
        this.f436c = iVar;
        this.f437d = t0Var;
        this.f438e = t0Var2;
        this.f439f = t0Var3;
        this.C = t0Var4;
        this.D = t0Var5;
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
            o3 o3Var = (o3) this.f434a.get(iIntValue);
            oVar.W(784498216);
            oVar.W(-1224400529);
            boolean zI = oVar.i(this.f435b) | oVar.g(this.f436c) | oVar.g(this.f437d) | oVar.g(o3Var);
            Object objM = oVar.M();
            if (zI || objM == l0.k.f26310a) {
                objM = new n1(o3Var, this.f435b, this.f438e, this.f439f, this.f436c, this.C, this.f437d, this.D);
                oVar.i0(objM);
            }
            oVar.s(false);
            x0.o oVarF = androidx.compose.foundation.a.f(x0.l.f35300a, false, null, null, (kg.a) objM, 7);
            float f10 = j0.s2.f24545a;
            j0.x2.a(t0.f.b(oVar, -1129266194, new o1(o3Var, 0)), oVarF, t0.f.b(oVar, 2029844107, new o1(o3Var, 1)), c.f458l, null, j0.s2.a(of.k.f28725b, oVar, 510), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, oVar, 27654, 420);
            oVar.s(false);
        }
        return vf.r.f34459a;
    }
}
