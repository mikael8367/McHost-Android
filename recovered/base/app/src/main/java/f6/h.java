package f6;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g1.b f21628a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p6.o f21629b;

    public h(g1.b bVar, p6.o oVar) {
        this.f21628a = bVar;
        this.f21629b = oVar;
    }

    @Override // f6.i
    public final g1.b a() {
        return this.f21628a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return kotlin.jvm.internal.m.a(this.f21628a, hVar.f21628a) && kotlin.jvm.internal.m.a(this.f21629b, hVar.f21629b);
    }

    public final int hashCode() {
        return this.f21629b.hashCode() + (this.f21628a.hashCode() * 31);
    }

    public final String toString() {
        return "Success(painter=" + this.f21628a + ", result=" + this.f21629b + ')';
    }
}
