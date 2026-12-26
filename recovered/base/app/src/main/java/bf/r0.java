package bf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2688b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f2689c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f2690d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f2691e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f2692f;

    public r0(String localId, String remoteId, String owner, boolean z2, long j, boolean z8) {
        kotlin.jvm.internal.m.f(localId, "localId");
        kotlin.jvm.internal.m.f(remoteId, "remoteId");
        kotlin.jvm.internal.m.f(owner, "owner");
        this.f2687a = localId;
        this.f2688b = remoteId;
        this.f2689c = owner;
        this.f2690d = z2;
        this.f2691e = j;
        this.f2692f = z8;
    }

    public final String a() {
        return this.f2689c;
    }

    public final String b() {
        return this.f2688b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r0)) {
            return false;
        }
        r0 r0Var = (r0) obj;
        return kotlin.jvm.internal.m.a(this.f2687a, r0Var.f2687a) && kotlin.jvm.internal.m.a(this.f2688b, r0Var.f2688b) && kotlin.jvm.internal.m.a(this.f2689c, r0Var.f2689c) && this.f2690d == r0Var.f2690d && this.f2691e == r0Var.f2691e && this.f2692f == r0Var.f2692f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f2692f) + s.f0.g(s.f0.f(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(this.f2687a.hashCode() * 31, 31, this.f2688b), 31, this.f2689c), 31, this.f2690d), this.f2691e, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RemoteBinding(localId=");
        sb2.append(this.f2687a);
        sb2.append(", remoteId=");
        sb2.append(this.f2688b);
        sb2.append(", owner=");
        sb2.append(this.f2689c);
        sb2.append(", enabled=");
        sb2.append(this.f2690d);
        sb2.append(", generation=");
        sb2.append(this.f2691e);
        sb2.append(", deleted=");
        return l.c.o(sb2, this.f2692f, ')');
    }
}
