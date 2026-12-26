package df;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19940a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final bi.c f19941b;

    public j0(String text, bi.c cVar) {
        kotlin.jvm.internal.m.f(text, "text");
        this.f19940a = text;
        this.f19941b = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j0)) {
            return false;
        }
        j0 j0Var = (j0) obj;
        return kotlin.jvm.internal.m.a(this.f19940a, j0Var.f19940a) && kotlin.jvm.internal.m.a(this.f19941b, j0Var.f19941b);
    }

    public final int hashCode() {
        int iHashCode = this.f19940a.hashCode() * 31;
        bi.c cVar = this.f19941b;
        return iHashCode + (cVar == null ? 0 : cVar.hashCode());
    }

    public final String toString() {
        return "NativeRunCommand(text=" + this.f19940a + ", target=" + this.f19941b + ')';
    }
}
