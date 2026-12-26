package h3;

import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f23077a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f23078b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f23079c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f23080d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f23081e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f23082f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f23083g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f23084h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f23085i;

    public final float a(long j) {
        long j10 = this.f23081e;
        if (j < j10) {
            return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        }
        long j11 = this.f23083g;
        if (j11 < 0 || j < j11) {
            return d.b((j - j10) / this.f23077a, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f) * 0.5f;
        }
        float f10 = this.f23084h;
        return (d.b((j - j11) / this.f23085i, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f) * f10) + (1.0f - f10);
    }
}
