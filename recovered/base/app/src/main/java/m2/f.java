package m2;

import cf.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f28102b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f28103c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f28104a;

    static {
        float f10 = 0;
        f0.a(f10, f10);
        f28102b = f0.a(Float.NaN, Float.NaN);
    }

    public static final float a(long j) {
        if (j != f28102b) {
            return Float.intBitsToFloat((int) (j >> 32));
        }
        throw new IllegalStateException("DpOffset is unspecified");
    }

    public static final float b(long j) {
        if (j != f28102b) {
            return Float.intBitsToFloat((int) (j & 4294967295L));
        }
        throw new IllegalStateException("DpOffset is unspecified");
    }

    public static String c(long j) {
        if (j == f28102b) {
            return "DpOffset.Unspecified";
        }
        return "(" + ((Object) e.b(a(j))) + ", " + ((Object) e.b(b(j))) + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f) {
            return this.f28104a == ((f) obj).f28104a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f28104a);
    }

    public final String toString() {
        return c(this.f28104a);
    }
}
