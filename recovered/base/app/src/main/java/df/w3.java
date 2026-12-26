package df;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class w3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final xe.l f20262a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f20263b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f20264c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f20265d;

    public w3(xe.l lVar, String publicAddress, Integer num, String logMessage) {
        kotlin.jvm.internal.m.f(publicAddress, "publicAddress");
        kotlin.jvm.internal.m.f(logMessage, "logMessage");
        this.f20262a = lVar;
        this.f20263b = publicAddress;
        this.f20264c = num;
        this.f20265d = logMessage;
    }

    public final Integer a() {
        return this.f20264c;
    }

    public final String b() {
        return this.f20265d;
    }

    public final String c() {
        return this.f20263b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w3)) {
            return false;
        }
        w3 w3Var = (w3) obj;
        return kotlin.jvm.internal.m.a(this.f20262a, w3Var.f20262a) && kotlin.jvm.internal.m.a(this.f20263b, w3Var.f20263b) && kotlin.jvm.internal.m.a(this.f20264c, w3Var.f20264c) && kotlin.jvm.internal.m.a(this.f20265d, w3Var.f20265d);
    }

    public final int hashCode() {
        int iD = com.google.android.recaptcha.internal.a.d(this.f20262a.f36006a.hashCode() * 31, 31, this.f20263b);
        Integer num = this.f20264c;
        return this.f20265d.hashCode() + ((iD + (num == null ? 0 : num.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DirectNetworkRoute(route=");
        sb2.append(this.f20262a);
        sb2.append(", publicAddress=");
        sb2.append(this.f20263b);
        sb2.append(", latencyMs=");
        sb2.append(this.f20264c);
        sb2.append(", logMessage=");
        return l.c.m(sb2, this.f20265d, ')');
    }
}
