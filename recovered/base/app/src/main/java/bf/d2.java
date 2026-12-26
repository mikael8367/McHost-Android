package bf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class d2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2396a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2397b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f2398c;

    public d2(String str, String str2, String str3) {
        this.f2396a = str;
        this.f2397b = str2;
        this.f2398c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d2)) {
            return false;
        }
        d2 d2Var = (d2) obj;
        return kotlin.jvm.internal.m.a(this.f2396a, d2Var.f2396a) && kotlin.jvm.internal.m.a(this.f2397b, d2Var.f2397b) && kotlin.jvm.internal.m.a(this.f2398c, d2Var.f2398c);
    }

    public final int hashCode() {
        return this.f2398c.hashCode() + com.google.android.recaptcha.internal.a.d(this.f2396a.hashCode() * 31, 31, this.f2397b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RemoteInviteInfo(id=");
        sb2.append(this.f2396a);
        sb2.append(", code=");
        sb2.append(this.f2397b);
        sb2.append(", token=");
        return l.c.m(sb2, this.f2398c, ')');
    }
}
