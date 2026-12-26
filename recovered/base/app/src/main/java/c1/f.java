package c1;

import cf.sj;
import com.unity3d.services.UnityAdsConstants;
import kb.a2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f2954b = a2.a(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f2955c = a2.a(Float.NaN, Float.NaN);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f2956d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f2957a;

    public /* synthetic */ f(long j) {
        this.f2957a = j;
    }

    public static final boolean a(long j, long j10) {
        return j == j10;
    }

    public static final float b(long j) {
        if (j != f2955c) {
            return Float.intBitsToFloat((int) (j & 4294967295L));
        }
        throw new IllegalStateException("Size is unspecified");
    }

    public static final float c(long j) {
        return Math.min(Math.abs(d(j)), Math.abs(b(j)));
    }

    public static final float d(long j) {
        if (j != f2955c) {
            return Float.intBitsToFloat((int) (j >> 32));
        }
        throw new IllegalStateException("Size is unspecified");
    }

    public static final boolean e(long j) {
        return d(j) <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || b(j) <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    public static String f(long j) {
        if (j == f2955c) {
            return "Size.Unspecified";
        }
        return "Size(" + sj.v(d(j)) + ", " + sj.v(b(j)) + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f) {
            return this.f2957a == ((f) obj).f2957a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f2957a);
    }

    public final String toString() {
        return f(this.f2957a);
    }
}
