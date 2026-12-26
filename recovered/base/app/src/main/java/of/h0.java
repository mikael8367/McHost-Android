package of;

import com.unity3d.services.UnityAdsConstants;
import d1.m0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g0 f28704a = new g0(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.3f, 2, 1);

    public static final m0 a(float f10) {
        if (Float.compare(f10, 0) <= 0) {
            return d1.h0.f19312a;
        }
        if (Float.compare(f10, 6) <= 0) {
            return new g0(2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1, 4);
        }
        return Float.compare(f10, (float) 14) <= 0 ? new g0(3, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1, 4) : new g0(3, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2, 4);
    }

    public static final g0 b() {
        return f28704a;
    }
}
