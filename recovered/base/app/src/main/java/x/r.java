package x;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m2.b f35246a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f35247b;

    public r(q1.z0 z0Var, long j) {
        this.f35246a = z0Var;
        this.f35247b = j;
    }

    public final float a() {
        long j = this.f35247b;
        if (!m2.a.d(j)) {
            return Float.POSITIVE_INFINITY;
        }
        return this.f35246a.N(m2.a.h(j));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return kotlin.jvm.internal.m.a(this.f35246a, rVar.f35246a) && m2.a.b(this.f35247b, rVar.f35247b);
    }

    public final int hashCode() {
        return Long.hashCode(this.f35247b) + (this.f35246a.hashCode() * 31);
    }

    public final String toString() {
        return "BoxWithConstraintsScopeImpl(density=" + this.f35246a + ", constraints=" + ((Object) m2.a.k(this.f35247b)) + ')';
    }
}
