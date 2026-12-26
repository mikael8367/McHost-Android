package sh;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class x0 extends z0 implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f32302a;

    public x0(int i4) {
        this.f32302a = i4;
    }

    @Override // sh.z0
    public final boolean c(ni.k kVar, rh.q qVar) {
        return kVar.j(this.f32302a);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f32302a - ((x0) obj).f32302a;
    }

    @Override // sh.z0
    public final z0 d(ni.k kVar, rh.q qVar) {
        if (kVar.j(this.f32302a)) {
            return u0.f32297a;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof x0) {
            return this == obj || this.f32302a == ((x0) obj).f32302a;
        }
        return false;
    }

    public final int hashCode() {
        return 31 + this.f32302a;
    }

    public final String toString() {
        return l.c.f(this.f32302a, ">=prec}?", new StringBuilder("{"));
    }
}
