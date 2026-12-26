package df;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f20099a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f20100b;

    public p(g gVar, String str) {
        this.f20099a = gVar;
        this.f20100b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return kotlin.jvm.internal.m.a(this.f20099a, pVar.f20099a) && kotlin.jvm.internal.m.a(this.f20100b, pVar.f20100b);
    }

    public final int hashCode() {
        return this.f20100b.hashCode() + (this.f20099a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Router(endpoint=");
        sb2.append(this.f20099a);
        sb2.append(", publicIp=");
        return l.c.m(sb2, this.f20100b, ')');
    }
}
