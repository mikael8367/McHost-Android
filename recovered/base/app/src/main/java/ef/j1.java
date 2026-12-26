package ef;

import com.unity3d.services.UnityAdsConstants;
import kb.a2;
import lf.q6;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j1 implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21004a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f21005b;

    public /* synthetic */ j1(int i4, boolean z2) {
        this.f21004a = i4;
        this.f21005b = z2;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        switch (this.f21004a) {
            case 0:
                y1.j semantics = (y1.j) obj;
                kotlin.jvm.internal.m.f(semantics, "$this$semantics");
                y1.s.g(semantics, this.f21005b);
                break;
            case 1:
                f1.d Canvas = (f1.d) obj;
                kotlin.jvm.internal.m.f(Canvas, "$this$Canvas");
                float fD = c1.f.d(Canvas.f()) * 0.5f;
                f1.d.s(Canvas, q6.f27456a, c1.c.f2936b, a2.a(fD, c1.f.b(Canvas.f())), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, 120);
                f1.d.s(Canvas, this.f21005b ? of.k.A : d1.u.c(0.3f, of.k.A), d9.a.a(fD, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT), a2.a(c1.f.d(Canvas.f()) - fD, c1.f.b(Canvas.f())), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, 120);
                break;
            case 2:
                y1.j semantics2 = (y1.j) obj;
                kotlin.jvm.internal.m.f(semantics2, "$this$semantics");
                y1.s.g(semantics2, this.f21005b);
                break;
            default:
                f1.d Canvas2 = (f1.d) obj;
                kotlin.jvm.internal.m.f(Canvas2, "$this$Canvas");
                f1.d.s(Canvas2, d1.h0.d(4278914061L), 0L, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, 126);
                float f10 = 2;
                float f11 = 4;
                f1.d.s(Canvas2, this.f21005b ? of.k.f28742t : of.k.f28744v, d9.a.a(Canvas2.W(f10), Canvas2.W(f10)), a2.a(c1.f.d(Canvas2.f()) - Canvas2.W(f11), c1.f.b(Canvas2.f()) - Canvas2.W(f11)), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, 120);
                f1.d.s(Canvas2, d1.u.c(0.25f, d1.u.f19344b), d9.a.a(Canvas2.W(f10), c1.f.b(Canvas2.f()) - Canvas2.W(6)), a2.a(c1.f.d(Canvas2.f()) - Canvas2.W(f11), Canvas2.W(f11)), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, 120);
                break;
        }
        return vf.r.f34459a;
    }
}
