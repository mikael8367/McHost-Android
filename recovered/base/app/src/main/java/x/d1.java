package x;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d1 implements h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h1 f35143a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h1 f35144b;

    public d1(h1 h1Var, h1 h1Var2) {
        this.f35143a = h1Var;
        this.f35144b = h1Var2;
    }

    @Override // x.h1
    public final int a(m2.b bVar, m2.l lVar) {
        return Math.max(this.f35143a.a(bVar, lVar), this.f35144b.a(bVar, lVar));
    }

    @Override // x.h1
    public final int b(m2.b bVar, m2.l lVar) {
        return Math.max(this.f35143a.b(bVar, lVar), this.f35144b.b(bVar, lVar));
    }

    @Override // x.h1
    public final int c(m2.b bVar) {
        return Math.max(this.f35143a.c(bVar), this.f35144b.c(bVar));
    }

    @Override // x.h1
    public final int d(m2.b bVar) {
        return Math.max(this.f35143a.d(bVar), this.f35144b.d(bVar));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d1)) {
            return false;
        }
        d1 d1Var = (d1) obj;
        return kotlin.jvm.internal.m.a(d1Var.f35143a, this.f35143a) && kotlin.jvm.internal.m.a(d1Var.f35144b, this.f35144b);
    }

    public final int hashCode() {
        return (this.f35144b.hashCode() * 31) + this.f35143a.hashCode();
    }

    public final String toString() {
        return "(" + this.f35143a + " ∪ " + this.f35144b + ')';
    }
}
