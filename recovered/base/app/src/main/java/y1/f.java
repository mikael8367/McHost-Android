package y1;

import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f f36391c = new f(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, new pg.d(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f36392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final pg.d f36393b;

    public f(float f10, pg.d dVar) {
        this.f36392a = f10;
        this.f36393b = dVar;
        if (Float.isNaN(f10)) {
            throw new IllegalArgumentException("current must not be NaN");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f36392a == fVar.f36392a && this.f36393b.equals(fVar.f36393b);
    }

    public final int hashCode() {
        return (this.f36393b.hashCode() + (Float.hashCode(this.f36392a) * 31)) * 31;
    }

    public final String toString() {
        return "ProgressBarRangeInfo(current=" + this.f36392a + ", range=" + this.f36393b + ", steps=0)";
    }
}
