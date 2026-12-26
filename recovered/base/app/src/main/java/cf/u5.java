package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class u5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4980a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4981b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f4982c;

    public u5(String str, String str2, String version) {
        kotlin.jvm.internal.m.f(version, "version");
        this.f4980a = str;
        this.f4981b = str2;
        this.f4982c = version;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u5)) {
            return false;
        }
        u5 u5Var = (u5) obj;
        return kotlin.jvm.internal.m.a(this.f4980a, u5Var.f4980a) && kotlin.jvm.internal.m.a(this.f4981b, u5Var.f4981b) && kotlin.jvm.internal.m.a(this.f4982c, u5Var.f4982c);
    }

    public final int hashCode() {
        return this.f4982c.hashCode() + com.google.android.recaptcha.internal.a.d(this.f4980a.hashCode() * 31, 31, this.f4981b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ManualPlugin(fileName=");
        sb2.append(this.f4980a);
        sb2.append(", name=");
        sb2.append(this.f4981b);
        sb2.append(", version=");
        return l.c.m(sb2, this.f4982c, ')');
    }
}
