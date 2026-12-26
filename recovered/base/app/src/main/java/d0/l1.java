package d0;

import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class l1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t.a0 f19126a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f19127b;

    static {
        a8.g gVar = new a8.g(20, (byte) 0);
        gVar.f295b = 1000;
        Float fValueOf = Float.valueOf(1.0f);
        gVar.a(fValueOf, 0);
        gVar.a(fValueOf, 499);
        Float fValueOf2 = Float.valueOf(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        gVar.a(fValueOf2, UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE);
        gVar.a(fValueOf2, 999);
        f19126a = t.c.m(new t.f0(gVar), 6);
        f19127b = 2;
    }
}
