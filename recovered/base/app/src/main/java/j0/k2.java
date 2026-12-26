package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f24280a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f24281b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f24282c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f24283d;

    public k2(long j, long j10, long j11, long j12) {
        this.f24280a = j;
        this.f24281b = j10;
        this.f24282c = j11;
        this.f24283d = j12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof k2)) {
            return false;
        }
        k2 k2Var = (k2) obj;
        return d1.u.d(this.f24280a, k2Var.f24280a) && d1.u.d(this.f24281b, k2Var.f24281b) && d1.u.d(this.f24282c, k2Var.f24282c) && d1.u.d(this.f24283d, k2Var.f24283d);
    }

    public final int hashCode() {
        int i4 = d1.u.f19350h;
        return Long.hashCode(this.f24283d) + s.f0.g(s.f0.g(Long.hashCode(this.f24280a) * 31, this.f24281b, 31), this.f24282c, 31);
    }
}
