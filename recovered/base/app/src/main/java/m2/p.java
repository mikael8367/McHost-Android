package m2;

import cf.j3;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f28126b = j3.a(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f28127c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f28128a;

    public /* synthetic */ p(long j) {
        this.f28128a = j;
    }

    public static long a(long j, float f10, float f11, int i4) {
        if ((i4 & 1) != 0) {
            f10 = b(j);
        }
        if ((i4 & 2) != 0) {
            f11 = c(j);
        }
        return j3.a(f10, f11);
    }

    public static final float b(long j) {
        return Float.intBitsToFloat((int) (j >> 32));
    }

    public static final float c(long j) {
        return Float.intBitsToFloat((int) (j & 4294967295L));
    }

    public static final long d(long j, long j10) {
        return j3.a(b(j) - b(j10), c(j) - c(j10));
    }

    public static final long e(long j, long j10) {
        return j3.a(b(j10) + b(j), c(j10) + c(j));
    }

    public static String f(long j) {
        return "(" + b(j) + ", " + c(j) + ") px/sec";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof p) {
            return this.f28128a == ((p) obj).f28128a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f28128a);
    }

    public final String toString() {
        return f(this.f28128a);
    }
}
