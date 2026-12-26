package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class y4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f24765a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f24766b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f24767c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f24768d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f24769e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f24770f;

    public y4(float f10, float f11, float f12, float f13, float f14, float f15) {
        this.f24765a = f10;
        this.f24766b = f11;
        this.f24767c = f12;
        this.f24768d = f13;
        this.f24769e = f14;
        this.f24770f = f15;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof y4)) {
            return false;
        }
        y4 y4Var = (y4) obj;
        return m2.e.a(this.f24765a, y4Var.f24765a) && m2.e.a(this.f24766b, y4Var.f24766b) && m2.e.a(this.f24767c, y4Var.f24767c) && m2.e.a(this.f24768d, y4Var.f24768d) && m2.e.a(this.f24770f, y4Var.f24770f);
    }

    public final int hashCode() {
        return Float.hashCode(this.f24770f) + s.f0.d(this.f24768d, s.f0.d(this.f24767c, s.f0.d(this.f24766b, Float.hashCode(this.f24765a) * 31, 31), 31), 31);
    }
}
