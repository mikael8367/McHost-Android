package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4290b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4291c;

    public m0(String str, int i4, String bridgeSha256) {
        kotlin.jvm.internal.m.f(bridgeSha256, "bridgeSha256");
        this.f4289a = str;
        this.f4290b = bridgeSha256;
        this.f4291c = i4;
    }

    public final String a() {
        return this.f4290b;
    }

    public final int b() {
        return this.f4291c;
    }

    public final String c() {
        return this.f4289a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m0)) {
            return false;
        }
        m0 m0Var = (m0) obj;
        return this.f4289a.equals(m0Var.f4289a) && kotlin.jvm.internal.m.a(this.f4290b, m0Var.f4290b) && this.f4291c == m0Var.f4291c;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + com.google.android.recaptcha.internal.a.u(this.f4291c, com.google.android.recaptcha.internal.a.d(this.f4289a.hashCode() * 31, 31, this.f4290b), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Evidence(recipe=");
        sb2.append(this.f4289a);
        sb2.append(", bridgeSha256=");
        sb2.append(this.f4290b);
        sb2.append(", originalJarCount=");
        return l.c.f(this.f4291c, ", originalJarsUnchanged=true)", sb2);
    }
}
