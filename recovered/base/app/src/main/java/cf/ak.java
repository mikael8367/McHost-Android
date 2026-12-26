package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class ak {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f3258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f3259b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f3260c;

    public ak(long j, long j10, long j11) {
        this.f3258a = j;
        this.f3259b = j10;
        this.f3260c = j11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ak)) {
            return false;
        }
        ak akVar = (ak) obj;
        return this.f3258a == akVar.f3258a && this.f3259b == akVar.f3259b && this.f3260c == akVar.f3260c;
    }

    public final int hashCode() {
        return Long.hashCode(this.f3260c) + s.f0.g(Long.hashCode(this.f3258a) * 31, this.f3259b, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Patch(offset=");
        sb2.append(this.f3258a);
        sb2.append(", compressed=");
        sb2.append(this.f3259b);
        sb2.append(", expanded=");
        return s.f0.p(sb2, this.f3260c, ')');
    }
}
