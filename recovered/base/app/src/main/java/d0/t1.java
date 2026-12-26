package d0;

import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t1 extends kotlin.jvm.internal.n implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w1 f19215b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t1(w1 w1Var, int i4) {
        super(0);
        this.f19214a = i4;
        this.f19215b = w1Var;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f19214a) {
            case 0:
                return Boolean.valueOf(this.f19215b.f19234a.h() > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            default:
                w1 w1Var = this.f19215b;
                return Boolean.valueOf(w1Var.f19234a.h() < w1Var.f19235b.h());
        }
    }
}
