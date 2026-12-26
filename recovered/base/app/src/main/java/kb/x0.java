package kb;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class x0 extends d2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f25885a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f25886b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f25887c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f25888d;

    public x0(long j, long j10, String str, String str2) {
        this.f25885a = j;
        this.f25886b = j10;
        this.f25887c = str;
        this.f25888d = str2;
    }

    public final boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof d2) {
            x0 x0Var = (x0) ((d2) obj);
            String str2 = x0Var.f25888d;
            if (this.f25885a == x0Var.f25885a && this.f25886b == x0Var.f25886b && this.f25887c.equals(x0Var.f25887c) && ((str = this.f25888d) != null ? str.equals(str2) : str2 == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.f25885a;
        long j10 = this.f25886b;
        int iHashCode = (((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j10 >>> 32) ^ j10))) * 1000003) ^ this.f25887c.hashCode()) * 1000003;
        String str = this.f25888d;
        return iHashCode ^ (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BinaryImage{baseAddress=");
        sb2.append(this.f25885a);
        sb2.append(", size=");
        sb2.append(this.f25886b);
        sb2.append(", name=");
        sb2.append(this.f25887c);
        sb2.append(", uuid=");
        return l.c.n(sb2, this.f25888d, "}");
    }
}
