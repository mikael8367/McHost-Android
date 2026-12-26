package g2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21854a;

    public static String a(int i4) {
        if (i4 == 0) {
            return "None";
        }
        if (i4 == 1) {
            return "Default";
        }
        if (i4 == 2) {
            return "Go";
        }
        if (i4 == 3) {
            return "Search";
        }
        if (i4 == 4) {
            return "Send";
        }
        if (i4 == 5) {
            return "Previous";
        }
        if (i4 == 6) {
            return "Next";
        }
        return i4 == 7 ? "Done" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof l) {
            return this.f21854a == ((l) obj).f21854a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f21854a);
    }

    public final String toString() {
        return a(this.f21854a);
    }
}
