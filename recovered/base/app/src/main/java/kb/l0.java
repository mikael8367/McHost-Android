package kb;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l0 extends y1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f25709a;

    public l0(int i4) {
        this.f25709a = i4;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof y1) {
            if (this.f25709a == ((l0) ((y1) obj)).f25709a) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return 1000003 ^ this.f25709a;
    }

    public final String toString() {
        return l.c.f(this.f25709a, "}", new StringBuilder("ProfilingTrigger{trigger="));
    }
}
