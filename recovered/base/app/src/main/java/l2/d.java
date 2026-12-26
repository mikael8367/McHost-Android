package l2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26503a;

    public static String a(int i4) {
        if (i4 == 1) {
            return "Hyphens.None";
        }
        if (i4 == 2) {
            return "Hyphens.Auto";
        }
        return i4 == Integer.MIN_VALUE ? "Hyphens.Unspecified" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            return this.f26503a == ((d) obj).f26503a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f26503a);
    }

    public final String toString() {
        return a(this.f26503a);
    }
}
