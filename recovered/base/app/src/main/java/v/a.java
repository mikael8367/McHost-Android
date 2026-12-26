package v;

import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33658a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k0 f33659b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(k0 k0Var, int i4) {
        super(1);
        this.f33658a = i4;
        this.f33659b = k0Var;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [kg.c, kotlin.jvm.internal.n] */
    @Override // kg.c
    public final Object invoke(Object obj) {
        switch (this.f33658a) {
            case 0:
                return (Boolean) this.f33659b.L.invoke((n1.q) obj);
            default:
                return Boolean.valueOf(!(this.f33659b.f33753d0.a(n1.o.f((n1.q) obj, true)) == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
        }
    }
}
