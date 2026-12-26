package com.google.android.gms.internal.ads;

import java.math.BigInteger;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class yl1 extends rg1 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final BigInteger f15322g = BigInteger.valueOf(65537);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f15323a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final BigInteger f15324b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final vb1 f15325c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final xl1 f15326d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final xl1 f15327e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f15328f;

    public yl1(int i4, BigInteger bigInteger, vb1 vb1Var, xl1 xl1Var, xl1 xl1Var2, int i10) {
        this.f15323a = i4;
        this.f15324b = bigInteger;
        this.f15325c = vb1Var;
        this.f15326d = xl1Var;
        this.f15327e = xl1Var2;
        this.f15328f = i10;
    }

    @Override // com.google.android.gms.internal.ads.ub1
    public final boolean a() {
        return this.f15325c != vb1.f13862u;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof yl1)) {
            return false;
        }
        yl1 yl1Var = (yl1) obj;
        return yl1Var.f15323a == this.f15323a && Objects.equals(yl1Var.f15324b, this.f15324b) && Objects.equals(yl1Var.f15325c, this.f15325c) && Objects.equals(yl1Var.f15326d, this.f15326d) && Objects.equals(yl1Var.f15327e, this.f15327e) && yl1Var.f15328f == this.f15328f;
    }

    public final int hashCode() {
        return Objects.hash(yl1.class, Integer.valueOf(this.f15323a), this.f15324b, this.f15325c, this.f15326d, this.f15327e, Integer.valueOf(this.f15328f));
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f15325c);
        String strValueOf2 = String.valueOf(this.f15326d);
        String strValueOf3 = String.valueOf(this.f15327e);
        String strValueOf4 = String.valueOf(this.f15324b);
        int length = strValueOf.length();
        int length2 = strValueOf2.length();
        int length3 = strValueOf3.length();
        int i4 = this.f15328f;
        int length4 = String.valueOf(i4).length();
        int length5 = strValueOf4.length();
        int i10 = this.f15323a;
        StringBuilder sb2 = new StringBuilder(length + 55 + length2 + 17 + length3 + 19 + length4 + 18 + length5 + 6 + String.valueOf(i10).length() + 13);
        a4.a.u(sb2, "RSA SSA PSS Parameters (variant: ", strValueOf, ", signature hashType: ", strValueOf2);
        sb2.append(", mgf1 hashType: ");
        sb2.append(strValueOf3);
        sb2.append(", saltLengthBytes: ");
        sb2.append(i4);
        sb2.append(", publicExponent: ");
        sb2.append(strValueOf4);
        sb2.append(", and ");
        sb2.append(i10);
        sb2.append("-bit modulus)");
        return sb2.toString();
    }
}
