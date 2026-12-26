package kb;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q1 f25776a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s1 f25777b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final r1 f25778c;

    public p1(q1 q1Var, s1 s1Var, r1 r1Var) {
        this.f25776a = q1Var;
        this.f25777b = s1Var;
        this.f25778c = r1Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof p1) {
            p1 p1Var = (p1) obj;
            if (this.f25776a.equals(p1Var.f25776a) && this.f25777b.equals(p1Var.f25777b) && this.f25778c.equals(p1Var.f25778c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f25776a.hashCode() ^ 1000003) * 1000003) ^ this.f25777b.hashCode()) * 1000003) ^ this.f25778c.hashCode();
    }

    public final String toString() {
        return "StaticSessionData{appData=" + this.f25776a + ", osData=" + this.f25777b + ", deviceData=" + this.f25778c + "}";
    }
}
