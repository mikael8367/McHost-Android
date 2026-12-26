package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class y5 implements m7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f14763a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final x5 f14764b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final x5 f14765c;

    public y5(float f10, x5 x5Var, x5 x5Var2) {
        this.f14763a = f10;
        this.f14764b = x5Var;
        this.f14765c = x5Var2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof y5)) {
            return false;
        }
        y5 y5Var = (y5) obj;
        return Float.compare(this.f14763a, y5Var.f14763a) == 0 && Objects.equals(this.f14764b, y5Var.f14764b) && Objects.equals(this.f14765c, y5Var.f14765c);
    }

    public final int hashCode() {
        int iHashCode = Float.hashCode(this.f14763a) * 31;
        x5 x5Var = this.f14764b;
        int iHashCode2 = (iHashCode + (x5Var != null ? x5Var.hashCode() : 0)) * 31;
        x5 x5Var2 = this.f14765c;
        return iHashCode2 + (x5Var2 != null ? x5Var2.hashCode() : 0);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f14764b);
        String strValueOf2 = String.valueOf(this.f14765c);
        float f10 = this.f14763a;
        int length = String.valueOf(f10).length();
        StringBuilder sb2 = new StringBuilder(length + 37 + strValueOf.length() + 10 + strValueOf2.length());
        sb2.append("ReplayGain Xing/Info: peak=");
        sb2.append(f10);
        sb2.append(", field 1=");
        sb2.append(strValueOf);
        return l.c.n(sb2, ", field 2=", strValueOf2);
    }
}
