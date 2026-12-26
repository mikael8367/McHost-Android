package b1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1813a;

    public static String a(int i4) {
        if (i4 == 1) {
            return "Next";
        }
        if (i4 == 2) {
            return "Previous";
        }
        if (i4 == 3) {
            return "Left";
        }
        if (i4 == 4) {
            return "Right";
        }
        if (i4 == 5) {
            return "Up";
        }
        if (i4 == 6) {
            return "Down";
        }
        if (i4 == 7) {
            return "Enter";
        }
        return i4 == 8 ? "Exit" : "Invalid FocusDirection";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b) {
            return this.f1813a == ((b) obj).f1813a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f1813a);
    }

    public final String toString() {
        return a(this.f1813a);
    }
}
