package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5396b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f5397c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f5398d;

    public z(long j, String url, String str, String str2) {
        kotlin.jvm.internal.m.f(url, "url");
        this.f5395a = url;
        this.f5396b = str;
        this.f5397c = j;
        this.f5398d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return kotlin.jvm.internal.m.a(this.f5395a, zVar.f5395a) && kotlin.jvm.internal.m.a(this.f5396b, zVar.f5396b) && this.f5397c == zVar.f5397c && kotlin.jvm.internal.m.a(this.f5398d, zVar.f5398d);
    }

    public final int hashCode() {
        return this.f5398d.hashCode() + s.f0.g(com.google.android.recaptcha.internal.a.d(this.f5395a.hashCode() * 31, 31, this.f5396b), this.f5397c, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CatalogFile(url=");
        sb2.append(this.f5395a);
        sb2.append(", name=");
        sb2.append(this.f5396b);
        sb2.append(", bytes=");
        sb2.append(this.f5397c);
        sb2.append(", sha512=");
        return l.c.m(sb2, this.f5398d, ')');
    }
}
