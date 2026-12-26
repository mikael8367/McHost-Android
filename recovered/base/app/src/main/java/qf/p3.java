package qf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class p3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f30927a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f30928b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f30929c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f30930d;

    public p3(int i4, long j, String tokenHash, String period) {
        kotlin.jvm.internal.m.f(tokenHash, "tokenHash");
        kotlin.jvm.internal.m.f(period, "period");
        this.f30927a = tokenHash;
        this.f30928b = j;
        this.f30929c = i4;
        this.f30930d = period;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p3)) {
            return false;
        }
        p3 p3Var = (p3) obj;
        return kotlin.jvm.internal.m.a(this.f30927a, p3Var.f30927a) && this.f30928b == p3Var.f30928b && this.f30929c == p3Var.f30929c && kotlin.jvm.internal.m.a(this.f30930d, p3Var.f30930d);
    }

    public final int hashCode() {
        return this.f30930d.hashCode() + com.google.android.recaptcha.internal.a.u(this.f30929c, s.f0.g(this.f30927a.hashCode() * 31, this.f30928b, 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PremiumTrialRecord(tokenHash=");
        sb2.append(this.f30927a);
        sb2.append(", startedAtMs=");
        sb2.append(this.f30928b);
        sb2.append(", trialDays=");
        sb2.append(this.f30929c);
        sb2.append(", period=");
        return l.c.m(sb2, this.f30930d, ')');
    }
}
