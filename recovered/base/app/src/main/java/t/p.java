package t;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double f32435a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double f32436b;

    public p(double d10, double d11) {
        this.f32435a = d10;
        this.f32436b = d11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return Double.compare(this.f32435a, pVar.f32435a) == 0 && Double.compare(this.f32436b, pVar.f32436b) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.f32436b) + (Double.hashCode(this.f32435a) * 31);
    }

    public final String toString() {
        return "ComplexDouble(_real=" + this.f32435a + ", _imaginary=" + this.f32436b + ')';
    }
}
