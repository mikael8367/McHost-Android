package x;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class y implements h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h1 f35269a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h1 f35270b;

    public y(h1 h1Var, h1 h1Var2) {
        this.f35269a = h1Var;
        this.f35270b = h1Var2;
    }

    @Override // x.h1
    public final int a(m2.b bVar, m2.l lVar) {
        int iA = this.f35269a.a(bVar, lVar) - this.f35270b.a(bVar, lVar);
        if (iA < 0) {
            return 0;
        }
        return iA;
    }

    @Override // x.h1
    public final int b(m2.b bVar, m2.l lVar) {
        int iB = this.f35269a.b(bVar, lVar) - this.f35270b.b(bVar, lVar);
        if (iB < 0) {
            return 0;
        }
        return iB;
    }

    @Override // x.h1
    public final int c(m2.b bVar) {
        int iC = this.f35269a.c(bVar) - this.f35270b.c(bVar);
        if (iC < 0) {
            return 0;
        }
        return iC;
    }

    @Override // x.h1
    public final int d(m2.b bVar) {
        int iD = this.f35269a.d(bVar) - this.f35270b.d(bVar);
        if (iD < 0) {
            return 0;
        }
        return iD;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return kotlin.jvm.internal.m.a(yVar.f35269a, this.f35269a) && kotlin.jvm.internal.m.a(yVar.f35270b, this.f35270b);
    }

    public final int hashCode() {
        return this.f35270b.hashCode() + (this.f35269a.hashCode() * 31);
    }

    public final String toString() {
        return "(" + this.f35269a + " - " + this.f35270b + ')';
    }
}
