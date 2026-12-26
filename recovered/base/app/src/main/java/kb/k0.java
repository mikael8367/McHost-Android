package kb;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k0 extends z1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l0 f25694a;

    public k0(l0 l0Var) {
        this.f25694a = l0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof z1)) {
            return false;
        }
        return this.f25694a.equals(((k0) ((z1) obj)).f25694a);
    }

    public final int hashCode() {
        return this.f25694a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return "ProfilingManagerInfo{profilingTrigger=" + this.f25694a + "}";
    }
}
