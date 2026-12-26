package ia;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f23712a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f23713b;

    public l(int i4, long j) {
        this.f23712a = i4;
        this.f23713b = j;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f23712a == lVar.f23712a && this.f23713b == lVar.f23713b;
    }

    public final int hashCode() {
        long j = this.f23713b;
        return ((int) ((j >>> 32) ^ j)) ^ ((this.f23712a ^ 1000003) * 1000003);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("EventRecord{eventType=");
        sb2.append(this.f23712a);
        sb2.append(", eventTimestamp=");
        return a4.a.g(this.f23713b, "}", sb2);
    }
}
