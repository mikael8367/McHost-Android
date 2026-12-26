package h1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r extends c0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f23043c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f23044d;

    public r(float f10, float f11) {
        super(1);
        this.f23043c = f10;
        this.f23044d = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return Float.compare(this.f23043c, rVar.f23043c) == 0 && Float.compare(this.f23044d, rVar.f23044d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f23044d) + (Float.hashCode(this.f23043c) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ReflectiveQuadTo(x=");
        sb2.append(this.f23043c);
        sb2.append(", y=");
        return l.c.k(sb2, this.f23044d, ')');
    }
}
