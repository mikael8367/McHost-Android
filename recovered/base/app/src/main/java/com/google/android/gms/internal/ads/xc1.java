package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class xc1 extends gc1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f14519a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final mc1 f14520b;

    public xc1(int i4, mc1 mc1Var) {
        this.f14519a = i4;
        this.f14520b = mc1Var;
    }

    @Override // com.google.android.gms.internal.ads.ub1
    public final boolean a() {
        return this.f14520b != mc1.F;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof xc1)) {
            return false;
        }
        xc1 xc1Var = (xc1) obj;
        return xc1Var.f14519a == this.f14519a && xc1Var.f14520b == this.f14520b;
    }

    public final int hashCode() {
        return Objects.hash(xc1.class, Integer.valueOf(this.f14519a), this.f14520b);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f14520b);
        int length = strValueOf.length();
        int i4 = this.f14519a;
        StringBuilder sb2 = new StringBuilder(length + 33 + String.valueOf(i4).length() + 10);
        sb2.append("AesGcmSiv Parameters (variant: ");
        sb2.append(strValueOf);
        sb2.append(", ");
        sb2.append(i4);
        sb2.append("-byte key)");
        return sb2.toString();
    }
}
