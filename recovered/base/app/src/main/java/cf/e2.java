package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class e2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3562a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3563b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3564c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f3565d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f3566e;

    public e2(String str, String name, String fileName, String str2, long j) {
        kotlin.jvm.internal.m.f(name, "name");
        kotlin.jvm.internal.m.f(fileName, "fileName");
        this.f3562a = str;
        this.f3563b = name;
        this.f3564c = fileName;
        this.f3565d = j;
        this.f3566e = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e2)) {
            return false;
        }
        e2 e2Var = (e2) obj;
        return kotlin.jvm.internal.m.a(this.f3562a, e2Var.f3562a) && kotlin.jvm.internal.m.a(this.f3563b, e2Var.f3563b) && kotlin.jvm.internal.m.a(this.f3564c, e2Var.f3564c) && this.f3565d == e2Var.f3565d && kotlin.jvm.internal.m.a(this.f3566e, e2Var.f3566e);
    }

    public final int hashCode() {
        return this.f3566e.hashCode() + s.f0.g(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(this.f3562a.hashCode() * 31, 31, this.f3563b), 31, this.f3564c), this.f3565d, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Wanted(sha1=");
        sb2.append(this.f3562a);
        sb2.append(", name=");
        sb2.append(this.f3563b);
        sb2.append(", fileName=");
        sb2.append(this.f3564c);
        sb2.append(", bytes=");
        sb2.append(this.f3565d);
        sb2.append(", url=");
        return l.c.m(sb2, this.f3566e, ')');
    }
}
