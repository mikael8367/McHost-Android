package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y0 f4957a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4958b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f4959c;

    public u0(y0 y0Var, String message, boolean z2) {
        kotlin.jvm.internal.m.f(message, "message");
        this.f4957a = y0Var;
        this.f4958b = message;
        this.f4959c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u0)) {
            return false;
        }
        u0 u0Var = (u0) obj;
        return this.f4957a == u0Var.f4957a && kotlin.jvm.internal.m.a(this.f4958b, u0Var.f4958b) && this.f4959c == u0Var.f4959c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f4959c) + com.google.android.recaptcha.internal.a.d(this.f4957a.hashCode() * 31, 31, this.f4958b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CompatibilityIssue(code=");
        sb2.append(this.f4957a);
        sb2.append(", message=");
        sb2.append(this.f4958b);
        sb2.append(", blocking=");
        return l.c.o(sb2, this.f4959c, ')');
    }
}
