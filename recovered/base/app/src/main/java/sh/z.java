package sh;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class z implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f32308a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v f32309b;

    public z(int i4, v vVar) {
        this.f32308a = i4;
        this.f32309b = vVar;
    }

    @Override // sh.v
    public final void a(ni.a aVar) {
        this.f32309b.a(aVar);
    }

    @Override // sh.v
    public final boolean b() {
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return this.f32308a == zVar.f32308a && this.f32309b.equals(zVar.f32309b);
    }

    public final int hashCode() {
        return cf.v.y(cf.v.Q(cf.v.P(0, this.f32308a), this.f32309b), 2);
    }
}
