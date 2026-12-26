package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f24184a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f24185b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f24186c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f24187d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f24188e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f24189f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f24190g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f24191h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f24192i;
    public final long j;

    public h5(long j, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18) {
        this.f24184a = j;
        this.f24185b = j10;
        this.f24186c = j11;
        this.f24187d = j12;
        this.f24188e = j13;
        this.f24189f = j14;
        this.f24190g = j15;
        this.f24191h = j16;
        this.f24192i = j17;
        this.j = j18;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof h5)) {
            return false;
        }
        h5 h5Var = (h5) obj;
        return d1.u.d(this.f24184a, h5Var.f24184a) && d1.u.d(this.f24185b, h5Var.f24185b) && d1.u.d(this.f24186c, h5Var.f24186c) && d1.u.d(this.f24187d, h5Var.f24187d) && d1.u.d(this.f24188e, h5Var.f24188e) && d1.u.d(this.f24189f, h5Var.f24189f) && d1.u.d(this.f24190g, h5Var.f24190g) && d1.u.d(this.f24191h, h5Var.f24191h) && d1.u.d(this.f24192i, h5Var.f24192i) && d1.u.d(this.j, h5Var.j);
    }

    public final int hashCode() {
        int i4 = d1.u.f19350h;
        return Long.hashCode(this.j) + s.f0.g(s.f0.g(s.f0.g(s.f0.g(s.f0.g(s.f0.g(s.f0.g(s.f0.g(Long.hashCode(this.f24184a) * 31, this.f24185b, 31), this.f24186c, 31), this.f24187d, 31), this.f24188e, 31), this.f24189f, 31), this.f24190g, 31), this.f24191h, 31), this.f24192i, 31);
    }
}
