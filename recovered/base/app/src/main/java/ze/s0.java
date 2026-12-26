package ze;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l0 f37448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Integer f37449b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f37450c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f37451d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f37452e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f37453f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f37454g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f37455h;

    public s0(l0 l0Var, Integer num, long j, int i4, long j10, boolean z2, int i10, boolean z8) {
        this.f37448a = l0Var;
        this.f37449b = num;
        this.f37450c = j;
        this.f37451d = i4;
        this.f37452e = j10;
        this.f37453f = z2;
        this.f37454g = i10;
        this.f37455h = z8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s0)) {
            return false;
        }
        s0 s0Var = (s0) obj;
        return this.f37448a.equals(s0Var.f37448a) && kotlin.jvm.internal.m.a(this.f37449b, s0Var.f37449b) && this.f37450c == s0Var.f37450c && this.f37451d == s0Var.f37451d && this.f37452e == s0Var.f37452e && this.f37453f == s0Var.f37453f && this.f37454g == s0Var.f37454g && this.f37455h == s0Var.f37455h;
    }

    public final int hashCode() {
        int iHashCode = this.f37448a.hashCode() * 31;
        Integer num = this.f37449b;
        return Boolean.hashCode(this.f37455h) + com.google.android.recaptcha.internal.a.u(this.f37454g, s.f0.f(s.f0.g(com.google.android.recaptcha.internal.a.u(113, com.google.android.recaptcha.internal.a.u(this.f37451d, s.f0.g((iHashCode + (num == null ? 0 : num.hashCode())) * 31, this.f37450c, 31), 31), 31), this.f37452e, 31), 31, this.f37453f), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Facts(marker=");
        sb2.append(this.f37448a);
        sb2.append(", exitReason=");
        sb2.append(this.f37449b);
        sb2.append(", exitAt=");
        sb2.append(this.f37450c);
        sb2.append(", bootNow=");
        sb2.append(this.f37451d);
        sb2.append(", appNow=113, updatedAt=");
        sb2.append(this.f37452e);
        sb2.append(", firstLaunchOfVersion=");
        sb2.append(this.f37453f);
        sb2.append(", exitStatus=");
        sb2.append(this.f37454g);
        sb2.append(", lmkReported=");
        return l.c.o(sb2, this.f37455h, ')');
    }
}
