package kb;

import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f25811a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f25812b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f25813c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f25814d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f25815e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f25816f;

    public r1(int i4, int i10, long j, long j10, boolean z2, int i11) {
        String str = Build.MODEL;
        String str2 = Build.MANUFACTURER;
        String str3 = Build.PRODUCT;
        this.f25811a = i4;
        if (str == null) {
            throw new NullPointerException("Null model");
        }
        this.f25812b = i10;
        this.f25813c = j;
        this.f25814d = j10;
        this.f25815e = z2;
        this.f25816f = i11;
        if (str2 == null) {
            throw new NullPointerException("Null manufacturer");
        }
        if (str3 == null) {
            throw new NullPointerException("Null modelClass");
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof r1)) {
            return false;
        }
        r1 r1Var = (r1) obj;
        if (this.f25811a != r1Var.f25811a) {
            return false;
        }
        String str = Build.MODEL;
        if (!str.equals(str) || this.f25812b != r1Var.f25812b || this.f25813c != r1Var.f25813c || this.f25814d != r1Var.f25814d || this.f25815e != r1Var.f25815e || this.f25816f != r1Var.f25816f) {
            return false;
        }
        String str2 = Build.MANUFACTURER;
        if (!str2.equals(str2)) {
            return false;
        }
        String str3 = Build.PRODUCT;
        return str3.equals(str3);
    }

    public final int hashCode() {
        int iHashCode = (((((this.f25811a ^ 1000003) * 1000003) ^ Build.MODEL.hashCode()) * 1000003) ^ this.f25812b) * 1000003;
        long j = this.f25813c;
        int i4 = (iHashCode ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        long j10 = this.f25814d;
        return ((((((((i4 ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003) ^ (this.f25815e ? 1231 : 1237)) * 1000003) ^ this.f25816f) * 1000003) ^ Build.MANUFACTURER.hashCode()) * 1000003) ^ Build.PRODUCT.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DeviceData{arch=");
        sb2.append(this.f25811a);
        sb2.append(", model=");
        sb2.append(Build.MODEL);
        sb2.append(", availableProcessors=");
        sb2.append(this.f25812b);
        sb2.append(", totalRam=");
        sb2.append(this.f25813c);
        sb2.append(", diskSpace=");
        sb2.append(this.f25814d);
        sb2.append(", isEmulator=");
        sb2.append(this.f25815e);
        sb2.append(", state=");
        sb2.append(this.f25816f);
        sb2.append(", manufacturer=");
        sb2.append(Build.MANUFACTURER);
        sb2.append(", modelClass=");
        return l.c.n(sb2, Build.PRODUCT, "}");
    }
}
