package g2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a2.g f21824a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o f21825b;

    public b0(a2.g gVar, o oVar) {
        this.f21824a = gVar;
        this.f21825b = oVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        return kotlin.jvm.internal.m.a(this.f21824a, b0Var.f21824a) && kotlin.jvm.internal.m.a(this.f21825b, b0Var.f21825b);
    }

    public final int hashCode() {
        return this.f21825b.hashCode() + (this.f21824a.hashCode() * 31);
    }

    public final String toString() {
        return "TransformedText(text=" + ((Object) this.f21824a) + ", offsetMapping=" + this.f21825b + ')';
    }
}
