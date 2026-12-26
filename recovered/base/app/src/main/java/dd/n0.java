package dd;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n0 {
    public static final m0 Companion = new m0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19654a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19655b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f19656c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f19657d;

    public /* synthetic */ n0(int i4, String str, String str2, int i10, long j) {
        if (15 != (i4 & 15)) {
            jh.k.a(i4, 15, l0.f19647a.i());
            throw null;
        }
        this.f19654a = str;
        this.f19655b = str2;
        this.f19656c = i10;
        this.f19657d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n0)) {
            return false;
        }
        n0 n0Var = (n0) obj;
        return kotlin.jvm.internal.m.a(this.f19654a, n0Var.f19654a) && kotlin.jvm.internal.m.a(this.f19655b, n0Var.f19655b) && this.f19656c == n0Var.f19656c && this.f19657d == n0Var.f19657d;
    }

    public final int hashCode() {
        return Long.hashCode(this.f19657d) + com.google.android.recaptcha.internal.a.u(this.f19656c, com.google.android.recaptcha.internal.a.d(this.f19654a.hashCode() * 31, 31, this.f19655b), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SessionDetails(sessionId=");
        sb2.append(this.f19654a);
        sb2.append(", firstSessionId=");
        sb2.append(this.f19655b);
        sb2.append(", sessionIndex=");
        sb2.append(this.f19656c);
        sb2.append(", sessionStartTimestampUs=");
        return s.f0.p(sb2, this.f19657d, ')');
    }

    public n0(int i4, long j, String str, String str2) {
        this.f19654a = str;
        this.f19655b = str2;
        this.f19656c = i4;
        this.f19657d = j;
    }
}
