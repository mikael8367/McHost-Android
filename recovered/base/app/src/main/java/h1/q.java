package h1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q extends c0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f23039c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f23040d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f23041e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f23042f;

    public q(float f10, float f11, float f12, float f13) {
        super(2);
        this.f23039c = f10;
        this.f23040d = f11;
        this.f23041e = f12;
        this.f23042f = f13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return Float.compare(this.f23039c, qVar.f23039c) == 0 && Float.compare(this.f23040d, qVar.f23040d) == 0 && Float.compare(this.f23041e, qVar.f23041e) == 0 && Float.compare(this.f23042f, qVar.f23042f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f23042f) + s.f0.d(this.f23041e, s.f0.d(this.f23040d, Float.hashCode(this.f23039c) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ReflectiveCurveTo(x1=");
        sb2.append(this.f23039c);
        sb2.append(", y1=");
        sb2.append(this.f23040d);
        sb2.append(", x2=");
        sb2.append(this.f23041e);
        sb2.append(", y2=");
        return l.c.k(sb2, this.f23042f, ')');
    }
}
