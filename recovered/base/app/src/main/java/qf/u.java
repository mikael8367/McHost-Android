package qf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f31028a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f31029b;

    public u(int i4, long j) {
        this.f31028a = i4;
        this.f31029b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return this.f31028a == uVar.f31028a && this.f31029b == uVar.f31029b;
    }

    public final int hashCode() {
        return Long.hashCode(this.f31029b) + (Integer.hashCode(this.f31028a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CpuCoreInfo(id=");
        sb2.append(this.f31028a);
        sb2.append(", capacity=");
        return s.f0.p(sb2, this.f31029b, ')');
    }
}
