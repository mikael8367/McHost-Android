package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class x5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f14440a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f14441b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f14442c;

    public x5(float f10, int i4, int i10) {
        this.f14440a = i4;
        this.f14441b = i10;
        this.f14442c = f10;
    }

    public static /* synthetic */ x5 a(int i4) {
        int i10 = i4 >> 13;
        if (i10 == 0) {
            return null;
        }
        return new x5(((i4 & 511) * ((i4 & 512) != 0 ? -1 : 1)) / 10.0f, i10, (i4 >> 10) & 7);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof x5)) {
            return false;
        }
        x5 x5Var = (x5) obj;
        return this.f14440a == x5Var.f14440a && this.f14441b == x5Var.f14441b && Float.compare(this.f14442c, x5Var.f14442c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f14442c) + (((this.f14440a * 31) + this.f14441b) * 31);
    }

    public final String toString() {
        int i4 = this.f14440a;
        int length = String.valueOf(i4).length();
        int i10 = this.f14441b;
        int length2 = String.valueOf(i10).length();
        float f10 = this.f14442c;
        StringBuilder sb2 = new StringBuilder(a4.a.b(length, 28, length2, 7, String.valueOf(f10).length()) + 1);
        a4.a.t(sb2, "GainField{name=", i4, ", originator=", i10);
        sb2.append(", gain=");
        sb2.append(f10);
        sb2.append("}");
        return sb2.toString();
    }
}
