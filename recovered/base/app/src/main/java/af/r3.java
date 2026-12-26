package af;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f802a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f803b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f804c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f805d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f806e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f807f;

    public r3(String source, String dimension, int i4, int i10, String revision, long j) {
        kotlin.jvm.internal.m.f(source, "source");
        kotlin.jvm.internal.m.f(dimension, "dimension");
        kotlin.jvm.internal.m.f(revision, "revision");
        this.f802a = source;
        this.f803b = dimension;
        this.f804c = i4;
        this.f805d = i10;
        this.f806e = revision;
        this.f807f = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r3)) {
            return false;
        }
        r3 r3Var = (r3) obj;
        return kotlin.jvm.internal.m.a(this.f802a, r3Var.f802a) && kotlin.jvm.internal.m.a(this.f803b, r3Var.f803b) && this.f804c == r3Var.f804c && this.f805d == r3Var.f805d && kotlin.jvm.internal.m.a(this.f806e, r3Var.f806e) && this.f807f == r3Var.f807f;
    }

    public final int hashCode() {
        return Long.hashCode(this.f807f) + com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.u(this.f805d, com.google.android.recaptcha.internal.a.u(this.f804c, com.google.android.recaptcha.internal.a.d(this.f802a.hashCode() * 31, 31, this.f803b), 31), 31), 31, this.f806e);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("MapTile(source=");
        sb2.append(this.f802a);
        sb2.append(", dimension=");
        sb2.append(this.f803b);
        sb2.append(", x=");
        sb2.append(this.f804c);
        sb2.append(", z=");
        sb2.append(this.f805d);
        sb2.append(", revision=");
        sb2.append(this.f806e);
        sb2.append(", updated=");
        return s.f0.p(sb2, this.f807f, ')');
    }
}
