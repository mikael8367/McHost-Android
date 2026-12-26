package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class d6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3483a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3484b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3485c;

    public d6(String str, String subject, String str2) {
        kotlin.jvm.internal.m.f(subject, "subject");
        this.f3483a = str;
        this.f3484b = subject;
        this.f3485c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d6)) {
            return false;
        }
        d6 d6Var = (d6) obj;
        return kotlin.jvm.internal.m.a(this.f3483a, d6Var.f3483a) && kotlin.jvm.internal.m.a(this.f3484b, d6Var.f3484b) && kotlin.jvm.internal.m.a(this.f3485c, d6Var.f3485c);
    }

    public final int hashCode() {
        int iD = com.google.android.recaptcha.internal.a.d(this.f3483a.hashCode() * 31, 31, this.f3484b);
        String str = this.f3485c;
        return iD + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Hint(kind=");
        sb2.append(this.f3483a);
        sb2.append(", subject=");
        sb2.append(this.f3484b);
        sb2.append(", jar=");
        return l.c.m(sb2, this.f3485c, ')');
    }
}
