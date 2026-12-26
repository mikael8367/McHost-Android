package of;

import com.unity3d.services.UnityAdsConstants;
import kb.a2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f28671a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f28672b;

    public /* synthetic */ d(long j, long j10) {
        this.f28671a = j;
        this.f28672b = j10;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        f1.d drawBehind = (f1.d) obj;
        kotlin.jvm.internal.m.f(drawBehind, "$this$drawBehind");
        f1.d.s(drawBehind, this.f28671a, 0L, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, 126);
        f1.d.s(drawBehind, this.f28672b, 0L, a2.a(c1.f.d(drawBehind.f()), c1.f.b(drawBehind.f()) - drawBehind.W(4)), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, 122);
        f1.d.s(drawBehind, d1.u.c(0.18f, d1.u.f19345c), 0L, a2.a(c1.f.d(drawBehind.f()), drawBehind.W(2)), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, 122);
        return vf.r.f34459a;
    }
}
