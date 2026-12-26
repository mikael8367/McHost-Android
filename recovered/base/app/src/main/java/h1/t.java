package h1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t extends c0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f23052c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f23053d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f23054e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f23055f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f23056g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f23057h;

    public t(float f10, float f11, float f12, float f13, float f14, float f15) {
        super(2);
        this.f23052c = f10;
        this.f23053d = f11;
        this.f23054e = f12;
        this.f23055f = f13;
        this.f23056g = f14;
        this.f23057h = f15;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return Float.compare(this.f23052c, tVar.f23052c) == 0 && Float.compare(this.f23053d, tVar.f23053d) == 0 && Float.compare(this.f23054e, tVar.f23054e) == 0 && Float.compare(this.f23055f, tVar.f23055f) == 0 && Float.compare(this.f23056g, tVar.f23056g) == 0 && Float.compare(this.f23057h, tVar.f23057h) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f23057h) + s.f0.d(this.f23056g, s.f0.d(this.f23055f, s.f0.d(this.f23054e, s.f0.d(this.f23053d, Float.hashCode(this.f23052c) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RelativeCurveTo(dx1=");
        sb2.append(this.f23052c);
        sb2.append(", dy1=");
        sb2.append(this.f23053d);
        sb2.append(", dx2=");
        sb2.append(this.f23054e);
        sb2.append(", dy2=");
        sb2.append(this.f23055f);
        sb2.append(", dx3=");
        sb2.append(this.f23056g);
        sb2.append(", dy3=");
        return l.c.k(sb2, this.f23057h, ')');
    }
}
