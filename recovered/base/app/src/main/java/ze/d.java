package ze;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f37282a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f37283b;

    public d(String str, String str2) {
        this.f37282a = str;
        this.f37283b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return kotlin.jvm.internal.m.a(this.f37282a, dVar.f37282a) && kotlin.jvm.internal.m.a(this.f37283b, dVar.f37283b);
    }

    public final int hashCode() {
        return this.f37283b.hashCode() + (this.f37282a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DiagnosticAdvice(explanation=");
        sb2.append(this.f37282a);
        sb2.append(", nextStep=");
        return l.c.m(sb2, this.f37283b, ')');
    }
}
