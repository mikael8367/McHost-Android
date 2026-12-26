package r5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f31423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f31424b;

    public d0(long j, long j10) {
        this.f31423a = j;
        this.f31424b = j10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && d0.class.equals(obj.getClass())) {
            d0 d0Var = (d0) obj;
            if (d0Var.f31423a == this.f31423a && d0Var.f31424b == this.f31424b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f31424b) + (Long.hashCode(this.f31423a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PeriodicityInfo{repeatIntervalMillis=");
        sb2.append(this.f31423a);
        sb2.append(", flexIntervalMillis=");
        return s.f0.p(sb2, this.f31424b, '}');
    }
}
