package z7;

import com.unity3d.ads.metadata.MediationMetaData;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f37027a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f37028b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f37029c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final double f37030d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f37031e;

    public n(String str, double d10, double d11, double d12, int i4) {
        this.f37027a = str;
        this.f37029c = d10;
        this.f37028b = d11;
        this.f37030d = d12;
        this.f37031e = i4;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return w8.z.l(this.f37027a, nVar.f37027a) && this.f37028b == nVar.f37028b && this.f37029c == nVar.f37029c && this.f37031e == nVar.f37031e && Double.compare(this.f37030d, nVar.f37030d) == 0;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f37027a, Double.valueOf(this.f37028b), Double.valueOf(this.f37029c), Double.valueOf(this.f37030d), Integer.valueOf(this.f37031e)});
    }

    public final String toString() {
        s1.v vVar = new s1.v(this);
        vVar.a(this.f37027a, MediationMetaData.KEY_NAME);
        vVar.a(Double.valueOf(this.f37029c), "minBound");
        vVar.a(Double.valueOf(this.f37028b), "maxBound");
        vVar.a(Double.valueOf(this.f37030d), "percent");
        vVar.a(Integer.valueOf(this.f37031e), "count");
        return vVar.toString();
    }
}
