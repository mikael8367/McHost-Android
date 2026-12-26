package sh;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class c0 implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f32227a;

    public c0(int i4) {
        this.f32227a = i4;
    }

    @Override // sh.v
    public final void a(ni.a aVar) {
        aVar.f31654n.b(aVar.f31655o);
        aVar.f31655o = this.f32227a;
    }

    @Override // sh.v
    public final boolean b() {
        return false;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c0) {
            return this.f32227a == ((c0) obj).f32227a;
        }
        return false;
    }

    public final int hashCode() {
        return cf.v.y(cf.v.P(cf.v.P(0, 5), this.f32227a), 2);
    }

    public final String toString() {
        return String.format("pushMode(%d)", Integer.valueOf(this.f32227a));
    }
}
