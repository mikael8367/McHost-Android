package s;

import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t.w f31708a;

    public e0(t.w wVar) {
        this.f31708a = wVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof e0) {
            return Float.compare(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) == 0 && kotlin.jvm.internal.m.a(this.f31708a, ((e0) obj).f31708a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f31708a.hashCode() + (Float.hashCode(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) * 31);
    }

    public final String toString() {
        return "Fade(alpha=0.0, animationSpec=" + this.f31708a + ')';
    }
}
