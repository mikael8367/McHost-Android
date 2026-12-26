package qf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f30528a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f30529b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f30530c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f30531d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f30532e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f30533f;

    public b1(String str, boolean z2, String productId, long j, boolean z8, boolean z10) {
        kotlin.jvm.internal.m.f(productId, "productId");
        this.f30528a = str;
        this.f30529b = z2;
        this.f30530c = productId;
        this.f30531d = j;
        this.f30532e = z8;
        this.f30533f = z10;
    }

    public static b1 a(b1 b1Var, long j, int i4) {
        String token = b1Var.f30528a;
        boolean z2 = b1Var.f30529b;
        String productId = b1Var.f30530c;
        if ((i4 & 8) != 0) {
            j = b1Var.f30531d;
        }
        long j10 = j;
        boolean z8 = (i4 & 32) != 0 ? b1Var.f30533f : true;
        b1Var.getClass();
        kotlin.jvm.internal.m.f(token, "token");
        kotlin.jvm.internal.m.f(productId, "productId");
        return new b1(token, z2, productId, j10, true, z8);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b1)) {
            return false;
        }
        b1 b1Var = (b1) obj;
        return kotlin.jvm.internal.m.a(this.f30528a, b1Var.f30528a) && this.f30529b == b1Var.f30529b && kotlin.jvm.internal.m.a(this.f30530c, b1Var.f30530c) && this.f30531d == b1Var.f30531d && this.f30532e == b1Var.f30532e && this.f30533f == b1Var.f30533f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f30533f) + s.f0.f(s.f0.g(com.google.android.recaptcha.internal.a.d(s.f0.f(this.f30528a.hashCode() * 31, 31, this.f30529b), 31, this.f30530c), this.f30531d, 31), 31, this.f30532e);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PendingPurchase(token=");
        sb2.append(this.f30528a);
        sb2.append(", oneTime=");
        sb2.append(this.f30529b);
        sb2.append(", productId=");
        sb2.append(this.f30530c);
        sb2.append(", firstSeenMs=");
        sb2.append(this.f30531d);
        sb2.append(", serverAnswered=");
        sb2.append(this.f30532e);
        sb2.append(", refused=");
        return l.c.o(sb2, this.f30533f, ')');
    }
}
