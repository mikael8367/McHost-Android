package a8;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f306a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f307b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f308c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f309d;

    public l(int i4, int i10, double d10, boolean z2) {
        this.f306a = i4;
        this.f307b = i10;
        this.f308c = d10;
        this.f309d = z2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof l) {
            l lVar = (l) obj;
            if (this.f306a == lVar.f306a && this.f307b == lVar.f307b && Double.doubleToLongBits(this.f308c) == Double.doubleToLongBits(lVar.f308c) && this.f309d == lVar.f309d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        double d10 = this.f308c;
        return ((((int) (Double.doubleToLongBits(d10) ^ (Double.doubleToLongBits(d10) >>> 32))) ^ ((((this.f306a ^ 1000003) * 1000003) ^ this.f307b) * 1000003)) * 1000003) ^ (true != this.f309d ? 1237 : 1231);
    }

    public final String toString() {
        int i4 = this.f306a;
        int length = String.valueOf(i4).length();
        int i10 = this.f307b;
        int length2 = String.valueOf(i10).length();
        double d10 = this.f308c;
        int length3 = String.valueOf(d10).length();
        boolean z2 = this.f309d;
        StringBuilder sb2 = new StringBuilder(length + 44 + length2 + 20 + length3 + 25 + String.valueOf(z2).length() + 1);
        a4.a.t(sb2, "PingStrategy{maxAttempts=", i4, ", initialBackoffMs=", i10);
        sb2.append(", backoffMultiplier=");
        sb2.append(d10);
        sb2.append(", bufferAfterMaxAttempts=");
        sb2.append(z2);
        sb2.append("}");
        return sb2.toString();
    }
}
