package f2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21559a;

    public final boolean equals(Object obj) {
        if (obj instanceof p) {
            return this.f21559a == ((p) obj).f21559a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f21559a);
    }

    public final String toString() {
        int i4 = this.f21559a;
        if (i4 == 0) {
            return "None";
        }
        if (i4 == 1) {
            return "All";
        }
        if (i4 == 2) {
            return "Weight";
        }
        return i4 == 3 ? "Style" : "Invalid";
    }
}
