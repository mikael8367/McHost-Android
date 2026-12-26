package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5046a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f5047b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f5048c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f5049d;

    public v0(long j, String str, String str2, String str3) {
        this.f5046a = str;
        this.f5047b = j;
        this.f5048c = str2;
        this.f5049d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v0)) {
            return false;
        }
        v0 v0Var = (v0) obj;
        return kotlin.jvm.internal.m.a(this.f5046a, v0Var.f5046a) && this.f5047b == v0Var.f5047b && kotlin.jvm.internal.m.a(this.f5048c, v0Var.f5048c) && kotlin.jvm.internal.m.a(this.f5049d, v0Var.f5049d);
    }

    public final int hashCode() {
        return this.f5049d.hashCode() + com.google.android.recaptcha.internal.a.d(s.f0.g(this.f5046a.hashCode() * 31, this.f5047b, 31), 31, this.f5048c);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Receipt(name=");
        sb2.append(this.f5046a);
        sb2.append(", generatedAt=");
        sb2.append(this.f5047b);
        sb2.append(", sha256=");
        sb2.append(this.f5048c);
        sb2.append(", signature=");
        return l.c.m(sb2, this.f5049d, ')');
    }
}
