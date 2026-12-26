package d1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f19289a;

    public final boolean equals(Object obj) {
        if (obj instanceof a0) {
            return this.f19289a == ((a0) obj).f19289a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f19289a);
    }

    public final String toString() {
        int i4 = this.f19289a;
        if (i4 == 0) {
            return "Argb8888";
        }
        if (i4 == 1) {
            return "Alpha8";
        }
        if (i4 == 2) {
            return "Rgb565";
        }
        if (i4 == 3) {
            return "F16";
        }
        return i4 == 4 ? "Gpu" : "Unknown";
    }
}
