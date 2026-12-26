package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class f6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f3669a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3670b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3671c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f3672d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f3673e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f3674f;

    public f6(long j, String kind, String key, String files, String detail, boolean z2) {
        kotlin.jvm.internal.m.f(kind, "kind");
        kotlin.jvm.internal.m.f(key, "key");
        kotlin.jvm.internal.m.f(files, "files");
        kotlin.jvm.internal.m.f(detail, "detail");
        this.f3669a = j;
        this.f3670b = kind;
        this.f3671c = key;
        this.f3672d = files;
        this.f3673e = detail;
        this.f3674f = z2;
    }

    public final boolean a() {
        return !this.f3674f && wf.l.W(new String[]{"ADD", "CLIENT", "DISABLE", "JAVA"}).contains(this.f3670b);
    }

    public final String b() {
        return wf.m.s0(th.F(String.valueOf(this.f3669a), this.f3670b, this.f3671c, this.f3672d, this.f3673e, this.f3674f ? "undone" : ""), "\t", null, null, new c5(13), 30);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f6)) {
            return false;
        }
        f6 f6Var = (f6) obj;
        return this.f3669a == f6Var.f3669a && kotlin.jvm.internal.m.a(this.f3670b, f6Var.f3670b) && kotlin.jvm.internal.m.a(this.f3671c, f6Var.f3671c) && kotlin.jvm.internal.m.a(this.f3672d, f6Var.f3672d) && kotlin.jvm.internal.m.a(this.f3673e, f6Var.f3673e) && this.f3674f == f6Var.f3674f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f3674f) + com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(Long.hashCode(this.f3669a) * 31, 31, this.f3670b), 31, this.f3671c), 31, this.f3672d), 31, this.f3673e);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Entry(time=");
        sb2.append(this.f3669a);
        sb2.append(", kind=");
        sb2.append(this.f3670b);
        sb2.append(", key=");
        sb2.append(this.f3671c);
        sb2.append(", files=");
        sb2.append(this.f3672d);
        sb2.append(", detail=");
        sb2.append(this.f3673e);
        sb2.append(", undone=");
        return l.c.o(sb2, this.f3674f, ')');
    }
}
