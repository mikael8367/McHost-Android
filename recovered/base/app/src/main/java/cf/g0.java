package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f3737a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3738b;

    public g0(int i4, long j) {
        this.f3737a = j;
        this.f3738b = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        return this.f3737a == g0Var.f3737a && this.f3738b == g0Var.f3738b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f3738b) + (Long.hashCode(this.f3737a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CfDependency(modId=");
        sb2.append(this.f3737a);
        sb2.append(", relationType=");
        return com.google.android.recaptcha.internal.a.n(sb2, this.f3738b, ')');
    }
}
