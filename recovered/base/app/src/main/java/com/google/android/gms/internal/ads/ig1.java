package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ig1 extends rg1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9056a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9057b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final wb1 f9058c;

    public ig1(int i4, int i10, wb1 wb1Var) {
        this.f9056a = i4;
        this.f9057b = i10;
        this.f9058c = wb1Var;
    }

    @Override // com.google.android.gms.internal.ads.ub1
    public final boolean a() {
        return this.f9058c != wb1.Q;
    }

    public final int b() {
        wb1 wb1Var = wb1.Q;
        int i4 = this.f9057b;
        wb1 wb1Var2 = this.f9058c;
        if (wb1Var2 == wb1Var) {
            return i4;
        }
        if (wb1Var2 == wb1.N || wb1Var2 == wb1.O || wb1Var2 == wb1.P) {
            return i4 + 5;
        }
        throw new IllegalStateException("Unknown variant");
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ig1)) {
            return false;
        }
        ig1 ig1Var = (ig1) obj;
        return ig1Var.f9056a == this.f9056a && ig1Var.b() == b() && ig1Var.f9058c == this.f9058c;
    }

    public final int hashCode() {
        return Objects.hash(ig1.class, Integer.valueOf(this.f9056a), Integer.valueOf(this.f9057b), this.f9058c);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f9058c);
        int length = strValueOf.length();
        int i4 = this.f9057b;
        int length2 = String.valueOf(i4).length();
        int i10 = this.f9056a;
        StringBuilder sb2 = new StringBuilder(a4.a.b(length, 32, length2, 16, String.valueOf(i10).length()) + 10);
        sb2.append("AES-CMAC Parameters (variant: ");
        sb2.append(strValueOf);
        sb2.append(", ");
        sb2.append(i4);
        return x8.b.a(sb2, "-byte tags, and ", i10, "-byte key)");
    }
}
