package f6;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g1.b f21627a;

    public g(g1.b bVar) {
        this.f21627a = bVar;
    }

    @Override // f6.i
    public final g1.b a() {
        return this.f21627a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g) && kotlin.jvm.internal.m.a(this.f21627a, ((g) obj).f21627a);
    }

    public final int hashCode() {
        g1.b bVar = this.f21627a;
        if (bVar == null) {
            return 0;
        }
        return bVar.hashCode();
    }

    public final String toString() {
        return "Loading(painter=" + this.f21627a + ')';
    }
}
