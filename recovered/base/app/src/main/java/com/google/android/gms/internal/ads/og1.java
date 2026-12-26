package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class og1 extends rg1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f11321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f11322b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final mc1 f11323c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ng1 f11324d;

    public og1(int i4, int i10, mc1 mc1Var, ng1 ng1Var) {
        this.f11321a = i4;
        this.f11322b = i10;
        this.f11323c = mc1Var;
        this.f11324d = ng1Var;
    }

    @Override // com.google.android.gms.internal.ads.ub1
    public final boolean a() {
        return this.f11323c != mc1.L;
    }

    public final int b() {
        mc1 mc1Var = mc1.L;
        int i4 = this.f11322b;
        mc1 mc1Var2 = this.f11323c;
        if (mc1Var2 == mc1Var) {
            return i4;
        }
        if (mc1Var2 == mc1.I || mc1Var2 == mc1.J || mc1Var2 == mc1.K) {
            return i4 + 5;
        }
        throw new IllegalStateException("Unknown variant");
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof og1)) {
            return false;
        }
        og1 og1Var = (og1) obj;
        return og1Var.f11321a == this.f11321a && og1Var.b() == b() && og1Var.f11323c == this.f11323c && og1Var.f11324d == this.f11324d;
    }

    public final int hashCode() {
        return Objects.hash(og1.class, Integer.valueOf(this.f11321a), Integer.valueOf(this.f11322b), this.f11323c, this.f11324d);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f11323c);
        String strValueOf2 = String.valueOf(this.f11324d);
        int length = strValueOf.length();
        int length2 = strValueOf2.length();
        int i4 = this.f11322b;
        int length3 = String.valueOf(i4).length();
        int i10 = this.f11321a;
        StringBuilder sb2 = new StringBuilder(length + 38 + length2 + 2 + length3 + 16 + String.valueOf(i10).length() + 10);
        a4.a.u(sb2, "HMAC Parameters (variant: ", strValueOf, ", hashType: ", strValueOf2);
        a4.a.t(sb2, ", ", i4, "-byte tags, and ", i10);
        sb2.append("-byte key)");
        return sb2.toString();
    }
}
