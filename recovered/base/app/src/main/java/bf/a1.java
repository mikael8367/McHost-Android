package bf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2328a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2329b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f2330c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f2331d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f2332e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f2333f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f2334g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f2335h;

    public a1(String id2, String serverId, String actor, String action, long j, String status, String result, String str) {
        kotlin.jvm.internal.m.f(id2, "id");
        kotlin.jvm.internal.m.f(serverId, "serverId");
        kotlin.jvm.internal.m.f(actor, "actor");
        kotlin.jvm.internal.m.f(action, "action");
        kotlin.jvm.internal.m.f(status, "status");
        kotlin.jvm.internal.m.f(result, "result");
        this.f2328a = id2;
        this.f2329b = serverId;
        this.f2330c = actor;
        this.f2331d = action;
        this.f2332e = j;
        this.f2333f = status;
        this.f2334g = result;
        this.f2335h = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a1)) {
            return false;
        }
        a1 a1Var = (a1) obj;
        return kotlin.jvm.internal.m.a(this.f2328a, a1Var.f2328a) && kotlin.jvm.internal.m.a(this.f2329b, a1Var.f2329b) && kotlin.jvm.internal.m.a(this.f2330c, a1Var.f2330c) && kotlin.jvm.internal.m.a(this.f2331d, a1Var.f2331d) && this.f2332e == a1Var.f2332e && kotlin.jvm.internal.m.a(this.f2333f, a1Var.f2333f) && kotlin.jvm.internal.m.a(this.f2334g, a1Var.f2334g) && kotlin.jvm.internal.m.a(this.f2335h, a1Var.f2335h);
    }

    public final int hashCode() {
        int iD = com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(s.f0.g(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(this.f2328a.hashCode() * 31, 31, this.f2329b), 31, this.f2330c), 31, this.f2331d), this.f2332e, 31), 31, this.f2333f), 31, this.f2334g);
        String str = this.f2335h;
        return iD + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RemoteExecution(id=");
        sb2.append(this.f2328a);
        sb2.append(", serverId=");
        sb2.append(this.f2329b);
        sb2.append(", actor=");
        sb2.append(this.f2330c);
        sb2.append(", action=");
        sb2.append(this.f2331d);
        sb2.append(", created=");
        sb2.append(this.f2332e);
        sb2.append(", status=");
        sb2.append(this.f2333f);
        sb2.append(", result=");
        sb2.append(this.f2334g);
        sb2.append(", console=");
        return l.c.m(sb2, this.f2335h, ')');
    }

    public /* synthetic */ a1(String str, String str2, String str3, String str4, long j, String str5) {
        this(str, str2, str3, str4, j, "CLAIMED", "", str5);
    }
}
