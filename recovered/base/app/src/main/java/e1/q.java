package e1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f20502a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f20503b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f20504c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final double f20505d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final double f20506e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final double f20507f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final double f20508g;

    public /* synthetic */ q(double d10, double d11, double d12, double d13, double d14) {
        this(d10, d11, d12, d13, d14, 0.0d, 0.0d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return Double.compare(this.f20502a, qVar.f20502a) == 0 && Double.compare(this.f20503b, qVar.f20503b) == 0 && Double.compare(this.f20504c, qVar.f20504c) == 0 && Double.compare(this.f20505d, qVar.f20505d) == 0 && Double.compare(this.f20506e, qVar.f20506e) == 0 && Double.compare(this.f20507f, qVar.f20507f) == 0 && Double.compare(this.f20508g, qVar.f20508g) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.f20508g) + ((Double.hashCode(this.f20507f) + ((Double.hashCode(this.f20506e) + ((Double.hashCode(this.f20505d) + ((Double.hashCode(this.f20504c) + ((Double.hashCode(this.f20503b) + (Double.hashCode(this.f20502a) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "TransferParameters(gamma=" + this.f20502a + ", a=" + this.f20503b + ", b=" + this.f20504c + ", c=" + this.f20505d + ", d=" + this.f20506e + ", e=" + this.f20507f + ", f=" + this.f20508g + ')';
    }

    public q(double d10, double d11, double d12, double d13, double d14, double d15, double d16) {
        this.f20502a = d10;
        this.f20503b = d11;
        this.f20504c = d12;
        this.f20505d = d13;
        this.f20506e = d14;
        this.f20507f = d15;
        this.f20508g = d16;
        if (Double.isNaN(d11) || Double.isNaN(d12) || Double.isNaN(d13) || Double.isNaN(d14) || Double.isNaN(d15) || Double.isNaN(d16) || Double.isNaN(d10)) {
            throw new IllegalArgumentException("Parameters cannot be NaN");
        }
        if (d14 < 0.0d || d14 > 1.0d) {
            throw new IllegalArgumentException("Parameter d must be in the range [0..1], was " + d14);
        }
        if (d14 == 0.0d && (d11 == 0.0d || d10 == 0.0d)) {
            throw new IllegalArgumentException("Parameter a or g is zero, the transfer function is constant");
        }
        if (d14 >= 1.0d && d13 == 0.0d) {
            throw new IllegalArgumentException("Parameter c is zero, the transfer function is constant");
        }
        if ((d11 == 0.0d || d10 == 0.0d) && d13 == 0.0d) {
            throw new IllegalArgumentException("Parameter a or g is zero, and c is zero, the transfer function is constant");
        }
        if (d13 < 0.0d) {
            throw new IllegalArgumentException("The transfer function must be increasing");
        }
        if (d11 < 0.0d || d10 < 0.0d) {
            throw new IllegalArgumentException("The transfer function must be positive or increasing");
        }
    }
}
