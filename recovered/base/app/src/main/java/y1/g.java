package y1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f36394a;

    public final boolean equals(Object obj) {
        if (obj instanceof g) {
            return this.f36394a == ((g) obj).f36394a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f36394a);
    }

    public final String toString() {
        int i4 = this.f36394a;
        if (i4 == 0) {
            return "Button";
        }
        if (i4 == 1) {
            return "Checkbox";
        }
        if (i4 == 2) {
            return "Switch";
        }
        if (i4 == 3) {
            return "RadioButton";
        }
        if (i4 == 4) {
            return "Tab";
        }
        if (i4 == 5) {
            return "Image";
        }
        return i4 == 6 ? "DropdownList" : "Unknown";
    }
}
