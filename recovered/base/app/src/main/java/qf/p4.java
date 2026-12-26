package qf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class p4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f30931a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f30932b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f30933c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f30934d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f30935e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f30936f;

    public /* synthetic */ p4(int i4) {
        this(0, 0, 0, (i4 & 8) == 0, (i4 & 16) == 0, (i4 & 32) == 0);
    }

    public static p4 a(p4 p4Var, int i4, int i10, int i11, boolean z2, int i12) {
        if ((i12 & 1) != 0) {
            i4 = p4Var.f30931a;
        }
        int i13 = i4;
        if ((i12 & 2) != 0) {
            i10 = p4Var.f30932b;
        }
        int i14 = i10;
        if ((i12 & 4) != 0) {
            i11 = p4Var.f30933c;
        }
        int i15 = i11;
        boolean z8 = (i12 & 8) != 0 ? p4Var.f30934d : true;
        if ((i12 & 16) != 0) {
            z2 = p4Var.f30935e;
        }
        boolean z10 = p4Var.f30936f;
        p4Var.getClass();
        return new p4(i13, i14, i15, z8, z2, z10);
    }

    public final String b() {
        return "verified=" + this.f30931a + " acknowledged=" + this.f30932b + " delivered=" + this.f30933c + " retry=" + this.f30934d + " outstanding=" + this.f30935e + " busy=" + this.f30936f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p4)) {
            return false;
        }
        p4 p4Var = (p4) obj;
        return this.f30931a == p4Var.f30931a && this.f30932b == p4Var.f30932b && this.f30933c == p4Var.f30933c && this.f30934d == p4Var.f30934d && this.f30935e == p4Var.f30935e && this.f30936f == p4Var.f30936f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f30936f) + s.f0.f(s.f0.f(com.google.android.recaptcha.internal.a.u(this.f30933c, com.google.android.recaptcha.internal.a.u(this.f30932b, Integer.hashCode(this.f30931a) * 31, 31), 31), 31, this.f30934d), 31, this.f30935e);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ReconcileReport(verified=");
        sb2.append(this.f30931a);
        sb2.append(", acknowledged=");
        sb2.append(this.f30932b);
        sb2.append(", delivered=");
        sb2.append(this.f30933c);
        sb2.append(", retryNeeded=");
        sb2.append(this.f30934d);
        sb2.append(", outstanding=");
        sb2.append(this.f30935e);
        sb2.append(", busy=");
        return l.c.o(sb2, this.f30936f, ')');
    }

    public p4(int i4, int i10, int i11, boolean z2, boolean z8, boolean z10) {
        this.f30931a = i4;
        this.f30932b = i10;
        this.f30933c = i11;
        this.f30934d = z2;
        this.f30935e = z8;
        this.f30936f = z10;
    }
}
