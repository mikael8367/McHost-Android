package s;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f31684a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f31685b;

    public a(float f10, float f11) {
        this.f31684a = f10;
        this.f31685b = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Float.compare(this.f31684a, aVar.f31684a) == 0 && Float.compare(this.f31685b, aVar.f31685b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f31685b) + (Float.hashCode(this.f31684a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FlingResult(distanceCoefficient=");
        sb2.append(this.f31684a);
        sb2.append(", velocityCoefficient=");
        return l.c.k(sb2, this.f31685b, ')');
    }
}
