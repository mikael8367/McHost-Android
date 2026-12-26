package r4;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f31309a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f31310b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f31311c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f31312d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f31313e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f31314f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f31315g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f31316h;

    public d0(boolean z2, boolean z8, int i4, boolean z10, boolean z11, int i10, int i11) {
        this.f31309a = z2;
        this.f31310b = z8;
        this.f31311c = i4;
        this.f31312d = z10;
        this.f31313e = z11;
        this.f31314f = i10;
        this.f31315g = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) obj;
        return this.f31309a == d0Var.f31309a && this.f31310b == d0Var.f31310b && this.f31311c == d0Var.f31311c && kotlin.jvm.internal.m.a(this.f31316h, d0Var.f31316h) && this.f31312d == d0Var.f31312d && this.f31313e == d0Var.f31313e && this.f31314f == d0Var.f31314f && this.f31315g == d0Var.f31315g;
    }

    public final int hashCode() {
        int i4 = (((((this.f31309a ? 1 : 0) * 31) + (this.f31310b ? 1 : 0)) * 31) + this.f31311c) * 31;
        String str = this.f31316h;
        return ((((((((((((i4 + (str != null ? str.hashCode() : 0)) * 31) + (this.f31312d ? 1 : 0)) * 31) + (this.f31313e ? 1 : 0)) * 31) + this.f31314f) * 31) + this.f31315g) * 31) - 1) * 31) - 1;
    }

    public final String toString() {
        String str = this.f31316h;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(d0.class.getSimpleName());
        sb2.append("(");
        if (this.f31309a) {
            sb2.append("launchSingleTop ");
        }
        if (this.f31310b) {
            sb2.append("restoreState ");
        }
        if ((str != null || this.f31311c != -1) && str != null) {
            sb2.append("popUpTo(");
            sb2.append(str);
            if (this.f31312d) {
                sb2.append(" inclusive");
            }
            if (this.f31313e) {
                sb2.append(" saveState");
            }
            sb2.append(")");
        }
        int i4 = this.f31315g;
        int i10 = this.f31314f;
        if (i10 != -1 || i4 != -1) {
            sb2.append("anim(enterAnim=0x");
            sb2.append(Integer.toHexString(i10));
            sb2.append(" exitAnim=0x");
            sb2.append(Integer.toHexString(i4));
            sb2.append(" popEnterAnim=0x");
            sb2.append(Integer.toHexString(-1));
            sb2.append(" popExitAnim=0x");
            sb2.append(Integer.toHexString(-1));
            sb2.append(")");
        }
        String string = sb2.toString();
        kotlin.jvm.internal.m.e(string, "sb.toString()");
        return string;
    }
}
