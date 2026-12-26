package af;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f727a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f728b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f729c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f730d;

    public /* synthetic */ o2() {
        this(0.0d, 0.0d, 6.0f, false);
    }

    public static o2 a(o2 o2Var, double d10, double d11, float f10, boolean z2, int i4) {
        if ((i4 & 1) != 0) {
            d10 = o2Var.f727a;
        }
        double d12 = d10;
        if ((i4 & 2) != 0) {
            d11 = o2Var.f728b;
        }
        double d13 = d11;
        if ((i4 & 4) != 0) {
            f10 = o2Var.f729c;
        }
        float f11 = f10;
        if ((i4 & 8) != 0) {
            z2 = o2Var.f730d;
        }
        o2Var.getClass();
        return new o2(d12, d13, f11, z2);
    }

    public final double b() {
        return this.f727a;
    }

    public final double c() {
        return this.f728b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o2)) {
            return false;
        }
        o2 o2Var = (o2) obj;
        return Double.compare(this.f727a, o2Var.f727a) == 0 && Double.compare(this.f728b, o2Var.f728b) == 0 && Float.compare(this.f729c, o2Var.f729c) == 0 && this.f730d == o2Var.f730d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f730d) + s.f0.d(this.f729c, (Double.hashCode(this.f728b) + (Double.hashCode(this.f727a) * 31)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("MapCamera(x=");
        sb2.append(this.f727a);
        sb2.append(", z=");
        sb2.append(this.f728b);
        sb2.append(", zoom=");
        sb2.append(this.f729c);
        sb2.append(", biomes=");
        return l.c.o(sb2, this.f730d, ')');
    }

    public o2(double d10, double d11, float f10, boolean z2) {
        this.f727a = d10;
        this.f728b = d11;
        this.f729c = f10;
        this.f730d = z2;
    }
}
