package kb;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class w0 extends i2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f25874a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e2 f25875b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final u1 f25876c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final z1 f25877d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final z0 f25878e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f25879f;

    public w0(List list, e2 e2Var, u1 u1Var, z1 z1Var, z0 z0Var, List list2) {
        this.f25874a = list;
        this.f25875b = e2Var;
        this.f25876c = u1Var;
        this.f25877d = z1Var;
        this.f25878e = z0Var;
        this.f25879f = list2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof i2)) {
            return false;
        }
        i2 i2Var = (i2) obj;
        List list = this.f25874a;
        if (list == null) {
            if (((w0) i2Var).f25874a != null) {
                return false;
            }
        } else if (!list.equals(((w0) i2Var).f25874a)) {
            return false;
        }
        e2 e2Var = this.f25875b;
        if (e2Var == null) {
            if (((w0) i2Var).f25875b != null) {
                return false;
            }
        } else if (!e2Var.equals(((w0) i2Var).f25875b)) {
            return false;
        }
        u1 u1Var = this.f25876c;
        if (u1Var == null) {
            if (((w0) i2Var).f25876c != null) {
                return false;
            }
        } else if (!u1Var.equals(((w0) i2Var).f25876c)) {
            return false;
        }
        z1 z1Var = this.f25877d;
        if (z1Var == null) {
            if (((w0) i2Var).f25877d != null) {
                return false;
            }
        } else if (!z1Var.equals(((w0) i2Var).f25877d)) {
            return false;
        }
        w0 w0Var = (w0) i2Var;
        return this.f25878e.equals(w0Var.f25878e) && this.f25879f.equals(w0Var.f25879f);
    }

    public final int hashCode() {
        List list = this.f25874a;
        int iHashCode = ((list == null ? 0 : list.hashCode()) ^ 1000003) * 1000003;
        e2 e2Var = this.f25875b;
        int iHashCode2 = (iHashCode ^ (e2Var == null ? 0 : e2Var.hashCode())) * 1000003;
        u1 u1Var = this.f25876c;
        int iHashCode3 = (iHashCode2 ^ (u1Var == null ? 0 : u1Var.hashCode())) * 1000003;
        z1 z1Var = this.f25877d;
        return (((((z1Var != null ? z1Var.hashCode() : 0) ^ iHashCode3) * 1000003) ^ this.f25878e.hashCode()) * 1000003) ^ this.f25879f.hashCode();
    }

    public final String toString() {
        return "Execution{threads=" + this.f25874a + ", exception=" + this.f25875b + ", appExitInfo=" + this.f25876c + ", profilingManagerInfo=" + this.f25877d + ", signal=" + this.f25878e + ", binaries=" + this.f25879f + "}";
    }
}
