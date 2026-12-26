package l2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26520a;

    public static String a(int i4) {
        if (i4 == 1) {
            return "Ltr";
        }
        if (i4 == 2) {
            return "Rtl";
        }
        if (i4 == 3) {
            return "Content";
        }
        if (i4 == 4) {
            return "ContentOrLtr";
        }
        if (i4 == 5) {
            return "ContentOrRtl";
        }
        return i4 == Integer.MIN_VALUE ? "Unspecified" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof k) {
            return this.f26520a == ((k) obj).f26520a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f26520a);
    }

    public final String toString() {
        return a(this.f26520a);
    }
}
