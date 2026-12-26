package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class x7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w7 f5250a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5251b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5252c;

    public x7(w7 w7Var, int i4, int i10) {
        this.f5250a = w7Var;
        this.f5251b = i4;
        this.f5252c = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x7)) {
            return false;
        }
        x7 x7Var = (x7) obj;
        return this.f5250a == x7Var.f5250a && this.f5251b == x7Var.f5251b && this.f5252c == x7Var.f5252c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f5252c) + com.google.android.recaptcha.internal.a.u(this.f5251b, this.f5250a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Result(fit=");
        sb2.append(this.f5250a);
        sb2.append(", neededMb=");
        sb2.append(this.f5251b);
        sb2.append(", heapMb=");
        return com.google.android.recaptcha.internal.a.n(sb2, this.f5252c, ')');
    }
}
