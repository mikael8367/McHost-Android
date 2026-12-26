package gf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final xe.g f22426a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f22427b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f22428c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f22429d;

    public g1(xe.g config, boolean z2, long j, long j10) {
        kotlin.jvm.internal.m.f(config, "config");
        this.f22426a = config;
        this.f22427b = z2;
        this.f22428c = j;
        this.f22429d = j10;
    }

    public final long a() {
        return this.f22428c;
    }

    public final long b() {
        return this.f22429d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g1)) {
            return false;
        }
        g1 g1Var = (g1) obj;
        return kotlin.jvm.internal.m.a(this.f22426a, g1Var.f22426a) && this.f22427b == g1Var.f22427b && this.f22428c == g1Var.f22428c && this.f22429d == g1Var.f22429d;
    }

    public final int hashCode() {
        return Long.hashCode(this.f22429d) + s.f0.g(s.f0.f(this.f22426a.hashCode() * 31, 31, this.f22427b), this.f22428c, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("StartOnlinePrompt(config=");
        sb2.append(this.f22426a);
        sb2.append(", welcome=");
        sb2.append(this.f22427b);
        sb2.append(", savedSeconds=");
        sb2.append(this.f22428c);
        sb2.append(", windowLeftSeconds=");
        return s.f0.p(sb2, this.f22429d, ')');
    }
}
