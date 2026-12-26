package c0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f2923a;

    public b(float f10) {
        this.f2923a = f10;
    }

    @Override // c0.a
    public final float a(long j, m2.b bVar) {
        return bVar.W(this.f2923a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && m2.e.a(this.f2923a, ((b) obj).f2923a);
    }

    public final int hashCode() {
        return Float.hashCode(this.f2923a);
    }

    public final String toString() {
        return "CornerSize(size = " + this.f2923a + ".dp)";
    }
}
