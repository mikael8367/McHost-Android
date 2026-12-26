package qf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class k5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f30783a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f30784b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f30785c;

    public k5(int i4, int i10, int i11) {
        this.f30783a = i4;
        this.f30784b = i10;
        this.f30785c = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k5)) {
            return false;
        }
        k5 k5Var = (k5) obj;
        return this.f30783a == k5Var.f30783a && this.f30784b == k5Var.f30784b && this.f30785c == k5Var.f30785c && Float.compare(0.7f, 0.7f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(0.7f) + com.google.android.recaptcha.internal.a.u(this.f30785c, com.google.android.recaptcha.internal.a.u(this.f30784b, Integer.hashCode(this.f30783a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ServerPerformanceProfile(viewDistance=");
        sb2.append(this.f30783a);
        sb2.append(", simulationDistance=");
        sb2.append(this.f30784b);
        sb2.append(", maxPlayers=");
        return l.c.f(this.f30785c, ", recommendedMemoryPercentage=0.7)", sb2);
    }
}
