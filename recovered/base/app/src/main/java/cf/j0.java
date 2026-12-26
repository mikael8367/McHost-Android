package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4009a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4010b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q7 f4011c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f4012d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Integer f4013e;

    public j0(String str, String str2, q7 loader, String loaderVersion, Integer num) {
        kotlin.jvm.internal.m.f(loader, "loader");
        kotlin.jvm.internal.m.f(loaderVersion, "loaderVersion");
        this.f4009a = str;
        this.f4010b = str2;
        this.f4011c = loader;
        this.f4012d = loaderVersion;
        this.f4013e = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j0)) {
            return false;
        }
        j0 j0Var = (j0) obj;
        return kotlin.jvm.internal.m.a(this.f4009a, j0Var.f4009a) && kotlin.jvm.internal.m.a(this.f4010b, j0Var.f4010b) && this.f4011c == j0Var.f4011c && kotlin.jvm.internal.m.a(this.f4012d, j0Var.f4012d) && kotlin.jvm.internal.m.a(this.f4013e, j0Var.f4013e);
    }

    public final int hashCode() {
        int iD = com.google.android.recaptcha.internal.a.d((this.f4011c.hashCode() + com.google.android.recaptcha.internal.a.d(this.f4009a.hashCode() * 31, 31, this.f4010b)) * 31, 31, this.f4012d);
        Integer num = this.f4013e;
        return iD + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "CfManifest(name=" + this.f4009a + ", minecraft=" + this.f4010b + ", loader=" + this.f4011c + ", loaderVersion=" + this.f4012d + ", recommendedRam=" + this.f4013e + ')';
    }
}
