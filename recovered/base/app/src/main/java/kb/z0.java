package kb;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z0 extends f2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f25899a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f25900b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f25901c;

    public z0(long j, String str, String str2) {
        this.f25899a = str;
        this.f25900b = str2;
        this.f25901c = j;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f2) {
            z0 z0Var = (z0) ((f2) obj);
            if (this.f25899a.equals(z0Var.f25899a) && this.f25900b.equals(z0Var.f25900b) && this.f25901c == z0Var.f25901c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (((this.f25899a.hashCode() ^ 1000003) * 1000003) ^ this.f25900b.hashCode()) * 1000003;
        long j = this.f25901c;
        return iHashCode ^ ((int) ((j >>> 32) ^ j));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Signal{name=");
        sb2.append(this.f25899a);
        sb2.append(", code=");
        sb2.append(this.f25900b);
        sb2.append(", address=");
        return a4.a.g(this.f25901c, "}", sb2);
    }
}
