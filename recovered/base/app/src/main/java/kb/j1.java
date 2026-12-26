package kb;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j1 extends o2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n2 f25681a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f25682b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f25683c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f25684d;

    public j1(k1 k1Var, String str, String str2, long j) {
        this.f25681a = k1Var;
        this.f25682b = str;
        this.f25683c = str2;
        this.f25684d = j;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof o2) {
            j1 j1Var = (j1) ((o2) obj);
            if (this.f25681a.equals(j1Var.f25681a) && this.f25682b.equals(j1Var.f25682b) && this.f25683c.equals(j1Var.f25683c) && this.f25684d == j1Var.f25684d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (((((this.f25681a.hashCode() ^ 1000003) * 1000003) ^ this.f25682b.hashCode()) * 1000003) ^ this.f25683c.hashCode()) * 1000003;
        long j = this.f25684d;
        return iHashCode ^ ((int) ((j >>> 32) ^ j));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RolloutAssignment{rolloutVariant=");
        sb2.append(this.f25681a);
        sb2.append(", parameterKey=");
        sb2.append(this.f25682b);
        sb2.append(", parameterValue=");
        sb2.append(this.f25683c);
        sb2.append(", templateVersion=");
        return a4.a.g(this.f25684d, "}", sb2);
    }
}
