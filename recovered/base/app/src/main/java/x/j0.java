package x;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j0 implements t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h1 f35204a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m2.b f35205b;

    public j0(h1 h1Var, m2.b bVar) {
        this.f35204a = h1Var;
        this.f35205b = bVar;
    }

    @Override // x.t0
    public final float a() {
        h1 h1Var = this.f35204a;
        m2.b bVar = this.f35205b;
        return bVar.N(h1Var.c(bVar));
    }

    @Override // x.t0
    public final float b(m2.l lVar) {
        h1 h1Var = this.f35204a;
        m2.b bVar = this.f35205b;
        return bVar.N(h1Var.a(bVar, lVar));
    }

    @Override // x.t0
    public final float c(m2.l lVar) {
        h1 h1Var = this.f35204a;
        m2.b bVar = this.f35205b;
        return bVar.N(h1Var.b(bVar, lVar));
    }

    @Override // x.t0
    public final float d() {
        h1 h1Var = this.f35204a;
        m2.b bVar = this.f35205b;
        return bVar.N(h1Var.d(bVar));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j0)) {
            return false;
        }
        j0 j0Var = (j0) obj;
        return kotlin.jvm.internal.m.a(this.f35204a, j0Var.f35204a) && kotlin.jvm.internal.m.a(this.f35205b, j0Var.f35205b);
    }

    public final int hashCode() {
        return this.f35205b.hashCode() + (this.f35204a.hashCode() * 31);
    }

    public final String toString() {
        return "InsetsPaddingValues(insets=" + this.f35204a + ", density=" + this.f35205b + ')';
    }
}
