package j7;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f24873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f24874b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set f24875c;

    public b(long j, long j10, Set set) {
        this.f24873a = j;
        this.f24874b = j10;
        this.f24875c = set;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.f24873a == bVar.f24873a && this.f24874b == bVar.f24874b && this.f24875c.equals(bVar.f24875c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.f24873a;
        int i4 = (((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003;
        long j10 = this.f24874b;
        return ((i4 ^ ((int) ((j10 >>> 32) ^ j10))) * 1000003) ^ this.f24875c.hashCode();
    }

    public final String toString() {
        return "ConfigValue{delta=" + this.f24873a + ", maxAllowedDelay=" + this.f24874b + ", flags=" + this.f24875c + "}";
    }
}
