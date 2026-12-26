package f0;

import com.unity3d.services.UnityAdsConstants;
import j0.c4;
import j0.m6;
import t1.e2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d extends kotlin.jvm.internal.n implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21270a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f21271b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f21272c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f21273d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f21274e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f21275f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e2 e2Var, x0.o oVar, boolean z2, p pVar, boolean z8) {
        super(2);
        this.f21273d = e2Var;
        this.f21274e = oVar;
        this.f21271b = z2;
        this.f21275f = pVar;
        this.f21272c = z8;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f21270a) {
            case 0:
                l0.o oVar = (l0.o) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && oVar.E()) {
                    oVar.Q();
                } else {
                    l0.p.a(t1.c1.f32544p.a((e2) this.f21273d), t0.f.b(oVar, -1338858912, new c((x0.o) this.f21274e, this.f21271b, (p) this.f21275f, this.f21272c)), oVar, 56);
                }
                break;
            default:
                l0.o oVar2 = (l0.o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    c4.f23995a.a(this.f21271b, this.f21272c, (w.k) this.f21273d, (m6) this.f21274e, (d1.m0) this.f21275f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, oVar2, 12582912, 96);
                }
                break;
        }
        return vf.r.f34459a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(boolean z2, boolean z8, w.k kVar, m6 m6Var, d1.m0 m0Var) {
        super(2);
        this.f21271b = z2;
        this.f21272c = z8;
        this.f21273d = kVar;
        this.f21274e = m6Var;
        this.f21275f = m0Var;
    }
}
