package af;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f731a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f732b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f733c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final double f734d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final double f735e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f736f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f737g;

    public o3(String str, String str2, double d10, double d11, double d12, String str3, long j) {
        this.f731a = str;
        this.f732b = str2;
        this.f733c = d10;
        this.f734d = d11;
        this.f735e = d12;
        this.f736f = str3;
        this.f737g = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o3)) {
            return false;
        }
        o3 o3Var = (o3) obj;
        return kotlin.jvm.internal.m.a(this.f731a, o3Var.f731a) && kotlin.jvm.internal.m.a(this.f732b, o3Var.f732b) && Double.compare(this.f733c, o3Var.f733c) == 0 && Double.compare(this.f734d, o3Var.f734d) == 0 && Double.compare(this.f735e, o3Var.f735e) == 0 && kotlin.jvm.internal.m.a(this.f736f, o3Var.f736f) && this.f737g == o3Var.f737g;
    }

    public final int hashCode() {
        return Long.hashCode(this.f737g) + com.google.android.recaptcha.internal.a.d((Double.hashCode(this.f735e) + ((Double.hashCode(this.f734d) + ((Double.hashCode(this.f733c) + com.google.android.recaptcha.internal.a.d(this.f731a.hashCode() * 31, 31, this.f732b)) * 31)) * 31)) * 31, 31, this.f736f);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("MapPlayer(id=");
        sb2.append(this.f731a);
        sb2.append(", name=");
        sb2.append(this.f732b);
        sb2.append(", x=");
        sb2.append(this.f733c);
        sb2.append(", y=");
        sb2.append(this.f734d);
        sb2.append(", z=");
        sb2.append(this.f735e);
        sb2.append(", world=");
        sb2.append(this.f736f);
        sb2.append(", timestamp=");
        return s.f0.p(sb2, this.f737g, ')');
    }
}
