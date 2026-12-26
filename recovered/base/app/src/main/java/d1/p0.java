package d1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f19338b = h0.i(0.5f, 0.5f);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f19339c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f19340a;

    public static String a(long j) {
        return "TransformOrigin(packedValue=" + j + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof p0) {
            return this.f19340a == ((p0) obj).f19340a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f19340a);
    }

    public final String toString() {
        return a(this.f19340a);
    }
}
