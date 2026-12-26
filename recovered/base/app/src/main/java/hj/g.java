package hj;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class g extends d {
    public final String j;

    public g(i iVar, boolean z2, String str, bj.a aVar, bj.a aVar2, xi.b bVar) {
        super(iVar, aVar, aVar2);
        if (str == null) {
            throw new NullPointerException("value in a Node is required.");
        }
        this.j = str;
        if (bVar == null) {
            throw new NullPointerException("Scalar style must be provided.");
        }
        this.f23485i = z2;
    }

    @Override // hj.d
    public final e a() {
        return e.f23486a;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("<");
        sb2.append(g.class.getName());
        sb2.append(" (tag=");
        sb2.append(this.f23477a);
        sb2.append(", value=");
        return l.c.n(sb2, this.j, ")>");
    }
}
