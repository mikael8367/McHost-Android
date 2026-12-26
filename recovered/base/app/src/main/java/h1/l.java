package h1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l extends c0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f23018c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f23019d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f23020e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f23021f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f23022g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f23023h;

    public l(float f10, float f11, float f12, float f13, float f14, float f15) {
        super(2);
        this.f23018c = f10;
        this.f23019d = f11;
        this.f23020e = f12;
        this.f23021f = f13;
        this.f23022g = f14;
        this.f23023h = f15;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return Float.compare(this.f23018c, lVar.f23018c) == 0 && Float.compare(this.f23019d, lVar.f23019d) == 0 && Float.compare(this.f23020e, lVar.f23020e) == 0 && Float.compare(this.f23021f, lVar.f23021f) == 0 && Float.compare(this.f23022g, lVar.f23022g) == 0 && Float.compare(this.f23023h, lVar.f23023h) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f23023h) + s.f0.d(this.f23022g, s.f0.d(this.f23021f, s.f0.d(this.f23020e, s.f0.d(this.f23019d, Float.hashCode(this.f23018c) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CurveTo(x1=");
        sb2.append(this.f23018c);
        sb2.append(", y1=");
        sb2.append(this.f23019d);
        sb2.append(", x2=");
        sb2.append(this.f23020e);
        sb2.append(", y2=");
        sb2.append(this.f23021f);
        sb2.append(", x3=");
        sb2.append(this.f23022g);
        sb2.append(", y3=");
        return l.c.k(sb2, this.f23023h, ')');
    }
}
