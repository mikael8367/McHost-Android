package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class cf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3421b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3422c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f3423d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f3424e;

    public cf(int i4, long j, String str, String str2, String str3) {
        this.f3420a = str;
        this.f3421b = i4;
        this.f3422c = str2;
        this.f3423d = str3;
        this.f3424e = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cf)) {
            return false;
        }
        cf cfVar = (cf) obj;
        return kotlin.jvm.internal.m.a(this.f3420a, cfVar.f3420a) && this.f3421b == cfVar.f3421b && kotlin.jvm.internal.m.a(this.f3422c, cfVar.f3422c) && kotlin.jvm.internal.m.a(this.f3423d, cfVar.f3423d) && this.f3424e == cfVar.f3424e;
    }

    public final int hashCode() {
        return Long.hashCode(this.f3424e) + com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.u(this.f3421b, this.f3420a.hashCode() * 31, 31), 31, this.f3422c), 31, this.f3423d);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Pin(minecraft=");
        sb2.append(this.f3420a);
        sb2.append(", build=");
        sb2.append(this.f3421b);
        sb2.append(", sha256=");
        sb2.append(this.f3422c);
        sb2.append(", md5=");
        sb2.append(this.f3423d);
        sb2.append(", size=");
        return s.f0.p(sb2, this.f3424e, ')');
    }
}
