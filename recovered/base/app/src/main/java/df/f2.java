package df;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class f2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final xe.i f19851a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f19852b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f19853c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f19854d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f19855e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f19856f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Integer f19857g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f19858h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f19859i;
    public final String j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final List f19860k;

    public f2(xe.i state, int i4, boolean z2, String bootStatus, float f10, long j, Integer num, String str, long j10, String str2, List list) {
        kotlin.jvm.internal.m.f(state, "state");
        kotlin.jvm.internal.m.f(bootStatus, "bootStatus");
        this.f19851a = state;
        this.f19852b = i4;
        this.f19853c = z2;
        this.f19854d = bootStatus;
        this.f19855e = f10;
        this.f19856f = j;
        this.f19857g = num;
        this.f19858h = str;
        this.f19859i = j10;
        this.j = str2;
        this.f19860k = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f2)) {
            return false;
        }
        f2 f2Var = (f2) obj;
        return this.f19851a == f2Var.f19851a && this.f19852b == f2Var.f19852b && this.f19853c == f2Var.f19853c && kotlin.jvm.internal.m.a(this.f19854d, f2Var.f19854d) && Float.compare(this.f19855e, f2Var.f19855e) == 0 && this.f19856f == f2Var.f19856f && kotlin.jvm.internal.m.a(this.f19857g, f2Var.f19857g) && kotlin.jvm.internal.m.a(this.f19858h, f2Var.f19858h) && this.f19859i == f2Var.f19859i && kotlin.jvm.internal.m.a(this.j, f2Var.j) && kotlin.jvm.internal.m.a(this.f19860k, f2Var.f19860k);
    }

    public final int hashCode() {
        int iG = s.f0.g(s.f0.d(this.f19855e, com.google.android.recaptcha.internal.a.d(s.f0.f(com.google.android.recaptcha.internal.a.u(this.f19852b, this.f19851a.hashCode() * 31, 31), 31, this.f19853c), 31, this.f19854d), 31), this.f19856f, 31);
        Integer num = this.f19857g;
        int iHashCode = (iG + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.f19858h;
        int iG2 = s.f0.g((iHashCode + (str == null ? 0 : str.hashCode())) * 31, this.f19859i, 31);
        String str2 = this.j;
        return this.f19860k.hashCode() + ((iG2 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "ServerProcessDiagnostics(state=" + this.f19851a + ", pid=" + this.f19852b + ", processAlive=" + this.f19853c + ", bootStatus=" + this.f19854d + ", bootProgress=" + this.f19855e + ", launchStartedAtMs=" + this.f19856f + ", lastExitCode=" + this.f19857g + ", lastExitMessage=" + this.f19858h + ", lastExitAtMs=" + this.f19859i + ", crashHint=" + this.j + ", recentLogs=" + this.f19860k + ')';
    }
}
