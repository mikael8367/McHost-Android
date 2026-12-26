package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class ug {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f5029a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5030b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f5031c;

    public ug(long j, String str, String str2) {
        this.f5029a = j;
        this.f5030b = str;
        this.f5031c = str2;
    }

    public final boolean a(jb f10) {
        kotlin.jvm.internal.m.f(f10, "f");
        String str = f10.f4056a;
        return sg.r.Y(str, "mods/", false) && sg.r.P(str, ".jar", true) && f10.f4057b == this.f5029a && kotlin.jvm.internal.m.a(f10.f4058c, this.f5030b) && kotlin.jvm.internal.m.a(f10.f4059d, this.f5031c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ug)) {
            return false;
        }
        ug ugVar = (ug) obj;
        return this.f5029a == ugVar.f5029a && kotlin.jvm.internal.m.a(this.f5030b, ugVar.f5030b) && kotlin.jvm.internal.m.a(this.f5031c, ugVar.f5031c);
    }

    public final int hashCode() {
        return this.f5031c.hashCode() + com.google.android.recaptcha.internal.a.d(Long.hashCode(this.f5029a) * 31, 31, this.f5030b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Pin(bytes=");
        sb2.append(this.f5029a);
        sb2.append(", sha512=");
        sb2.append(this.f5030b);
        sb2.append(", sha1=");
        return l.c.m(sb2, this.f5031c, ')');
    }
}
