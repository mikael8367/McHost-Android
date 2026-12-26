package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class jn0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final jn0 f9445c = new jn0(-1, -1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9447b;

    static {
        new jn0(0, 0);
        String str = zr0.f15760a;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
    }

    public jn0(int i4, int i10) {
        boolean z2 = false;
        if ((i4 == -1 || i4 >= 0) && (i10 == -1 || i10 >= 0)) {
            z2 = true;
        }
        iz.l(z2);
        this.f9446a = i4;
        this.f9447b = i10;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof jn0) {
            jn0 jn0Var = (jn0) obj;
            if (this.f9446a == jn0Var.f9446a && this.f9447b == jn0Var.f9447b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i4 = this.f9446a;
        return ((i4 >>> 16) | (i4 << 16)) ^ this.f9447b;
    }

    public final String toString() {
        int i4 = this.f9446a;
        int length = String.valueOf(i4).length();
        int i10 = this.f9447b;
        StringBuilder sb2 = new StringBuilder(length + 1 + String.valueOf(i10).length());
        sb2.append(i4);
        sb2.append("x");
        sb2.append(i10);
        return sb2.toString();
    }
}
