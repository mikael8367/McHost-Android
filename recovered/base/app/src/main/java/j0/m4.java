package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f24359a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f24360b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f24361c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f24362d;

    public m4(long j, long j10, long j11, long j12) {
        this.f24359a = j;
        this.f24360b = j10;
        this.f24361c = j11;
        this.f24362d = j12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof m4)) {
            return false;
        }
        m4 m4Var = (m4) obj;
        return d1.u.d(this.f24359a, m4Var.f24359a) && d1.u.d(this.f24360b, m4Var.f24360b) && d1.u.d(this.f24361c, m4Var.f24361c) && d1.u.d(this.f24362d, m4Var.f24362d);
    }

    public final int hashCode() {
        int i4 = d1.u.f19350h;
        return Long.hashCode(this.f24362d) + s.f0.g(s.f0.g(Long.hashCode(this.f24359a) * 31, this.f24360b, 31), this.f24361c, 31);
    }
}
