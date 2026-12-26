package l2;

import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f26506a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f26507b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f26508c;

    static {
        a(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        a(0.5f);
        f26506a = 0.5f;
        a(-1.0f);
        f26507b = -1.0f;
        a(1.0f);
        f26508c = 1.0f;
    }

    public static void a(float f10) {
        if ((UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT > f10 || f10 > 1.0f) && f10 != -1.0f) {
            throw new IllegalStateException("topRatio should be in [0..1] range or -1");
        }
    }
}
