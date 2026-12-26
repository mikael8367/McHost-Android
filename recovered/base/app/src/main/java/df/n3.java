package df;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class n3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f20066a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f20067b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f20068c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f20069d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f20070e;

    public n3(boolean z2, long j, boolean z8, boolean z10, boolean z11) {
        this.f20066a = z2;
        this.f20067b = j;
        this.f20068c = z8;
        this.f20069d = z10;
        this.f20070e = z11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n3)) {
            return false;
        }
        n3 n3Var = (n3) obj;
        return this.f20066a == n3Var.f20066a && this.f20067b == n3Var.f20067b && this.f20068c == n3Var.f20068c && this.f20069d == n3Var.f20069d && this.f20070e == n3Var.f20070e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f20070e) + s.f0.f(s.f0.f(s.f0.g(Boolean.hashCode(this.f20066a) * 31, this.f20067b, 31), 31, this.f20068c), 31, this.f20069d);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ServerShutdownPlan(flushBeforeStop=");
        sb2.append(this.f20066a);
        sb2.append(", flushDelayMs=");
        sb2.append(this.f20067b);
        sb2.append(", repeatFlushWhileWaiting=");
        sb2.append(this.f20068c);
        sb2.append(", finalFlushBeforeFallback=");
        sb2.append(this.f20069d);
        sb2.append(", saveBeforeStop=");
        return l.c.o(sb2, this.f20070e, ')');
    }
}
