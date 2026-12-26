package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class nc1 extends gc1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10861a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10862b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10863c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f10864d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ob1 f10865e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final mc1 f10866f;

    public nc1(int i4, int i10, int i11, int i12, ob1 ob1Var, mc1 mc1Var) {
        this.f10861a = i4;
        this.f10862b = i10;
        this.f10863c = i11;
        this.f10864d = i12;
        this.f10865e = ob1Var;
        this.f10866f = mc1Var;
    }

    @Override // com.google.android.gms.internal.ads.ub1
    public final boolean a() {
        return this.f10865e != ob1.f11276h;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof nc1)) {
            return false;
        }
        nc1 nc1Var = (nc1) obj;
        return nc1Var.f10861a == this.f10861a && nc1Var.f10862b == this.f10862b && nc1Var.f10863c == this.f10863c && nc1Var.f10864d == this.f10864d && nc1Var.f10865e == this.f10865e && nc1Var.f10866f == this.f10866f;
    }

    public final int hashCode() {
        return Objects.hash(nc1.class, Integer.valueOf(this.f10861a), Integer.valueOf(this.f10862b), Integer.valueOf(this.f10863c), Integer.valueOf(this.f10864d), this.f10865e, this.f10866f);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f10865e);
        String strValueOf2 = String.valueOf(this.f10866f);
        int length = strValueOf.length();
        int length2 = strValueOf2.length();
        int i4 = this.f10863c;
        int length3 = String.valueOf(i4).length();
        int i10 = this.f10864d;
        int length4 = String.valueOf(i10).length();
        int i11 = this.f10861a;
        int length5 = String.valueOf(i11).length();
        int i12 = this.f10862b;
        StringBuilder sb2 = new StringBuilder(length + 48 + length2 + 2 + length3 + 14 + length4 + 16 + length5 + 19 + String.valueOf(i12).length() + 15);
        a4.a.u(sb2, "AesCtrHmacAead Parameters (variant: ", strValueOf, ", hashType: ", strValueOf2);
        a4.a.t(sb2, ", ", i4, "-byte IV, and ", i10);
        a4.a.t(sb2, "-byte tags, and ", i11, "-byte AES key, and ", i12);
        sb2.append("-byte HMAC key)");
        return sb2.toString();
    }
}
