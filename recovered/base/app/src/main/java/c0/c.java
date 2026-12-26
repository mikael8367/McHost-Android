package c0;

import c1.f;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f2924a;

    public c(float f10) {
        this.f2924a = f10;
        if (f10 < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || f10 > 100.0f) {
            throw new IllegalArgumentException("The percent should be in the range of [0, 100]");
        }
    }

    @Override // c0.a
    public final float a(long j, m2.b bVar) {
        return (this.f2924a / 100.0f) * f.c(j);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && Float.compare(this.f2924a, ((c) obj).f2924a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f2924a);
    }

    public final String toString() {
        return "CornerSize(size = " + this.f2924a + "%)";
    }
}
