package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class z1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5401a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5402b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f5403c;

    public z1(long j, String str, String str2) {
        this.f5401a = str;
        this.f5402b = str2;
        this.f5403c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z1)) {
            return false;
        }
        z1 z1Var = (z1) obj;
        return kotlin.jvm.internal.m.a(this.f5401a, z1Var.f5401a) && kotlin.jvm.internal.m.a(this.f5402b, z1Var.f5402b) && this.f5403c == z1Var.f5403c;
    }

    public final int hashCode() {
        return Long.hashCode(this.f5403c) + com.google.android.recaptcha.internal.a.d(this.f5401a.hashCode() * 31, 31, this.f5402b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Mirror(url=");
        sb2.append(this.f5401a);
        sb2.append(", sha512=");
        sb2.append(this.f5402b);
        sb2.append(", bytes=");
        return s.f0.p(sb2, this.f5403c, ')');
    }
}
