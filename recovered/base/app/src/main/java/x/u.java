package x;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u implements r1.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kg.c f35250a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public h1 f35251b;

    public u(kg.c cVar) {
        this.f35250a = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof u) {
            return kotlin.jvm.internal.m.a(((u) obj).f35250a, this.f35250a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f35250a.hashCode();
    }

    @Override // r1.c
    public final void l(r1.g gVar) {
        h1 h1Var = (h1) gVar.d(l1.f35219a);
        if (kotlin.jvm.internal.m.a(h1Var, this.f35251b)) {
            return;
        }
        this.f35251b = h1Var;
        this.f35250a.invoke(h1Var);
    }
}
