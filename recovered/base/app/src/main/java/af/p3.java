package af;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f756a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f757b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f758c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f759d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f760e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f761f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final double f762g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final double f763h;

    public p3(String id2, String name, boolean z2, String dimension, String bridgeVersion, String bridgeState, double d10, double d11) {
        kotlin.jvm.internal.m.f(id2, "id");
        kotlin.jvm.internal.m.f(name, "name");
        kotlin.jvm.internal.m.f(dimension, "dimension");
        kotlin.jvm.internal.m.f(bridgeVersion, "bridgeVersion");
        kotlin.jvm.internal.m.f(bridgeState, "bridgeState");
        this.f756a = id2;
        this.f757b = name;
        this.f758c = z2;
        this.f759d = dimension;
        this.f760e = bridgeVersion;
        this.f761f = bridgeState;
        this.f762g = d10;
        this.f763h = d11;
    }

    public final String a() {
        return this.f759d;
    }

    public final String b() {
        return this.f756a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p3)) {
            return false;
        }
        p3 p3Var = (p3) obj;
        return kotlin.jvm.internal.m.a(this.f756a, p3Var.f756a) && kotlin.jvm.internal.m.a(this.f757b, p3Var.f757b) && this.f758c == p3Var.f758c && kotlin.jvm.internal.m.a(this.f759d, p3Var.f759d) && kotlin.jvm.internal.m.a(this.f760e, p3Var.f760e) && kotlin.jvm.internal.m.a(this.f761f, p3Var.f761f) && Double.compare(this.f762g, p3Var.f762g) == 0 && Double.compare(this.f763h, p3Var.f763h) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.f763h) + ((Double.hashCode(this.f762g) + com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(s.f0.f(com.google.android.recaptcha.internal.a.d(this.f756a.hashCode() * 31, 31, this.f757b), 31, this.f758c), 31, this.f759d), 31, this.f760e), 31, this.f761f)) * 31);
    }

    public final String toString() {
        return "MapSource(id=" + this.f756a + ", name=" + this.f757b + ", enabled=" + this.f758c + ", dimension=" + this.f759d + ", bridgeVersion=" + this.f760e + ", bridgeState=" + this.f761f + ", centerX=" + this.f762g + ", centerZ=" + this.f763h + ')';
    }
}
