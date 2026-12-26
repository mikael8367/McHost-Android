package f6;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g1.b f21625a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p6.e f21626b;

    public f(g1.b bVar, p6.e eVar) {
        this.f21625a = bVar;
        this.f21626b = eVar;
    }

    @Override // f6.i
    public final g1.b a() {
        return this.f21625a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return kotlin.jvm.internal.m.a(this.f21625a, fVar.f21625a) && kotlin.jvm.internal.m.a(this.f21626b, fVar.f21626b);
    }

    public final int hashCode() {
        g1.b bVar = this.f21625a;
        return this.f21626b.hashCode() + ((bVar == null ? 0 : bVar.hashCode()) * 31);
    }

    public final String toString() {
        return "Error(painter=" + this.f21625a + ", result=" + this.f21626b + ')';
    }
}
