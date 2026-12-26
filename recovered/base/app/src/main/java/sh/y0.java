package sh;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class y0 extends z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f32305a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f32306b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f32307c;

    public y0(int i4, int i10, boolean z2) {
        this.f32305a = i4;
        this.f32306b = i10;
        this.f32307c = z2;
    }

    @Override // sh.z0
    public final boolean c(ni.k kVar, rh.q qVar) {
        return true;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof y0)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        y0 y0Var = (y0) obj;
        return this.f32305a == y0Var.f32305a && this.f32306b == y0Var.f32306b && this.f32307c == y0Var.f32307c;
    }

    public final int hashCode() {
        return cf.v.y(cf.v.P(cf.v.P(cf.v.P(0, this.f32305a), this.f32306b), this.f32307c ? 1 : 0), 3);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("{");
        sb2.append(this.f32305a);
        sb2.append(":");
        return l.c.f(this.f32306b, "}?", sb2);
    }
}
