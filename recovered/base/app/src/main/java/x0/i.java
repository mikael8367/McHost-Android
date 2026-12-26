package x0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f35296a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o f35297b;

    public i(o oVar, o oVar2) {
        this.f35296a = oVar;
        this.f35297b = oVar2;
    }

    @Override // x0.o
    public final Object b(Object obj, kg.e eVar) {
        return this.f35297b.b(this.f35296a.b(obj, eVar), eVar);
    }

    @Override // x0.o
    public final boolean d(kg.c cVar) {
        return this.f35296a.d(cVar) && this.f35297b.d(cVar);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return kotlin.jvm.internal.m.a(this.f35296a, iVar.f35296a) && kotlin.jvm.internal.m.a(this.f35297b, iVar.f35297b);
    }

    public final int hashCode() {
        return (this.f35297b.hashCode() * 31) + this.f35296a.hashCode();
    }

    public final String toString() {
        return l.c.m(new StringBuilder("["), (String) b("", h.f35295a), ']');
    }
}
