package dd;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19709a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19710b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f19711c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f19712d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k f19713e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f19714f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f19715g;

    public x0(String sessionId, String firstSessionId, int i4, long j, k kVar, String str, String firebaseAuthenticationToken) {
        kotlin.jvm.internal.m.f(sessionId, "sessionId");
        kotlin.jvm.internal.m.f(firstSessionId, "firstSessionId");
        kotlin.jvm.internal.m.f(firebaseAuthenticationToken, "firebaseAuthenticationToken");
        this.f19709a = sessionId;
        this.f19710b = firstSessionId;
        this.f19711c = i4;
        this.f19712d = j;
        this.f19713e = kVar;
        this.f19714f = str;
        this.f19715g = firebaseAuthenticationToken;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x0)) {
            return false;
        }
        x0 x0Var = (x0) obj;
        return kotlin.jvm.internal.m.a(this.f19709a, x0Var.f19709a) && kotlin.jvm.internal.m.a(this.f19710b, x0Var.f19710b) && this.f19711c == x0Var.f19711c && this.f19712d == x0Var.f19712d && kotlin.jvm.internal.m.a(this.f19713e, x0Var.f19713e) && kotlin.jvm.internal.m.a(this.f19714f, x0Var.f19714f) && kotlin.jvm.internal.m.a(this.f19715g, x0Var.f19715g);
    }

    public final int hashCode() {
        return this.f19715g.hashCode() + com.google.android.recaptcha.internal.a.d((this.f19713e.hashCode() + s.f0.g(com.google.android.recaptcha.internal.a.u(this.f19711c, com.google.android.recaptcha.internal.a.d(this.f19709a.hashCode() * 31, 31, this.f19710b), 31), this.f19712d, 31)) * 31, 31, this.f19714f);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SessionInfo(sessionId=");
        sb2.append(this.f19709a);
        sb2.append(", firstSessionId=");
        sb2.append(this.f19710b);
        sb2.append(", sessionIndex=");
        sb2.append(this.f19711c);
        sb2.append(", eventTimestampUs=");
        sb2.append(this.f19712d);
        sb2.append(", dataCollectionStatus=");
        sb2.append(this.f19713e);
        sb2.append(", firebaseInstallationId=");
        sb2.append(this.f19714f);
        sb2.append(", firebaseAuthenticationToken=");
        return l.c.m(sb2, this.f19715g, ')');
    }
}
