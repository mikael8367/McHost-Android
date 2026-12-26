package f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f21439a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r f21440b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f21441c;

    public s(r rVar, r rVar2, boolean z2) {
        this.f21439a = rVar;
        this.f21440b = rVar2;
        this.f21441c = z2;
    }

    public static s a(s sVar, r rVar, r rVar2, boolean z2, int i4) {
        if ((i4 & 1) != 0) {
            rVar = sVar.f21439a;
        }
        if ((i4 & 2) != 0) {
            rVar2 = sVar.f21440b;
        }
        if ((i4 & 4) != 0) {
            z2 = sVar.f21441c;
        }
        sVar.getClass();
        return new s(rVar, rVar2, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return kotlin.jvm.internal.m.a(this.f21439a, sVar.f21439a) && kotlin.jvm.internal.m.a(this.f21440b, sVar.f21440b) && this.f21441c == sVar.f21441c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f21441c) + ((this.f21440b.hashCode() + (this.f21439a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Selection(start=");
        sb2.append(this.f21439a);
        sb2.append(", end=");
        sb2.append(this.f21440b);
        sb2.append(", handlesCrossed=");
        return l.c.o(sb2, this.f21441c, ')');
    }
}
