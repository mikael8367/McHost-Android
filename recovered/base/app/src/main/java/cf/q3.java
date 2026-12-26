package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class q3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4659a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4660b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f4661c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f4662d;

    public q3(long j, String str, String str2, String str3) {
        this.f4659a = str;
        this.f4660b = str2;
        this.f4661c = str3;
        this.f4662d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q3)) {
            return false;
        }
        q3 q3Var = (q3) obj;
        return kotlin.jvm.internal.m.a(this.f4659a, q3Var.f4659a) && kotlin.jvm.internal.m.a(this.f4660b, q3Var.f4660b) && kotlin.jvm.internal.m.a(this.f4661c, q3Var.f4661c) && this.f4662d == q3Var.f4662d;
    }

    public final int hashCode() {
        return Long.hashCode(this.f4662d) + com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(this.f4659a.hashCode() * 31, 31, this.f4660b), 31, this.f4661c);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Remote(id=");
        sb2.append(this.f4659a);
        sb2.append(", name=");
        sb2.append(this.f4660b);
        sb2.append(", created=");
        sb2.append(this.f4661c);
        sb2.append(", bytes=");
        return s.f0.p(sb2, this.f4662d, ')');
    }
}
