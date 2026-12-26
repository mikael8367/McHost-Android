package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class y1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f5319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f5320b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f5321c;

    public y1(long j, long j10, boolean z2) {
        this.f5319a = j;
        this.f5320b = j10;
        this.f5321c = z2;
    }

    public final long a() {
        return this.f5319a;
    }

    public final boolean b() {
        return this.f5321c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y1)) {
            return false;
        }
        y1 y1Var = (y1) obj;
        return this.f5319a == y1Var.f5319a && this.f5320b == y1Var.f5320b && this.f5321c == y1Var.f5321c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f5321c) + s.f0.g(Long.hashCode(this.f5319a) * 31, this.f5320b, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Entry(projectId=");
        sb2.append(this.f5319a);
        sb2.append(", fileId=");
        sb2.append(this.f5320b);
        sb2.append(", required=");
        return l.c.o(sb2, this.f5321c, ')');
    }
}
