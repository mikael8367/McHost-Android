package sh;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class x implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f32301a;

    public x(int i4) {
        this.f32301a = i4;
    }

    @Override // sh.v
    public final void a(ni.a aVar) {
        aVar.f31652l = this.f32301a;
    }

    @Override // sh.v
    public final boolean b() {
        return false;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof x) {
            return this.f32301a == ((x) obj).f32301a;
        }
        return false;
    }

    public final int hashCode() {
        return cf.v.y(cf.v.P(cf.v.P(0, 0), this.f32301a), 2);
    }

    public final String toString() {
        return String.format("channel(%d)", Integer.valueOf(this.f32301a));
    }
}
