package sh;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class a0 implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f32211a;

    public a0(int i4) {
        this.f32211a = i4;
    }

    @Override // sh.v
    public final void a(ni.a aVar) {
        aVar.f31655o = this.f32211a;
    }

    @Override // sh.v
    public final boolean b() {
        return false;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a0) {
            return this.f32211a == ((a0) obj).f32211a;
        }
        return false;
    }

    public final int hashCode() {
        return cf.v.y(cf.v.P(cf.v.P(0, 2), this.f32211a), 2);
    }

    public final String toString() {
        return String.format("mode(%d)", Integer.valueOf(this.f32211a));
    }
}
