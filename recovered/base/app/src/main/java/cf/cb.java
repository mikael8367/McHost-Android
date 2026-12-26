package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class cb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3393b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3394c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f3395d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f3396e;

    public cb(String path, String sha512, String str, String str2, String str3) {
        kotlin.jvm.internal.m.f(path, "path");
        kotlin.jvm.internal.m.f(sha512, "sha512");
        this.f3392a = path;
        this.f3393b = sha512;
        this.f3394c = str;
        this.f3395d = str2;
        this.f3396e = str3;
    }

    public static cb a(cb cbVar, String str) {
        String path = cbVar.f3392a;
        String sha512 = cbVar.f3393b;
        String str2 = cbVar.f3394c;
        String str3 = cbVar.f3395d;
        cbVar.getClass();
        kotlin.jvm.internal.m.f(path, "path");
        kotlin.jvm.internal.m.f(sha512, "sha512");
        return new cb(path, sha512, str2, str3, str);
    }

    public final String b() {
        return this.f3392a;
    }

    public final String c() {
        return this.f3394c;
    }

    public final String d() {
        return this.f3395d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cb)) {
            return false;
        }
        cb cbVar = (cb) obj;
        return kotlin.jvm.internal.m.a(this.f3392a, cbVar.f3392a) && kotlin.jvm.internal.m.a(this.f3393b, cbVar.f3393b) && kotlin.jvm.internal.m.a(this.f3394c, cbVar.f3394c) && kotlin.jvm.internal.m.a(this.f3395d, cbVar.f3395d) && kotlin.jvm.internal.m.a(this.f3396e, cbVar.f3396e);
    }

    public final int hashCode() {
        int iD = com.google.android.recaptcha.internal.a.d(this.f3392a.hashCode() * 31, 31, this.f3393b);
        String str = this.f3394c;
        int iHashCode = (iD + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f3395d;
        return this.f3396e.hashCode() + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("MrpackClientExclusion(path=");
        sb2.append(this.f3392a);
        sb2.append(", sha512=");
        sb2.append(this.f3393b);
        sb2.append(", project=");
        sb2.append(this.f3394c);
        sb2.append(", release=");
        sb2.append(this.f3395d);
        sb2.append(", reason=");
        return l.c.m(sb2, this.f3396e, ')');
    }

    public /* synthetic */ cb(String str, String str2, String str3, String str4) {
        this(str, str2, str3, str4, "EXACT_RELEASE_CLIENT_ONLY");
    }
}
