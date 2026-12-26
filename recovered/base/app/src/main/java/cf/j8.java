package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class j8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q7 f4043a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4044b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f4045c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4046d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f4047e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f4048f;

    public j8(q7 loader, String minecraft, String loaderVersion, int i4, boolean z2, int i10) {
        kotlin.jvm.internal.m.f(loader, "loader");
        kotlin.jvm.internal.m.f(minecraft, "minecraft");
        kotlin.jvm.internal.m.f(loaderVersion, "loaderVersion");
        this.f4043a = loader;
        this.f4044b = minecraft;
        this.f4045c = loaderVersion;
        this.f4046d = i4;
        this.f4047e = z2;
        this.f4048f = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j8)) {
            return false;
        }
        j8 j8Var = (j8) obj;
        return this.f4043a == j8Var.f4043a && kotlin.jvm.internal.m.a(this.f4044b, j8Var.f4044b) && kotlin.jvm.internal.m.a(this.f4045c, j8Var.f4045c) && this.f4046d == j8Var.f4046d && this.f4047e == j8Var.f4047e && this.f4048f == j8Var.f4048f;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f4048f) + s.f0.f(com.google.android.recaptcha.internal.a.u(this.f4046d, com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(this.f4043a.hashCode() * 31, 31, this.f4044b), 31, this.f4045c), 31), 31, this.f4047e);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Context(loader=");
        sb2.append(this.f4043a);
        sb2.append(", minecraft=");
        sb2.append(this.f4044b);
        sb2.append(", loaderVersion=");
        sb2.append(this.f4045c);
        sb2.append(", javaMajor=");
        sb2.append(this.f4046d);
        sb2.append(", forge1122Official=");
        sb2.append(this.f4047e);
        sb2.append(", baselineJava=");
        return com.google.android.recaptcha.internal.a.n(sb2, this.f4048f, ')');
    }
}
