package kb;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g1 extends l2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Double f25652a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f25653b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f25654c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f25655d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f25656e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f25657f;

    public g1(Double d10, int i4, boolean z2, int i10, long j, long j10) {
        this.f25652a = d10;
        this.f25653b = i4;
        this.f25654c = z2;
        this.f25655d = i10;
        this.f25656e = j;
        this.f25657f = j10;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof l2) {
            l2 l2Var = (l2) obj;
            Double d10 = this.f25652a;
            if (d10 != null ? d10.equals(((g1) l2Var).f25652a) : ((g1) l2Var).f25652a == null) {
                g1 g1Var = (g1) l2Var;
                if (this.f25653b == g1Var.f25653b && this.f25654c == g1Var.f25654c && this.f25655d == g1Var.f25655d && this.f25656e == g1Var.f25656e && this.f25657f == g1Var.f25657f) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        Double d10 = this.f25652a;
        int iHashCode = ((((((((d10 == null ? 0 : d10.hashCode()) ^ 1000003) * 1000003) ^ this.f25653b) * 1000003) ^ (this.f25654c ? 1231 : 1237)) * 1000003) ^ this.f25655d) * 1000003;
        long j = this.f25656e;
        long j10 = this.f25657f;
        return ((iHashCode ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ ((int) (j10 ^ (j10 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Device{batteryLevel=");
        sb2.append(this.f25652a);
        sb2.append(", batteryVelocity=");
        sb2.append(this.f25653b);
        sb2.append(", proximityOn=");
        sb2.append(this.f25654c);
        sb2.append(", orientation=");
        sb2.append(this.f25655d);
        sb2.append(", ramUsed=");
        sb2.append(this.f25656e);
        sb2.append(", diskUsed=");
        return a4.a.g(this.f25657f, "}", sb2);
    }
}
