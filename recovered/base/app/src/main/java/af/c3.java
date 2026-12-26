package af;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f484a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f485b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f486c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f487d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f488e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final double f489f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final double f490g;

    public c3(String id2, String source, String dimension, String name, String icon, double d10, double d11) {
        kotlin.jvm.internal.m.f(id2, "id");
        kotlin.jvm.internal.m.f(source, "source");
        kotlin.jvm.internal.m.f(dimension, "dimension");
        kotlin.jvm.internal.m.f(name, "name");
        kotlin.jvm.internal.m.f(icon, "icon");
        this.f484a = id2;
        this.f485b = source;
        this.f486c = dimension;
        this.f487d = name;
        this.f488e = icon;
        this.f489f = d10;
        this.f490g = d11;
    }

    public final double a() {
        return this.f489f;
    }

    public final double b() {
        return this.f490g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c3)) {
            return false;
        }
        c3 c3Var = (c3) obj;
        return kotlin.jvm.internal.m.a(this.f484a, c3Var.f484a) && kotlin.jvm.internal.m.a(this.f485b, c3Var.f485b) && kotlin.jvm.internal.m.a(this.f486c, c3Var.f486c) && kotlin.jvm.internal.m.a(this.f487d, c3Var.f487d) && kotlin.jvm.internal.m.a(this.f488e, c3Var.f488e) && Double.compare(this.f489f, c3Var.f489f) == 0 && Double.compare(this.f490g, c3Var.f490g) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.f490g) + ((Double.hashCode(this.f489f) + com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(this.f484a.hashCode() * 31, 31, this.f485b), 31, this.f486c), 31, this.f487d), 31, this.f488e)) * 31);
    }

    public final String toString() {
        return "MapMarker(id=" + this.f484a + ", source=" + this.f485b + ", dimension=" + this.f486c + ", name=" + this.f487d + ", icon=" + this.f488e + ", x=" + this.f489f + ", z=" + this.f490g + ')';
    }
}
