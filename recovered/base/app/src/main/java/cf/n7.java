package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class n7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4409a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4410b;

    public n7(int i4, int i10) {
        this.f4409a = i4;
        this.f4410b = i10;
    }

    public final int a() {
        return this.f4409a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n7)) {
            return false;
        }
        n7 n7Var = (n7) obj;
        return this.f4409a == n7Var.f4409a && this.f4410b == n7Var.f4410b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f4410b) + (Integer.hashCode(this.f4409a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Phone(gb=");
        sb2.append(this.f4409a);
        sb2.append(", heapMb=");
        return com.google.android.recaptcha.internal.a.n(sb2, this.f4410b, ')');
    }
}
