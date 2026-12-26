package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f24075a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f24076b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f24077c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f24078d;

    public e2(float f10, float f11, float f12, float f13) {
        this.f24075a = f10;
        this.f24076b = f11;
        this.f24077c = f12;
        this.f24078d = f13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof e2)) {
            return false;
        }
        e2 e2Var = (e2) obj;
        if (m2.e.a(this.f24075a, e2Var.f24075a) && m2.e.a(this.f24076b, e2Var.f24076b) && m2.e.a(this.f24077c, e2Var.f24077c)) {
            return m2.e.a(this.f24078d, e2Var.f24078d);
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f24078d) + s.f0.d(this.f24077c, s.f0.d(this.f24076b, Float.hashCode(this.f24075a) * 31, 31), 31);
    }
}
