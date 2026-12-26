package df;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19874b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f19875c;

    public g(String str, String str2, String str3) {
        this.f19873a = str;
        this.f19874b = str2;
        this.f19875c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return kotlin.jvm.internal.m.a(this.f19873a, gVar.f19873a) && kotlin.jvm.internal.m.a(this.f19874b, gVar.f19874b) && kotlin.jvm.internal.m.a(this.f19875c, gVar.f19875c);
    }

    public final int hashCode() {
        return this.f19875c.hashCode() + com.google.android.recaptcha.internal.a.d(this.f19873a.hashCode() * 31, 31, this.f19874b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ControlEndpoint(controlUrl=");
        sb2.append(this.f19873a);
        sb2.append(", serviceType=");
        sb2.append(this.f19874b);
        sb2.append(", router=");
        return l.c.m(sb2, this.f19875c, ')');
    }
}
