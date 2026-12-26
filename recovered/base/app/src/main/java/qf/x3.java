package qf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class x3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f31119a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f31120b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f31121c;

    public x3(long j, long j10, long j11) {
        this.f31119a = j;
        this.f31120b = j10;
        this.f31121c = j11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x3)) {
            return false;
        }
        x3 x3Var = (x3) obj;
        return this.f31119a == x3Var.f31119a && this.f31120b == x3Var.f31120b && this.f31121c == x3Var.f31121c;
    }

    public final int hashCode() {
        return Long.hashCode(this.f31121c) + s.f0.g(Long.hashCode(this.f31119a) * 31, this.f31120b, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CpuStat(utime=");
        sb2.append(this.f31119a);
        sb2.append(", stime=");
        sb2.append(this.f31120b);
        sb2.append(", systemTime=");
        return s.f0.p(sb2, this.f31121c, ')');
    }
}
