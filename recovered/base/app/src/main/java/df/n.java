package df;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f20050a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f20051b;

    public n(int i4, String protocol) {
        kotlin.jvm.internal.m.f(protocol, "protocol");
        this.f20050a = i4;
        this.f20051b = protocol;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return this.f20050a == nVar.f20050a && kotlin.jvm.internal.m.a(this.f20051b, nVar.f20051b);
    }

    public final int hashCode() {
        return this.f20051b.hashCode() + (Integer.hashCode(this.f20050a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PortRequest(port=");
        sb2.append(this.f20050a);
        sb2.append(", protocol=");
        return l.c.m(sb2, this.f20051b, ')');
    }
}
