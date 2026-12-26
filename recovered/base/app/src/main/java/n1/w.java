package n1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f28350a;

    public final boolean equals(Object obj) {
        if (obj instanceof w) {
            return this.f28350a == ((w) obj).f28350a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f28350a);
    }

    public final String toString() {
        return "PointerKeyboardModifiers(packedValue=" + this.f28350a + ')';
    }
}
