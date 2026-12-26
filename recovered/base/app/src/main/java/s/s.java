package s;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x0.g f31757a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kotlin.jvm.internal.n f31758b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final t.w f31759c;

    /* JADX WARN: Multi-variable type inference failed */
    public s(x0.g gVar, kg.c cVar, t.w wVar) {
        this.f31757a = gVar;
        this.f31758b = (kotlin.jvm.internal.n) cVar;
        this.f31759c = wVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return this.f31757a.equals(sVar.f31757a) && this.f31758b.equals(sVar.f31758b) && kotlin.jvm.internal.m.a(this.f31759c, sVar.f31759c);
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + ((this.f31759c.hashCode() + ((this.f31758b.hashCode() + (this.f31757a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ChangeSize(alignment=" + this.f31757a + ", size=" + this.f31758b + ", animationSpec=" + this.f31759c + ", clip=true)";
    }
}
