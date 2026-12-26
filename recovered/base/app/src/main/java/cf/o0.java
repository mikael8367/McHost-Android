package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4476b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f4477c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f4478d;

    public o0(String str, String str2, long j, a aVar) {
        this.f4475a = str;
        this.f4476b = str2;
        this.f4477c = j;
        this.f4478d = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o0)) {
            return false;
        }
        o0 o0Var = (o0) obj;
        return kotlin.jvm.internal.m.a(this.f4475a, o0Var.f4475a) && kotlin.jvm.internal.m.a(this.f4476b, o0Var.f4476b) && this.f4477c == o0Var.f4477c && kotlin.jvm.internal.m.a(this.f4478d, o0Var.f4478d);
    }

    public final int hashCode() {
        return this.f4478d.hashCode() + s.f0.g(com.google.android.recaptcha.internal.a.d(this.f4475a.hashCode() * 31, 31, this.f4476b), this.f4477c, 31);
    }

    public final String toString() {
        return "Artifact(url=" + this.f4475a + ", fileName=" + this.f4476b + ", bytes=" + this.f4477c + ", hash=" + this.f4478d + ')';
    }
}
