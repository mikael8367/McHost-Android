package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class h4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3846a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3847b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3848c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f3849d;

    public h4(int i4, long j, String str, String str2) {
        this.f3846a = str;
        this.f3847b = str2;
        this.f3848c = i4;
        this.f3849d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h4)) {
            return false;
        }
        h4 h4Var = (h4) obj;
        return kotlin.jvm.internal.m.a(this.f3846a, h4Var.f3846a) && kotlin.jvm.internal.m.a(this.f3847b, h4Var.f3847b) && this.f3848c == h4Var.f3848c && this.f3849d == h4Var.f3849d;
    }

    public final int hashCode() {
        String str = this.f3846a;
        return Long.hashCode(this.f3849d) + com.google.android.recaptcha.internal.a.u(this.f3848c, com.google.android.recaptcha.internal.a.d((str == null ? 0 : str.hashCode()) * 31, 31, this.f3847b), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Scan(requiredClass=");
        sb2.append(this.f3846a);
        sb2.append(", reason=");
        sb2.append(this.f3847b);
        sb2.append(", classes=");
        sb2.append(this.f3848c);
        sb2.append(", expandedBytes=");
        return s.f0.p(sb2, this.f3849d, ')');
    }
}
