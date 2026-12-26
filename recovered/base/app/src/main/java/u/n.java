package u;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f33131a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d1.o0 f33132b;

    public n(float f10, d1.o0 o0Var) {
        this.f33131a = f10;
        this.f33132b = o0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return m2.e.a(this.f33131a, nVar.f33131a) && this.f33132b.equals(nVar.f33132b);
    }

    public final int hashCode() {
        return this.f33132b.hashCode() + (Float.hashCode(this.f33131a) * 31);
    }

    public final String toString() {
        return "BorderStroke(width=" + ((Object) m2.e.b(this.f33131a)) + ", brush=" + this.f33132b + ')';
    }
}
