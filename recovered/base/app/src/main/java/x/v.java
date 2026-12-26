package x;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v extends f9.f {
    public final x0.c E;

    public v(x0.e eVar) {
        super(15);
        this.E = eVar;
    }

    @Override // f9.f
    public final int d(int i4, m2.l lVar) {
        return this.E.a(0, i4, lVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof v) && kotlin.jvm.internal.m.a(this.E, ((v) obj).E);
    }

    public final int hashCode() {
        return this.E.hashCode();
    }

    @Override // f9.f
    public final String toString() {
        return "HorizontalCrossAxisAlignment(horizontal=" + this.E + ')';
    }
}
