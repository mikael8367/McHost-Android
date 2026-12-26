package n1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f28316a;

    public static final boolean a(long j, long j10) {
        return j == j10;
    }

    public static String b(long j) {
        return "PointerId(value=" + j + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof p) {
            return this.f28316a == ((p) obj).f28316a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f28316a);
    }

    public final String toString() {
        return b(this.f28316a);
    }
}
