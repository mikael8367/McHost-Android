package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class m3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4302a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4303b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f4304c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4305d;

    public m3(String str, String str2, int i4, String str3) {
        this.f4302a = str;
        this.f4303b = str2;
        this.f4304c = str3;
        this.f4305d = i4;
    }

    public final String a() {
        return this.f4304c;
    }

    public final int b() {
        return this.f4305d;
    }

    public final String c() {
        return this.f4303b;
    }

    public final String d() {
        return this.f4302a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m3)) {
            return false;
        }
        m3 m3Var = (m3) obj;
        return this.f4302a.equals(m3Var.f4302a) && this.f4303b.equals(m3Var.f4303b) && this.f4304c.equals(m3Var.f4304c) && this.f4305d == m3Var.f4305d;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + com.google.android.recaptcha.internal.a.u(this.f4305d, com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(this.f4302a.hashCode() * 31, 31, this.f4303b), 31, this.f4304c), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Evidence(recipe=");
        sb2.append(this.f4302a);
        sb2.append(", originalModSha512=");
        sb2.append(this.f4303b);
        sb2.append(", bridgeSha256=");
        sb2.append(this.f4304c);
        sb2.append(", originalJarCount=");
        return l.c.f(this.f4305d, ", originalJarsUnchanged=true)", sb2);
    }
}
