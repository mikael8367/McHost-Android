package ra;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f31517a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f31518b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f31519c;

    public a(long j, long j10, long j11) {
        this.f31517a = j;
        this.f31518b = j10;
        this.f31519c = j11;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f31517a == aVar.f31517a && this.f31518b == aVar.f31518b && this.f31519c == aVar.f31519c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.f31517a;
        long j10 = this.f31518b;
        int i4 = (((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        long j11 = this.f31519c;
        return i4 ^ ((int) ((j11 >>> 32) ^ j11));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("StartupTime{epochMillis=");
        sb2.append(this.f31517a);
        sb2.append(", elapsedRealtime=");
        sb2.append(this.f31518b);
        sb2.append(", uptimeMillis=");
        return a4.a.g(this.f31519c, "}", sb2);
    }
}
