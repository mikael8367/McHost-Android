package sh;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class d0 implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f32232a;

    public d0(int i4) {
        this.f32232a = i4;
    }

    @Override // sh.v
    public final void a(ni.a aVar) {
        aVar.f31653m = this.f32232a;
    }

    @Override // sh.v
    public final boolean b() {
        return false;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof d0) {
            return this.f32232a == ((d0) obj).f32232a;
        }
        return false;
    }

    public final int hashCode() {
        return cf.v.y(cf.v.P(cf.v.P(0, 7), this.f32232a), 2);
    }

    public final String toString() {
        return String.format("type(%d)", Integer.valueOf(this.f32232a));
    }
}
