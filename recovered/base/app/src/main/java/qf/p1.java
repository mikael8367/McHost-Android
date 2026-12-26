package qf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class p1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f30899a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f30900b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f30901c;

    public p1(String str, String str2, String str3) {
        this.f30899a = str;
        this.f30900b = str2;
        this.f30901c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p1)) {
            return false;
        }
        p1 p1Var = (p1) obj;
        return kotlin.jvm.internal.m.a(this.f30899a, p1Var.f30899a) && kotlin.jvm.internal.m.a(this.f30900b, p1Var.f30900b) && kotlin.jvm.internal.m.a(this.f30901c, p1Var.f30901c);
    }

    public final int hashCode() {
        return this.f30901c.hashCode() + com.google.android.recaptcha.internal.a.d(this.f30899a.hashCode() * 31, 31, this.f30900b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PremiumAddress(label=");
        sb2.append(this.f30899a);
        sb2.append(", address=");
        sb2.append(this.f30900b);
        sb2.append(", domain=");
        return l.c.m(sb2, this.f30901c, ')');
    }
}
