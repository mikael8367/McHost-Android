package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f3946a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f3947b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3948c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f3949d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f3950e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f3951f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f3952g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f3953h;

    public i0(long j, long j10, String str, String str2, String str3, String str4, String str5, String sha1) {
        kotlin.jvm.internal.m.f(sha1, "sha1");
        this.f3946a = j;
        this.f3947b = j10;
        this.f3948c = str;
        this.f3949d = str2;
        this.f3950e = str3;
        this.f3951f = str4;
        this.f3952g = str5;
        this.f3953h = sha1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i0)) {
            return false;
        }
        i0 i0Var = (i0) obj;
        return this.f3946a == i0Var.f3946a && this.f3947b == i0Var.f3947b && kotlin.jvm.internal.m.a(this.f3948c, i0Var.f3948c) && kotlin.jvm.internal.m.a(this.f3949d, i0Var.f3949d) && kotlin.jvm.internal.m.a(this.f3950e, i0Var.f3950e) && kotlin.jvm.internal.m.a(this.f3951f, i0Var.f3951f) && kotlin.jvm.internal.m.a(this.f3952g, i0Var.f3952g) && kotlin.jvm.internal.m.a(this.f3953h, i0Var.f3953h);
    }

    public final int hashCode() {
        return this.f3953h.hashCode() + com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(s.f0.g(Long.hashCode(this.f3946a) * 31, this.f3947b, 31), 31, this.f3948c), 31, this.f3949d), 31, this.f3950e), 31, this.f3951f), 31, this.f3952g);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CfInstalledPlugin(modId=");
        sb2.append(this.f3946a);
        sb2.append(", fileId=");
        sb2.append(this.f3947b);
        sb2.append(", name=");
        sb2.append(this.f3948c);
        sb2.append(", author=");
        sb2.append(this.f3949d);
        sb2.append(", fileName=");
        sb2.append(this.f3950e);
        sb2.append(", version=");
        sb2.append(this.f3951f);
        sb2.append(", webUrl=");
        sb2.append(this.f3952g);
        sb2.append(", sha1=");
        return l.c.m(sb2, this.f3953h, ')');
    }
}
