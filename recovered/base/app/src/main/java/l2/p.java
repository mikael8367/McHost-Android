package l2;

import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p f26524c = new p(1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f26525a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f26526b;

    public p(float f10, float f11) {
        this.f26525a = f10;
        this.f26526b = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return this.f26525a == pVar.f26525a && this.f26526b == pVar.f26526b;
    }

    public final int hashCode() {
        return Float.hashCode(this.f26526b) + (Float.hashCode(this.f26525a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TextGeometricTransform(scaleX=");
        sb2.append(this.f26525a);
        sb2.append(", skewX=");
        return l.c.k(sb2, this.f26526b, ')');
    }
}
