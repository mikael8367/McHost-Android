package k1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f25416a;

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            return this.f25416a == ((a) obj).f25416a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f25416a);
    }

    public final String toString() {
        int i4 = this.f25416a;
        if (i4 == 1) {
            return "Touch";
        }
        return i4 == 2 ? "Keyboard" : "Error";
    }
}
