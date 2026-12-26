package e1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f20509a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f20510b;

    public r(float f10, float f11) {
        this.f20509a = f10;
        this.f20510b = f11;
    }

    public final float[] a() {
        float f10 = this.f20509a;
        float f11 = this.f20510b;
        return new float[]{f10 / f11, 1.0f, ((1.0f - f10) - f11) / f11};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return Float.compare(this.f20509a, rVar.f20509a) == 0 && Float.compare(this.f20510b, rVar.f20510b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f20510b) + (Float.hashCode(this.f20509a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("WhitePoint(x=");
        sb2.append(this.f20509a);
        sb2.append(", y=");
        return l.c.k(sb2, this.f20510b, ')');
    }
}
