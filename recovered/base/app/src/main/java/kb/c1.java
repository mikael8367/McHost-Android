package kb;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c1 extends g2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f25579a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f25580b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f25581c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f25582d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f25583e;

    public c1(long j, String str, String str2, long j10, int i4) {
        this.f25579a = j;
        this.f25580b = str;
        this.f25581c = str2;
        this.f25582d = j10;
        this.f25583e = i4;
    }

    public final boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof g2) {
            c1 c1Var = (c1) ((g2) obj);
            String str2 = c1Var.f25581c;
            if (this.f25579a == c1Var.f25579a && this.f25580b.equals(c1Var.f25580b) && ((str = this.f25581c) != null ? str.equals(str2) : str2 == null) && this.f25582d == c1Var.f25582d && this.f25583e == c1Var.f25583e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.f25579a;
        int iHashCode = (((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.f25580b.hashCode()) * 1000003;
        String str = this.f25581c;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        long j10 = this.f25582d;
        return ((iHashCode2 ^ ((int) ((j10 >>> 32) ^ j10))) * 1000003) ^ this.f25583e;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Frame{pc=");
        sb2.append(this.f25579a);
        sb2.append(", symbol=");
        sb2.append(this.f25580b);
        sb2.append(", file=");
        sb2.append(this.f25581c);
        sb2.append(", offset=");
        sb2.append(this.f25582d);
        sb2.append(", importance=");
        return l.c.f(this.f25583e, "}", sb2);
    }
}
