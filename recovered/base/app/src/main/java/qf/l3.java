package qf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class l3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f30799a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f30800b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f30801c;

    public l3(String str, String str2, String str3) {
        this.f30799a = str;
        this.f30800b = str2;
        this.f30801c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l3)) {
            return false;
        }
        l3 l3Var = (l3) obj;
        return kotlin.jvm.internal.m.a(this.f30799a, l3Var.f30799a) && kotlin.jvm.internal.m.a(this.f30800b, l3Var.f30800b) && kotlin.jvm.internal.m.a(this.f30801c, l3Var.f30801c);
    }

    public final int hashCode() {
        return this.f30801c.hashCode() + com.google.android.recaptcha.internal.a.d(this.f30799a.hashCode() * 31, 31, this.f30800b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Settings(startAt=");
        sb2.append(this.f30799a);
        sb2.append(", stopAt=");
        sb2.append(this.f30800b);
        sb2.append(", webhook=");
        return l.c.m(sb2, this.f30801c, ')');
    }
}
