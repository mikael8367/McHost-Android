package h1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s extends c0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f23045c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f23046d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f23047e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f23048f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f23049g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f23050h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f23051i;

    public s(float f10, float f11, float f12, boolean z2, boolean z8, float f13, float f14) {
        super(3);
        this.f23045c = f10;
        this.f23046d = f11;
        this.f23047e = f12;
        this.f23048f = z2;
        this.f23049g = z8;
        this.f23050h = f13;
        this.f23051i = f14;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return Float.compare(this.f23045c, sVar.f23045c) == 0 && Float.compare(this.f23046d, sVar.f23046d) == 0 && Float.compare(this.f23047e, sVar.f23047e) == 0 && this.f23048f == sVar.f23048f && this.f23049g == sVar.f23049g && Float.compare(this.f23050h, sVar.f23050h) == 0 && Float.compare(this.f23051i, sVar.f23051i) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f23051i) + s.f0.d(this.f23050h, s.f0.f(s.f0.f(s.f0.d(this.f23047e, s.f0.d(this.f23046d, Float.hashCode(this.f23045c) * 31, 31), 31), 31, this.f23048f), 31, this.f23049g), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RelativeArcTo(horizontalEllipseRadius=");
        sb2.append(this.f23045c);
        sb2.append(", verticalEllipseRadius=");
        sb2.append(this.f23046d);
        sb2.append(", theta=");
        sb2.append(this.f23047e);
        sb2.append(", isMoreThanHalf=");
        sb2.append(this.f23048f);
        sb2.append(", isPositiveArc=");
        sb2.append(this.f23049g);
        sb2.append(", arcStartDx=");
        sb2.append(this.f23050h);
        sb2.append(", arcStartDy=");
        return l.c.k(sb2, this.f23051i, ')');
    }
}
