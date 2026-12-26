package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f24345a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f24346b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f24347c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f24348d;

    public m0(long j, long j10, long j11, long j12) {
        this.f24345a = j;
        this.f24346b = j10;
        this.f24347c = j11;
        this.f24348d = j12;
    }

    public final m0 a(long j, long j10, long j11, long j12) {
        long j13 = d1.u.f19349g;
        if (j == j13) {
            j = this.f24345a;
        }
        return new m0(j, j10 != j13 ? j10 : this.f24346b, j11 != j13 ? j11 : this.f24347c, j12 != j13 ? j12 : this.f24348d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof m0)) {
            return false;
        }
        m0 m0Var = (m0) obj;
        return d1.u.d(this.f24345a, m0Var.f24345a) && d1.u.d(this.f24346b, m0Var.f24346b) && d1.u.d(this.f24347c, m0Var.f24347c) && d1.u.d(this.f24348d, m0Var.f24348d);
    }

    public final int hashCode() {
        int i4 = d1.u.f19350h;
        return Long.hashCode(this.f24348d) + s.f0.g(s.f0.g(Long.hashCode(this.f24345a) * 31, this.f24346b, 31), this.f24347c, 31);
    }
}
