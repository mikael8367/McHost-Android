package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f23967a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f23968b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f23969c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f23970d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f23971e;

    public b7(long j, long j10, long j11, long j12, long j13) {
        this.f23967a = j;
        this.f23968b = j10;
        this.f23969c = j11;
        this.f23970d = j12;
        this.f23971e = j13;
    }

    public final b7 a(long j, long j10, long j11, long j12, long j13) {
        long j14 = d1.u.f19349g;
        return new b7(j != j14 ? j : this.f23967a, j10 != j14 ? j10 : this.f23968b, j11 != j14 ? j11 : this.f23969c, j12 != j14 ? j12 : this.f23970d, j13 != j14 ? j13 : this.f23971e);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof b7)) {
            return false;
        }
        b7 b7Var = (b7) obj;
        return d1.u.d(this.f23967a, b7Var.f23967a) && d1.u.d(this.f23968b, b7Var.f23968b) && d1.u.d(this.f23969c, b7Var.f23969c) && d1.u.d(this.f23970d, b7Var.f23970d) && d1.u.d(this.f23971e, b7Var.f23971e);
    }

    public final int hashCode() {
        int i4 = d1.u.f19350h;
        return Long.hashCode(this.f23971e) + s.f0.g(s.f0.g(s.f0.g(Long.hashCode(this.f23967a) * 31, this.f23968b, 31), this.f23969c, 31), this.f23970d, 31);
    }
}
