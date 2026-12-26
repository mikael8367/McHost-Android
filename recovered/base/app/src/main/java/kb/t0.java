package kb;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t0 extends q2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f25836a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f25837b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k2 f25838c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final l2 f25839d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final m2 f25840e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p2 f25841f;

    public t0(long j, String str, k2 k2Var, l2 l2Var, m2 m2Var, p2 p2Var) {
        this.f25836a = j;
        this.f25837b = str;
        this.f25838c = k2Var;
        this.f25839d = l2Var;
        this.f25840e = m2Var;
        this.f25841f = p2Var;
    }

    public final s0 a() {
        s0 s0Var = new s0();
        s0Var.f25823a = this.f25836a;
        s0Var.f25824b = this.f25837b;
        s0Var.f25825c = this.f25838c;
        s0Var.f25826d = this.f25839d;
        s0Var.f25827e = this.f25840e;
        s0Var.f25828f = this.f25841f;
        s0Var.f25829g = (byte) 1;
        return s0Var;
    }

    public final boolean equals(Object obj) {
        m2 m2Var;
        p2 p2Var;
        if (obj == this) {
            return true;
        }
        if (obj instanceof q2) {
            t0 t0Var = (t0) ((q2) obj);
            p2 p2Var2 = t0Var.f25841f;
            m2 m2Var2 = t0Var.f25840e;
            if (this.f25836a == t0Var.f25836a && this.f25837b.equals(t0Var.f25837b) && this.f25838c.equals(t0Var.f25838c) && this.f25839d.equals(t0Var.f25839d) && ((m2Var = this.f25840e) != null ? m2Var.equals(m2Var2) : m2Var2 == null) && ((p2Var = this.f25841f) != null ? p2Var.equals(p2Var2) : p2Var2 == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.f25836a;
        int iHashCode = (((((((((int) ((j >>> 32) ^ j)) ^ 1000003) * 1000003) ^ this.f25837b.hashCode()) * 1000003) ^ this.f25838c.hashCode()) * 1000003) ^ this.f25839d.hashCode()) * 1000003;
        m2 m2Var = this.f25840e;
        int iHashCode2 = (iHashCode ^ (m2Var == null ? 0 : m2Var.hashCode())) * 1000003;
        p2 p2Var = this.f25841f;
        return iHashCode2 ^ (p2Var != null ? p2Var.hashCode() : 0);
    }

    public final String toString() {
        return "Event{timestamp=" + this.f25836a + ", type=" + this.f25837b + ", app=" + this.f25838c + ", device=" + this.f25839d + ", log=" + this.f25840e + ", rollouts=" + this.f25841f + "}";
    }
}
