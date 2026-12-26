package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class ih {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f3993a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3994b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3995c;

    public ih(long j, String str, String str2) {
        this.f3993a = j;
        this.f3994b = str;
        this.f3995c = str2;
    }

    public final boolean a(jb f10) {
        kotlin.jvm.internal.m.f(f10, "f");
        String str = f10.f4056a;
        return sg.r.Y(str, "mods/", false) && sg.r.P(str, ".jar", true) && f10.f4057b == this.f3993a && kotlin.jvm.internal.m.a(f10.f4058c, this.f3994b) && kotlin.jvm.internal.m.a(f10.f4059d, this.f3995c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ih)) {
            return false;
        }
        ih ihVar = (ih) obj;
        return this.f3993a == ihVar.f3993a && kotlin.jvm.internal.m.a(this.f3994b, ihVar.f3994b) && kotlin.jvm.internal.m.a(this.f3995c, ihVar.f3995c);
    }

    public final int hashCode() {
        return this.f3995c.hashCode() + com.google.android.recaptcha.internal.a.d(Long.hashCode(this.f3993a) * 31, 31, this.f3994b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Pin(bytes=");
        sb2.append(this.f3993a);
        sb2.append(", sha512=");
        sb2.append(this.f3994b);
        sb2.append(", sha1=");
        return l.c.m(sb2, this.f3995c, ')');
    }
}
