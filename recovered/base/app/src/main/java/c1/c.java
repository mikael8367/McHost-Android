package c1;

import cf.sj;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f2936b = d9.a.a(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f2937c = d9.a.a(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f2938d = d9.a.a(Float.NaN, Float.NaN);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f2939e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f2940a;

    public static long a(int i4, long j) {
        int i10 = i4 & 1;
        float fE = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        float fD = i10 != 0 ? d(j) : 0.0f;
        if ((i4 & 2) != 0) {
            fE = e(j);
        }
        return d9.a.a(fD, fE);
    }

    public static final boolean b(long j, long j10) {
        return j == j10;
    }

    public static final float c(long j) {
        return (float) Math.sqrt((e(j) * e(j)) + (d(j) * d(j)));
    }

    public static final float d(long j) {
        if (j != f2938d) {
            return Float.intBitsToFloat((int) (j >> 32));
        }
        throw new IllegalStateException("Offset is unspecified");
    }

    public static final float e(long j) {
        if (j != f2938d) {
            return Float.intBitsToFloat((int) (j & 4294967295L));
        }
        throw new IllegalStateException("Offset is unspecified");
    }

    public static final long f(long j, long j10) {
        return d9.a.a(d(j) - d(j10), e(j) - e(j10));
    }

    public static final long g(long j, long j10) {
        return d9.a.a(d(j10) + d(j), e(j10) + e(j));
    }

    public static final long h(float f10, long j) {
        return d9.a.a(d(j) * f10, e(j) * f10);
    }

    public static String i(long j) {
        if (!d9.a.o(j)) {
            return "Offset.Unspecified";
        }
        return "Offset(" + sj.v(d(j)) + ", " + sj.v(e(j)) + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof c) {
            return this.f2940a == ((c) obj).f2940a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f2940a);
    }

    public final String toString() {
        return i(this.f2940a);
    }
}
