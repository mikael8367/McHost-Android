package h1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class x extends c0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f23063c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f23064d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f23065e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f23066f;

    public x(float f10, float f11, float f12, float f13) {
        super(1);
        this.f23063c = f10;
        this.f23064d = f11;
        this.f23065e = f12;
        this.f23066f = f13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return Float.compare(this.f23063c, xVar.f23063c) == 0 && Float.compare(this.f23064d, xVar.f23064d) == 0 && Float.compare(this.f23065e, xVar.f23065e) == 0 && Float.compare(this.f23066f, xVar.f23066f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f23066f) + s.f0.d(this.f23065e, s.f0.d(this.f23064d, Float.hashCode(this.f23063c) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RelativeQuadTo(dx1=");
        sb2.append(this.f23063c);
        sb2.append(", dy1=");
        sb2.append(this.f23064d);
        sb2.append(", dx2=");
        sb2.append(this.f23065e);
        sb2.append(", dy2=");
        return l.c.k(sb2, this.f23066f, ')');
    }
}
