package qf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class j5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f30758a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f30759b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f30760c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f30761d;

    public j5(int i4, int i10, long j, long j10) {
        this.f30758a = i4;
        this.f30759b = i10;
        this.f30760c = j;
        this.f30761d = j10;
    }

    public final int a() {
        return this.f30758a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j5)) {
            return false;
        }
        j5 j5Var = (j5) obj;
        return this.f30758a == j5Var.f30758a && this.f30759b == j5Var.f30759b && this.f30760c == j5Var.f30760c && this.f30761d == j5Var.f30761d;
    }

    public final int hashCode() {
        return Long.hashCode(this.f30761d) + s.f0.g(com.google.android.recaptcha.internal.a.u(this.f30759b, Integer.hashCode(this.f30758a) * 31, 31), this.f30760c, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ServerMemoryProfile(maxHeapMb=");
        sb2.append(this.f30758a);
        sb2.append(", initialHeapMb=");
        sb2.append(this.f30759b);
        sb2.append(", availableMemoryMb=");
        sb2.append(this.f30760c);
        sb2.append(", totalMemoryMb=");
        return s.f0.p(sb2, this.f30761d, ')');
    }
}
