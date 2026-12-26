package df;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class y3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final xe.l f20294a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f20295b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f20296c;

    public y3(xe.l route, String host, int i4) {
        kotlin.jvm.internal.m.f(route, "route");
        kotlin.jvm.internal.m.f(host, "host");
        this.f20294a = route;
        this.f20295b = host;
        this.f20296c = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y3)) {
            return false;
        }
        y3 y3Var = (y3) obj;
        return kotlin.jvm.internal.m.a(this.f20294a, y3Var.f20294a) && kotlin.jvm.internal.m.a(this.f20295b, y3Var.f20295b) && this.f20296c == y3Var.f20296c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f20296c) + com.google.android.recaptcha.internal.a.d(this.f20294a.f36006a.hashCode() * 31, 31, this.f20295b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RelayEndpoint(route=");
        sb2.append(this.f20294a);
        sb2.append(", host=");
        sb2.append(this.f20295b);
        sb2.append(", port=");
        return com.google.android.recaptcha.internal.a.n(sb2, this.f20296c, ')');
    }
}
