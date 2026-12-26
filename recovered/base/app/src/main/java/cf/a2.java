package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class a2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3185a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3186b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f3187c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f3188d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f3189e;

    public a2(String str, String str2, String str3, String str4, long j) {
        this.f3185a = str;
        this.f3186b = str2;
        this.f3187c = j;
        this.f3188d = str3;
        this.f3189e = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a2)) {
            return false;
        }
        a2 a2Var = (a2) obj;
        return kotlin.jvm.internal.m.a(this.f3185a, a2Var.f3185a) && kotlin.jvm.internal.m.a(this.f3186b, a2Var.f3186b) && this.f3187c == a2Var.f3187c && kotlin.jvm.internal.m.a(this.f3188d, a2Var.f3188d) && kotlin.jvm.internal.m.a(this.f3189e, a2Var.f3189e);
    }

    public final int hashCode() {
        return this.f3189e.hashCode() + com.google.android.recaptcha.internal.a.d(s.f0.g(com.google.android.recaptcha.internal.a.d(this.f3185a.hashCode() * 31, 31, this.f3186b), this.f3187c, 31), 31, this.f3188d);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Substitute(url=");
        sb2.append(this.f3185a);
        sb2.append(", fileName=");
        sb2.append(this.f3186b);
        sb2.append(", bytes=");
        sb2.append(this.f3187c);
        sb2.append(", sha512=");
        sb2.append(this.f3188d);
        sb2.append(", version=");
        return l.c.m(sb2, this.f3189e, ')');
    }
}
