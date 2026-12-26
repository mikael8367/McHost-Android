package j0;

import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v1 extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f24646a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f24647b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(float f10, long j) {
        super(1);
        this.f24646a = f10;
        this.f24647b = j;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        f1.d dVar = (f1.d) obj;
        float f10 = this.f24646a;
        float f11 = 2;
        dVar.C(this.f24647b, d9.a.a(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, dVar.W(f10) / f11), d9.a.a(c1.f.d(dVar.f()), dVar.W(f10) / f11), dVar.W(f10), (496 & 16) != 0 ? 0 : 1);
        return vf.r.f34459a;
    }
}
