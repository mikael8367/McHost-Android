package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class rh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4783a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f4784b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f4785c;

    public rh(long j, String str, String str2) {
        this.f4783a = str;
        this.f4784b = j;
        this.f4785c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rh)) {
            return false;
        }
        rh rhVar = (rh) obj;
        return kotlin.jvm.internal.m.a(this.f4783a, rhVar.f4783a) && this.f4784b == rhVar.f4784b && kotlin.jvm.internal.m.a(this.f4785c, rhVar.f4785c);
    }

    public final int hashCode() {
        return this.f4785c.hashCode() + s.f0.g(this.f4783a.hashCode() * 31, this.f4784b, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Entry(path=");
        sb2.append(this.f4783a);
        sb2.append(", bytes=");
        sb2.append(this.f4784b);
        sb2.append(", sha256=");
        return l.c.m(sb2, this.f4785c, ')');
    }
}
