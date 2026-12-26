package com.google.android.gms.internal.ads;

import java.math.BigInteger;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class rl1 extends rg1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final BigInteger f12440e = BigInteger.valueOf(65537);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f12441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final BigInteger f12442b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ob1 f12443c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ql1 f12444d;

    public rl1(int i4, BigInteger bigInteger, ob1 ob1Var, ql1 ql1Var) {
        this.f12441a = i4;
        this.f12442b = bigInteger;
        this.f12443c = ob1Var;
        this.f12444d = ql1Var;
    }

    @Override // com.google.android.gms.internal.ads.ub1
    public final boolean a() {
        return this.f12443c != ob1.f11287t;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof rl1)) {
            return false;
        }
        rl1 rl1Var = (rl1) obj;
        return rl1Var.f12441a == this.f12441a && Objects.equals(rl1Var.f12442b, this.f12442b) && rl1Var.f12443c == this.f12443c && rl1Var.f12444d == this.f12444d;
    }

    public final int hashCode() {
        return Objects.hash(rl1.class, Integer.valueOf(this.f12441a), this.f12442b, this.f12443c, this.f12444d);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f12443c);
        String strValueOf2 = String.valueOf(this.f12444d);
        String strValueOf3 = String.valueOf(this.f12442b);
        int length = strValueOf.length();
        int length2 = strValueOf2.length();
        int length3 = strValueOf3.length();
        int i4 = this.f12441a;
        StringBuilder sb2 = new StringBuilder(length + 47 + length2 + 18 + length3 + 6 + String.valueOf(i4).length() + 13);
        a4.a.u(sb2, "RSA SSA PKCS1 Parameters (variant: ", strValueOf, ", hashType: ", strValueOf2);
        sb2.append(", publicExponent: ");
        sb2.append(strValueOf3);
        sb2.append(", and ");
        sb2.append(i4);
        sb2.append("-bit modulus)");
        return sb2.toString();
    }
}
