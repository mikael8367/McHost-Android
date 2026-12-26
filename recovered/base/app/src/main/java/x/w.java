package x;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class w extends f9.f {
    public final x0.f E;

    public w(x0.f fVar) {
        super(15);
        this.E = fVar;
    }

    @Override // f9.f
    public final int d(int i4, m2.l lVar) {
        return this.E.a(0, i4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof w) && this.E.equals(((w) obj).E);
    }

    public final int hashCode() {
        return Float.hashCode(this.E.f35292a);
    }

    @Override // f9.f
    public final String toString() {
        return "VerticalCrossAxisAlignment(vertical=" + this.E + ')';
    }
}
