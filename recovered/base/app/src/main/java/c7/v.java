package c7;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v extends i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h0 f3062a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g0 f3063b;

    public v(h0 h0Var, g0 g0Var) {
        this.f3062a = h0Var;
        this.f3063b = g0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof i0) {
            i0 i0Var = (i0) obj;
            h0 h0Var = this.f3062a;
            if (h0Var != null ? h0Var.equals(((v) i0Var).f3062a) : ((v) i0Var).f3062a == null) {
                g0 g0Var = this.f3063b;
                if (g0Var != null ? g0Var.equals(((v) i0Var).f3063b) : ((v) i0Var).f3063b == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        h0 h0Var = this.f3062a;
        int iHashCode = ((h0Var == null ? 0 : h0Var.hashCode()) ^ 1000003) * 1000003;
        g0 g0Var = this.f3063b;
        return (g0Var != null ? g0Var.hashCode() : 0) ^ iHashCode;
    }

    public final String toString() {
        return "NetworkConnectionInfo{networkType=" + this.f3062a + ", mobileSubtype=" + this.f3063b + "}";
    }
}
