package z;

import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f36838a = UnityAdsConstants.RequestPolicy.RETRY_MAX_INTERVAL;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f36839b = 1500;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f36840c = 50;

    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object, java.util.List] */
    public static final boolean a(oj.a aVar, int i4) {
        int iH = ((y.v) aVar.f28842b).h();
        y.r rVar = (y.r) wf.m.u0(((y.v) aVar.f28842b).j().f36322g);
        return i4 <= (rVar != null ? rVar.f36327a : 0) && iH <= i4;
    }
}
