package j0;

import androidx.compose.material3.MinimumInteractiveModifier;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i6 extends kotlin.jvm.internal.n implements kg.e {
    public final /* synthetic */ boolean C;
    public final /* synthetic */ kg.a D;
    public final /* synthetic */ float E;
    public final /* synthetic */ t0.a F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x0.o f24238a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d1.m0 f24239b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f24240c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f24241d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u.n f24242e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w.k f24243f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i6(x0.o oVar, d1.m0 m0Var, long j, float f10, u.n nVar, w.k kVar, boolean z2, kg.a aVar, float f11, t0.a aVar2) {
        super(2);
        this.f24238a = oVar;
        this.f24239b = m0Var;
        this.f24240c = j;
        this.f24241d = f10;
        this.f24242e = nVar;
        this.f24243f = kVar;
        this.C = z2;
        this.D = aVar;
        this.E = f11;
        this.F = aVar2;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        l0.o oVar = (l0.o) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && oVar.E()) {
            oVar.Q();
        } else {
            l0.i2 i2Var = o2.f24429a;
            x0.o oVarE = androidx.compose.foundation.a.e(k6.c(this.f24238a.j(MinimumInteractiveModifier.f1177a), this.f24239b, k6.d(this.f24240c, this.f24241d, oVar), this.f24242e, ((m2.b) oVar.l(t1.c1.f32534e)).W(this.E)), this.f24243f, i0.m.a(false, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, oVar, 0, 7), this.C, null, this.D, 24);
            oVar.W(733328855);
            q1.h0 h0VarC = x.n.c(x0.b.f35284a, true, oVar);
            oVar.W(-1323940314);
            int i4 = oVar.P;
            l0.e1 e1VarO = oVar.o();
            s1.k.f31854y.getClass();
            s1.i iVar = s1.j.f31843b;
            t0.a aVarH = q1.v0.h(oVarE);
            oVar.Z();
            if (oVar.O) {
                oVar.n(iVar);
            } else {
                oVar.l0();
            }
            l0.p.V(h0VarC, s1.j.f31847f, oVar);
            l0.p.V(e1VarO, s1.j.f31846e, oVar);
            s1.h hVar = s1.j.f31848g;
            if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i4))) {
                l.c.r(i4, oVar, i4, hVar);
            }
            l.c.v(oVar, aVarH, oVar, 0, 2058660585);
            this.F.invoke(oVar, 0);
            oVar.s(false);
            oVar.s(true);
            oVar.s(false);
            oVar.s(false);
        }
        return vf.r.f34459a;
    }
}
