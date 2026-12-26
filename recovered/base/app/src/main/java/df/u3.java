package df;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class u3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f20215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final xe.l f20216b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f20217c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f20218d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f20219e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f20220f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f20221g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f20222h;

    public u3(String str, xe.l route, String str2, int i4, String str3, int i10, String publicAddress, int i11) {
        kotlin.jvm.internal.m.f(route, "route");
        kotlin.jvm.internal.m.f(publicAddress, "publicAddress");
        this.f20215a = str;
        this.f20216b = route;
        this.f20217c = str2;
        this.f20218d = i4;
        this.f20219e = str3;
        this.f20220f = i10;
        this.f20221g = publicAddress;
        this.f20222h = i11;
    }

    public final String a() {
        return this.f20215a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u3)) {
            return false;
        }
        u3 u3Var = (u3) obj;
        return kotlin.jvm.internal.m.a(this.f20215a, u3Var.f20215a) && kotlin.jvm.internal.m.a(this.f20216b, u3Var.f20216b) && kotlin.jvm.internal.m.a(this.f20217c, u3Var.f20217c) && this.f20218d == u3Var.f20218d && kotlin.jvm.internal.m.a(this.f20219e, u3Var.f20219e) && this.f20220f == u3Var.f20220f && kotlin.jvm.internal.m.a(this.f20221g, u3Var.f20221g) && this.f20222h == u3Var.f20222h;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f20222h) + com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.u(this.f20220f, com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.u(this.f20218d, com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(this.f20215a.hashCode() * 31, 31, this.f20216b.f36006a), 31, this.f20217c), 31), 31, this.f20219e), 31), 31, this.f20221g);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ClaimedTunnel(tunnelId=");
        sb2.append(this.f20215a);
        sb2.append(", route=");
        sb2.append(this.f20216b);
        sb2.append(", host=");
        sb2.append(this.f20217c);
        sb2.append(", serverPort=");
        sb2.append(this.f20218d);
        sb2.append(", token=");
        sb2.append(this.f20219e);
        sb2.append(", remotePort=");
        sb2.append(this.f20220f);
        sb2.append(", publicAddress=");
        sb2.append(this.f20221g);
        sb2.append(", heartbeatIntervalSeconds=");
        return com.google.android.recaptcha.internal.a.n(sb2, this.f20222h, ')');
    }
}
