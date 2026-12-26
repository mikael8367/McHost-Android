package df;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19755a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19756b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f19757c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f19758d;

    public b(String serverId, String host, int i4, String advertise) {
        kotlin.jvm.internal.m.f(serverId, "serverId");
        kotlin.jvm.internal.m.f(host, "host");
        kotlin.jvm.internal.m.f(advertise, "advertise");
        this.f19755a = serverId;
        this.f19756b = host;
        this.f19757c = i4;
        this.f19758d = advertise;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return kotlin.jvm.internal.m.a(this.f19755a, bVar.f19755a) && kotlin.jvm.internal.m.a(this.f19756b, bVar.f19756b) && this.f19757c == bVar.f19757c && kotlin.jvm.internal.m.a(this.f19758d, bVar.f19758d);
    }

    public final int hashCode() {
        return this.f19758d.hashCode() + com.google.android.recaptcha.internal.a.u(this.f19757c, com.google.android.recaptcha.internal.a.d(this.f19755a.hashCode() * 31, 31, this.f19756b), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BedrockPublicAddress(serverId=");
        sb2.append(this.f19755a);
        sb2.append(", host=");
        sb2.append(this.f19756b);
        sb2.append(", port=");
        sb2.append(this.f19757c);
        sb2.append(", advertise=");
        return l.c.m(sb2, this.f19758d, ')');
    }
}
