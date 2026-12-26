package v;

import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o implements y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f33781a;

    public o(p pVar) {
        this.f33781a = pVar;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [kg.c, kotlin.jvm.internal.n] */
    @Override // v.y0
    public final float a(float f10) {
        return Float.isNaN(f10) ? UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT : ((Number) this.f33781a.f33793a.invoke(Float.valueOf(f10))).floatValue();
    }
}
