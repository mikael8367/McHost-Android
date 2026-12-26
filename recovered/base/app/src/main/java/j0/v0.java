package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f24642a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f24643b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f24644c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f24645d;

    public v0(long j, long j10, long j11, long j12) {
        this.f24642a = j;
        this.f24643b = j10;
        this.f24644c = j11;
        this.f24645d = j12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof v0)) {
            return false;
        }
        v0 v0Var = (v0) obj;
        return d1.u.d(this.f24642a, v0Var.f24642a) && d1.u.d(this.f24643b, v0Var.f24643b) && d1.u.d(this.f24644c, v0Var.f24644c) && d1.u.d(this.f24645d, v0Var.f24645d);
    }

    public final int hashCode() {
        int i4 = d1.u.f19350h;
        return Long.hashCode(this.f24645d) + s.f0.g(s.f0.g(Long.hashCode(this.f24642a) * 31, this.f24643b, 31), this.f24644c, 31);
    }
}
