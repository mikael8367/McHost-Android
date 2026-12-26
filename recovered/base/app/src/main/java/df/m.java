package df;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f20028a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f20029b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f20030c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f20031d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f20032e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f20033f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f20034g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f20035h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f20036i;

    public m(String publicAddress, int i4, int i10, String str, String str2, String protocol, String str3, int i11, String str4) {
        kotlin.jvm.internal.m.f(publicAddress, "publicAddress");
        kotlin.jvm.internal.m.f(protocol, "protocol");
        this.f20028a = publicAddress;
        this.f20029b = i4;
        this.f20030c = i10;
        this.f20031d = str;
        this.f20032e = str2;
        this.f20033f = protocol;
        this.f20034g = str3;
        this.f20035h = i11;
        this.f20036i = str4;
    }

    public final int a() {
        return this.f20029b;
    }

    public final int b() {
        return this.f20035h;
    }

    public final String c() {
        return this.f20033f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return kotlin.jvm.internal.m.a(this.f20028a, mVar.f20028a) && this.f20029b == mVar.f20029b && this.f20030c == mVar.f20030c && this.f20031d.equals(mVar.f20031d) && this.f20032e.equals(mVar.f20032e) && kotlin.jvm.internal.m.a(this.f20033f, mVar.f20033f) && this.f20034g.equals(mVar.f20034g) && this.f20035h == mVar.f20035h && this.f20036i.equals(mVar.f20036i);
    }

    public final int hashCode() {
        return this.f20036i.hashCode() + com.google.android.recaptcha.internal.a.u(this.f20035h, com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.u(this.f20030c, com.google.android.recaptcha.internal.a.u(this.f20029b, this.f20028a.hashCode() * 31, 31), 31), 31, this.f20031d), 31, this.f20032e), 31, this.f20033f), 31, this.f20034g), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Mapping(publicAddress=");
        sb2.append(this.f20028a);
        sb2.append(", externalPort=");
        sb2.append(this.f20029b);
        sb2.append(", internalPort=");
        sb2.append(this.f20030c);
        sb2.append(", controlUrl=");
        sb2.append(this.f20031d);
        sb2.append(", serviceType=");
        sb2.append(this.f20032e);
        sb2.append(", protocol=");
        sb2.append(this.f20033f);
        sb2.append(", internalClient=");
        sb2.append(this.f20034g);
        sb2.append(", leaseSeconds=");
        sb2.append(this.f20035h);
        sb2.append(", router=");
        return l.c.m(sb2, this.f20036i, ')');
    }
}
