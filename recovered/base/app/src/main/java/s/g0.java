package s;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f31717a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f31718b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f31719c;

    public g0(float f10, float f11, long j) {
        this.f31717a = f10;
        this.f31718b = f11;
        this.f31719c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        return Float.compare(this.f31717a, g0Var.f31717a) == 0 && Float.compare(this.f31718b, g0Var.f31718b) == 0 && this.f31719c == g0Var.f31719c;
    }

    public final int hashCode() {
        return Long.hashCode(this.f31719c) + f0.d(this.f31718b, Float.hashCode(this.f31717a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FlingInfo(initialVelocity=");
        sb2.append(this.f31717a);
        sb2.append(", distance=");
        sb2.append(this.f31718b);
        sb2.append(", duration=");
        return f0.p(sb2, this.f31719c, ')');
    }
}
