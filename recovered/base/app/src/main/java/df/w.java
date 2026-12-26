package df;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f20244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f20245b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f20246c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f20247d;

    public w(String str, String str2, String str3, String str4) {
        this.f20244a = str;
        this.f20245b = str2;
        this.f20246c = str3;
        this.f20247d = str4;
    }

    public final String a() {
        StringBuilder sb2 = new StringBuilder("net/java/dev/jna/jna/");
        String str = this.f20244a;
        return s.f0.q(sb2, str, "/jna-", str, ".jar");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return kotlin.jvm.internal.m.a(this.f20244a, wVar.f20244a) && kotlin.jvm.internal.m.a(this.f20245b, wVar.f20245b) && kotlin.jvm.internal.m.a(this.f20246c, wVar.f20246c) && kotlin.jvm.internal.m.a(this.f20247d, wVar.f20247d);
    }

    public final int hashCode() {
        return this.f20247d.hashCode() + com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(this.f20244a.hashCode() * 31, 31, this.f20245b), 31, this.f20246c);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Abi(version=");
        sb2.append(this.f20244a);
        sb2.append(", javaSha=");
        sb2.append(this.f20245b);
        sb2.append(", nativeSha=");
        sb2.append(this.f20246c);
        sb2.append(", library=");
        return l.c.m(sb2, this.f20247d, ')');
    }
}
