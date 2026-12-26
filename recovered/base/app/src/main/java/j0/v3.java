package j0;

import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v3 extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24649a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f24650b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f24651c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v3(Object obj, int i4, long j) {
        super(1);
        this.f24649a = i4;
        this.f24650b = j;
        this.f24651c = obj;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        float fD;
        switch (this.f24649a) {
            case 0:
                f1.d.s((f1.d) obj, this.f24650b, 0L, 0L, ((Number) ((l0.h2) this.f24651c).getValue()).floatValue(), null, 118);
                break;
            case 1:
                s1.h0 h0Var = (s1.h0) obj;
                long j = this.f24650b;
                float fD2 = c1.f.d(j);
                float f10 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                if (fD2 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    float fW = h0Var.W(i4.f24233a);
                    f1.b bVar = h0Var.f31833a;
                    float fW2 = h0Var.W(((x.t0) this.f24651c).b(h0Var.getLayoutDirection())) - fW;
                    float f11 = 2;
                    float f12 = (fW * f11) + fD2 + fW2;
                    m2.l layoutDirection = h0Var.getLayoutDirection();
                    int[] iArr = h4.f24183a;
                    if (iArr[layoutDirection.ordinal()] == 1) {
                        fD = c1.f.d(bVar.f()) - f12;
                    } else {
                        fD = fW2 < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? 0.0f : fW2;
                    }
                    float f13 = fD;
                    if (iArr[h0Var.getLayoutDirection().ordinal()] == 1) {
                        float fD3 = c1.f.d(bVar.f());
                        if (fW2 >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                            f10 = fW2;
                        }
                        f12 = fD3 - f10;
                    }
                    float fB = c1.f.b(j);
                    float f14 = (-fB) / f11;
                    float f15 = fB / f11;
                    com.google.android.gms.internal.p000firebaseauthapi.f fVar = bVar.f21508b;
                    long jI = fVar.i();
                    fVar.h().g();
                    ((com.google.android.gms.internal.p000firebaseauthapi.f) ((r8.i) fVar.f16406b).f31512a).h().n(f13, f14, f12, f15, 0);
                    h0Var.a();
                    fVar.h().q();
                    fVar.m(jI);
                } else {
                    h0Var.a();
                }
                break;
            default:
                q1.p0.f((q1.p0) obj, (q1.q0) this.f24651c, this.f24650b);
                break;
        }
        return vf.r.f34459a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v3(q1.q0 q0Var, long j) {
        super(1);
        this.f24649a = 2;
        this.f24651c = q0Var;
        this.f24650b = j;
    }
}
