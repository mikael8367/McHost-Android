package qf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class q4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f30962a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f30963b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f30964c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f30965d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f30966e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f30967f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f30968g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f30969h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f30970i;

    public q4(String str, int i4, int i10, int i11, int i12, int i13, long j, long j10, int i14) {
        this.f30962a = str;
        this.f30963b = i4;
        this.f30964c = i10;
        this.f30965d = i11;
        this.f30966e = i12;
        this.f30967f = i13;
        this.f30968g = j;
        this.f30969h = j10;
        this.f30970i = i14;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q4)) {
            return false;
        }
        q4 q4Var = (q4) obj;
        return kotlin.jvm.internal.m.a(this.f30962a, q4Var.f30962a) && this.f30963b == q4Var.f30963b && this.f30964c == q4Var.f30964c && this.f30965d == q4Var.f30965d && this.f30966e == q4Var.f30966e && this.f30967f == q4Var.f30967f && this.f30968g == q4Var.f30968g && this.f30969h == q4Var.f30969h && this.f30970i == q4Var.f30970i;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f30970i) + s.f0.g(s.f0.g(com.google.android.recaptcha.internal.a.u(this.f30967f, com.google.android.recaptcha.internal.a.u(this.f30966e, com.google.android.recaptcha.internal.a.u(this.f30965d, com.google.android.recaptcha.internal.a.u(this.f30964c, com.google.android.recaptcha.internal.a.u(this.f30963b, this.f30962a.hashCode() * 31, 31), 31), 31), 31), 31), this.f30968g, 31), this.f30969h, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ReferralInfo(code=");
        sb2.append(this.f30962a);
        sb2.append(", invited=");
        sb2.append(this.f30963b);
        sb2.append(", pending=");
        sb2.append(this.f30964c);
        sb2.append(", monthRewarded=");
        sb2.append(this.f30965d);
        sb2.append(", monthlyLimit=");
        sb2.append(this.f30966e);
        sb2.append(", premiumRewards=");
        sb2.append(this.f30967f);
        sb2.append(", bonusSeconds=");
        sb2.append(this.f30968g);
        sb2.append(", playSeconds=");
        sb2.append(this.f30969h);
        sb2.append(", premiumDays=");
        return com.google.android.recaptcha.internal.a.n(sb2, this.f30970i, ')');
    }
}
