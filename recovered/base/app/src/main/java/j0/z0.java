package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f24781a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f24782b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f24783c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f24784d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f24785e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f24786f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f24787g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f24788h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f24789i;
    public final long j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f24790k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f24791l;

    public z0(long j, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20) {
        this.f24781a = j;
        this.f24782b = j10;
        this.f24783c = j11;
        this.f24784d = j12;
        this.f24785e = j13;
        this.f24786f = j14;
        this.f24787g = j15;
        this.f24788h = j16;
        this.f24789i = j17;
        this.j = j18;
        this.f24790k = j19;
        this.f24791l = j20;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof z0)) {
            return false;
        }
        z0 z0Var = (z0) obj;
        return d1.u.d(this.f24781a, z0Var.f24781a) && d1.u.d(this.f24782b, z0Var.f24782b) && d1.u.d(this.f24783c, z0Var.f24783c) && d1.u.d(this.f24784d, z0Var.f24784d) && d1.u.d(this.f24785e, z0Var.f24785e) && d1.u.d(this.f24786f, z0Var.f24786f) && d1.u.d(this.f24787g, z0Var.f24787g) && d1.u.d(this.f24788h, z0Var.f24788h) && d1.u.d(this.f24789i, z0Var.f24789i) && d1.u.d(this.j, z0Var.j) && d1.u.d(this.f24790k, z0Var.f24790k) && d1.u.d(this.f24791l, z0Var.f24791l);
    }

    public final int hashCode() {
        int i4 = d1.u.f19350h;
        return Long.hashCode(this.f24791l) + s.f0.g(s.f0.g(s.f0.g(s.f0.g(s.f0.g(s.f0.g(s.f0.g(s.f0.g(s.f0.g(s.f0.g(Long.hashCode(this.f24781a) * 31, this.f24782b, 31), this.f24783c, 31), this.f24784d, 31), this.f24785e, 31), this.f24786f, 31), this.f24787g, 31), this.f24788h, 31), this.f24789i, 31), this.j, 31), this.f24790k, 31);
    }
}
