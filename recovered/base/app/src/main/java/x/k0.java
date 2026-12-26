package x;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f35207a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f35208b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f35209c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f35210d;

    public k0(int i4, int i10, int i11, int i12) {
        this.f35207a = i4;
        this.f35208b = i10;
        this.f35209c = i11;
        this.f35210d = i12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k0)) {
            return false;
        }
        k0 k0Var = (k0) obj;
        return this.f35207a == k0Var.f35207a && this.f35208b == k0Var.f35208b && this.f35209c == k0Var.f35209c && this.f35210d == k0Var.f35210d;
    }

    public final int hashCode() {
        return (((((this.f35207a * 31) + this.f35208b) * 31) + this.f35209c) * 31) + this.f35210d;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("InsetsValues(left=");
        sb2.append(this.f35207a);
        sb2.append(", top=");
        sb2.append(this.f35208b);
        sb2.append(", right=");
        sb2.append(this.f35209c);
        sb2.append(", bottom=");
        return com.google.android.recaptcha.internal.a.n(sb2, this.f35210d, ')');
    }
}
