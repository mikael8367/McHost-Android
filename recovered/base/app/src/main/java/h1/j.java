package h1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j extends c0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f23009c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f23010d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f23011e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f23012f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f23013g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f23014h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f23015i;

    public j(float f10, float f11, float f12, boolean z2, boolean z8, float f13, float f14) {
        super(3);
        this.f23009c = f10;
        this.f23010d = f11;
        this.f23011e = f12;
        this.f23012f = z2;
        this.f23013g = z8;
        this.f23014h = f13;
        this.f23015i = f14;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Float.compare(this.f23009c, jVar.f23009c) == 0 && Float.compare(this.f23010d, jVar.f23010d) == 0 && Float.compare(this.f23011e, jVar.f23011e) == 0 && this.f23012f == jVar.f23012f && this.f23013g == jVar.f23013g && Float.compare(this.f23014h, jVar.f23014h) == 0 && Float.compare(this.f23015i, jVar.f23015i) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f23015i) + s.f0.d(this.f23014h, s.f0.f(s.f0.f(s.f0.d(this.f23011e, s.f0.d(this.f23010d, Float.hashCode(this.f23009c) * 31, 31), 31), 31, this.f23012f), 31, this.f23013g), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ArcTo(horizontalEllipseRadius=");
        sb2.append(this.f23009c);
        sb2.append(", verticalEllipseRadius=");
        sb2.append(this.f23010d);
        sb2.append(", theta=");
        sb2.append(this.f23011e);
        sb2.append(", isMoreThanHalf=");
        sb2.append(this.f23012f);
        sb2.append(", isPositiveArc=");
        sb2.append(this.f23013g);
        sb2.append(", arcStartX=");
        sb2.append(this.f23014h);
        sb2.append(", arcStartY=");
        return l.c.k(sb2, this.f23015i, ')');
    }
}
