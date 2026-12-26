package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class e5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3574a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3575b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3576c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f3577d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f3578e;

    public e5(String coordinate, String str, String str2, String str3, boolean z2) {
        kotlin.jvm.internal.m.f(coordinate, "coordinate");
        this.f3574a = coordinate;
        this.f3575b = str;
        this.f3576c = str2;
        this.f3577d = z2;
        this.f3578e = str3;
    }

    public static e5 a(e5 e5Var, boolean z2, String str, int i4) {
        String coordinate = e5Var.f3574a;
        String version = e5Var.f3575b;
        String range = e5Var.f3576c;
        if ((i4 & 8) != 0) {
            z2 = e5Var.f3577d;
        }
        boolean z8 = z2;
        if ((i4 & 16) != 0) {
            str = e5Var.f3578e;
        }
        e5Var.getClass();
        kotlin.jvm.internal.m.f(coordinate, "coordinate");
        kotlin.jvm.internal.m.f(version, "version");
        kotlin.jvm.internal.m.f(range, "range");
        return new e5(coordinate, version, range, str, z8);
    }

    public final String b() {
        return this.f3574a;
    }

    public final String c() {
        return this.f3575b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e5)) {
            return false;
        }
        e5 e5Var = (e5) obj;
        return kotlin.jvm.internal.m.a(this.f3574a, e5Var.f3574a) && kotlin.jvm.internal.m.a(this.f3575b, e5Var.f3575b) && kotlin.jvm.internal.m.a(this.f3576c, e5Var.f3576c) && this.f3577d == e5Var.f3577d && kotlin.jvm.internal.m.a(this.f3578e, e5Var.f3578e);
    }

    public final int hashCode() {
        int iF = s.f0.f(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(this.f3574a.hashCode() * 31, 31, this.f3575b), 31, this.f3576c), 31, this.f3577d);
        String str = this.f3578e;
        return iF + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Library(coordinate=");
        sb2.append(this.f3574a);
        sb2.append(", version=");
        sb2.append(this.f3575b);
        sb2.append(", range=");
        sb2.append(this.f3576c);
        sb2.append(", providesMods=");
        sb2.append(this.f3577d);
        sb2.append(", sha512=");
        return l.c.m(sb2, this.f3578e, ')');
    }
}
