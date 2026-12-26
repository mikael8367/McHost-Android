package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class p3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4555a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4556b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4557c;

    public p3(int i4, int i10, int i11) {
        this.f4555a = i4;
        this.f4556b = i10;
        this.f4557c = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p3)) {
            return false;
        }
        p3 p3Var = (p3) obj;
        return this.f4555a == p3Var.f4555a && this.f4556b == p3Var.f4556b && this.f4557c == p3Var.f4557c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f4557c) + com.google.android.recaptcha.internal.a.u(this.f4556b, Integer.hashCode(this.f4555a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Pruned(kept=");
        sb2.append(this.f4555a);
        sb2.append(", removed=");
        sb2.append(this.f4556b);
        sb2.append(", failed=");
        return com.google.android.recaptcha.internal.a.n(sb2, this.f4557c, ')');
    }
}
