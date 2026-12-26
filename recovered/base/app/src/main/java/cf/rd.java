package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class rd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final qd f4769a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4770b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f4771c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f4772d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f4773e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f4774f;

    public rd(qd candidate, String str, String str2, long j, String str3, String str4) {
        kotlin.jvm.internal.m.f(candidate, "candidate");
        this.f4769a = candidate;
        this.f4770b = str;
        this.f4771c = str2;
        this.f4772d = j;
        this.f4773e = str3;
        this.f4774f = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rd)) {
            return false;
        }
        rd rdVar = (rd) obj;
        return kotlin.jvm.internal.m.a(this.f4769a, rdVar.f4769a) && kotlin.jvm.internal.m.a(this.f4770b, rdVar.f4770b) && kotlin.jvm.internal.m.a(this.f4771c, rdVar.f4771c) && this.f4772d == rdVar.f4772d && kotlin.jvm.internal.m.a(this.f4773e, rdVar.f4773e) && kotlin.jvm.internal.m.a(this.f4774f, rdVar.f4774f);
    }

    public final int hashCode() {
        return this.f4774f.hashCode() + com.google.android.recaptcha.internal.a.d(s.f0.g(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(this.f4769a.hashCode() * 31, 31, this.f4770b), 31, this.f4771c), this.f4772d, 31), 31, this.f4773e);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Choice(candidate=");
        sb2.append(this.f4769a);
        sb2.append(", url=");
        sb2.append(this.f4770b);
        sb2.append(", fileName=");
        sb2.append(this.f4771c);
        sb2.append(", bytes=");
        sb2.append(this.f4772d);
        sb2.append(", sha512=");
        sb2.append(this.f4773e);
        sb2.append(", version=");
        return l.c.m(sb2, this.f4774f, ')');
    }
}
