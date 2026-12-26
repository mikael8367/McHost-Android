package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class m8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4313a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4314b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f4315c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f4316d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f4317e;

    public m8(String str, String str2, String str3, String str4, long j) {
        this.f4313a = str;
        this.f4314b = str2;
        this.f4315c = j;
        this.f4316d = str3;
        this.f4317e = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m8)) {
            return false;
        }
        m8 m8Var = (m8) obj;
        return kotlin.jvm.internal.m.a(this.f4313a, m8Var.f4313a) && kotlin.jvm.internal.m.a(this.f4314b, m8Var.f4314b) && this.f4315c == m8Var.f4315c && kotlin.jvm.internal.m.a(this.f4316d, m8Var.f4316d) && kotlin.jvm.internal.m.a(this.f4317e, m8Var.f4317e);
    }

    public final int hashCode() {
        return this.f4317e.hashCode() + com.google.android.recaptcha.internal.a.d(s.f0.g(com.google.android.recaptcha.internal.a.d(this.f4313a.hashCode() * 31, 31, this.f4314b), this.f4315c, 31), 31, this.f4316d);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Choice(url=");
        sb2.append(this.f4313a);
        sb2.append(", fileName=");
        sb2.append(this.f4314b);
        sb2.append(", bytes=");
        sb2.append(this.f4315c);
        sb2.append(", sha512=");
        sb2.append(this.f4316d);
        sb2.append(", version=");
        return l.c.m(sb2, this.f4317e, ')');
    }
}
