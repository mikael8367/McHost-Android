package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f23948a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f23949b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f23950c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f23951d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f23952e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f23953f;

    public b3(long j, long j10, long j11, long j12, long j13, long j14) {
        this.f23948a = j;
        this.f23949b = j10;
        this.f23950c = j11;
        this.f23951d = j12;
        this.f23952e = j13;
        this.f23953f = j14;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof b3)) {
            return false;
        }
        b3 b3Var = (b3) obj;
        return d1.u.d(this.f23948a, b3Var.f23948a) && d1.u.d(this.f23949b, b3Var.f23949b) && d1.u.d(this.f23950c, b3Var.f23950c) && d1.u.d(this.f23951d, b3Var.f23951d) && d1.u.d(this.f23952e, b3Var.f23952e) && d1.u.d(this.f23953f, b3Var.f23953f);
    }

    public final int hashCode() {
        int i4 = d1.u.f19350h;
        return Long.hashCode(this.f23953f) + s.f0.g(s.f0.g(s.f0.g(s.f0.g(Long.hashCode(this.f23948a) * 31, this.f23949b, 31), this.f23950c, 31), this.f23951d, 31), this.f23952e, 31);
    }
}
