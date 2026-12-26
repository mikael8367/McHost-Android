package h1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class y extends c0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f23067c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f23068d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f23069e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f23070f;

    public y(float f10, float f11, float f12, float f13) {
        super(2);
        this.f23067c = f10;
        this.f23068d = f11;
        this.f23069e = f12;
        this.f23070f = f13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return Float.compare(this.f23067c, yVar.f23067c) == 0 && Float.compare(this.f23068d, yVar.f23068d) == 0 && Float.compare(this.f23069e, yVar.f23069e) == 0 && Float.compare(this.f23070f, yVar.f23070f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f23070f) + s.f0.d(this.f23069e, s.f0.d(this.f23068d, Float.hashCode(this.f23067c) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RelativeReflectiveCurveTo(dx1=");
        sb2.append(this.f23067c);
        sb2.append(", dy1=");
        sb2.append(this.f23068d);
        sb2.append(", dx2=");
        sb2.append(this.f23069e);
        sb2.append(", dy2=");
        return l.c.k(sb2, this.f23070f, ')');
    }
}
