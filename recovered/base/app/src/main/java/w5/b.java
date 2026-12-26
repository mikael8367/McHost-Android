package w5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f34720a;

    public b(int i4) {
        this.f34720a = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && this.f34720a == ((b) obj).f34720a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f34720a);
    }

    public final String toString() {
        return com.google.android.recaptcha.internal.a.n(new StringBuilder("ConstraintsNotMet(reason="), this.f34720a, ')');
    }
}
