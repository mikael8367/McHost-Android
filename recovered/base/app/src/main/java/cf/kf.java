package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class kf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4163a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4164b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f4165c;

    public kf(String str, String path, String url) {
        kotlin.jvm.internal.m.f(path, "path");
        kotlin.jvm.internal.m.f(url, "url");
        this.f4163a = str;
        this.f4164b = path;
        this.f4165c = url;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kf)) {
            return false;
        }
        kf kfVar = (kf) obj;
        return kotlin.jvm.internal.m.a(this.f4163a, kfVar.f4163a) && kotlin.jvm.internal.m.a(this.f4164b, kfVar.f4164b) && kotlin.jvm.internal.m.a(this.f4165c, kfVar.f4165c);
    }

    public final int hashCode() {
        return this.f4165c.hashCode() + com.google.android.recaptcha.internal.a.d(this.f4163a.hashCode() * 31, 31, this.f4164b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Library(coordinate=");
        sb2.append(this.f4163a);
        sb2.append(", path=");
        sb2.append(this.f4164b);
        sb2.append(", url=");
        return l.c.m(sb2, this.f4165c, ')');
    }
}
