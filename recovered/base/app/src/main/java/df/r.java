package df;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f20140a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f20141b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f20142c;

    public r(String str, String str2, String str3) {
        this.f20140a = str;
        this.f20141b = str2;
        this.f20142c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return kotlin.jvm.internal.m.a(this.f20140a, rVar.f20140a) && kotlin.jvm.internal.m.a(this.f20141b, rVar.f20141b) && kotlin.jvm.internal.m.a(this.f20142c, rVar.f20142c);
    }

    public final int hashCode() {
        return this.f20142c.hashCode() + com.google.android.recaptcha.internal.a.d(this.f20140a.hashCode() * 31, 31, this.f20141b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SsdpReply(location=");
        sb2.append(this.f20140a);
        sb2.append(", st=");
        sb2.append(this.f20141b);
        sb2.append(", usn=");
        return l.c.m(sb2, this.f20142c, ')');
    }
}
