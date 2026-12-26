package qf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class d3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f30583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f30584b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f30585c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f30586d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f30587e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f30588f;

    public d3(String str, String str2, long j, int i4, String str3, String str4) {
        this.f30583a = str;
        this.f30584b = str2;
        this.f30585c = j;
        this.f30586d = i4;
        this.f30587e = str3;
        this.f30588f = str4;
    }

    public final int a() {
        return this.f30586d;
    }

    public final boolean b() {
        return kotlin.jvm.internal.m.a(this.f30583a, "P1Y");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d3)) {
            return false;
        }
        d3 d3Var = (d3) obj;
        return kotlin.jvm.internal.m.a(this.f30583a, d3Var.f30583a) && kotlin.jvm.internal.m.a(this.f30584b, d3Var.f30584b) && this.f30585c == d3Var.f30585c && this.f30586d == d3Var.f30586d && kotlin.jvm.internal.m.a(this.f30587e, d3Var.f30587e) && kotlin.jvm.internal.m.a(this.f30588f, d3Var.f30588f);
    }

    public final int hashCode() {
        return this.f30588f.hashCode() + com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.u(this.f30586d, s.f0.g(com.google.android.recaptcha.internal.a.d(this.f30583a.hashCode() * 31, 31, this.f30584b), this.f30585c, 31), 31), 31, this.f30587e);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PremiumPlan(period=");
        sb2.append(this.f30583a);
        sb2.append(", price=");
        sb2.append(this.f30584b);
        sb2.append(", priceMicros=");
        sb2.append(this.f30585c);
        sb2.append(", freeTrialDays=");
        sb2.append(this.f30586d);
        sb2.append(", offerToken=");
        sb2.append(this.f30587e);
        sb2.append(", currency=");
        return l.c.m(sb2, this.f30588f, ')');
    }
}
