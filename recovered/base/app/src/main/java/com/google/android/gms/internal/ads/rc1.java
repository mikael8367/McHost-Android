package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class rc1 extends gc1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f12394a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f12395b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final vb1 f12396c;

    public rc1(int i4, int i10, vb1 vb1Var) {
        this.f12394a = i4;
        this.f12395b = i10;
        this.f12396c = vb1Var;
    }

    @Override // com.google.android.gms.internal.ads.ub1
    public final boolean a() {
        return this.f12396c != vb1.j;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof rc1)) {
            return false;
        }
        rc1 rc1Var = (rc1) obj;
        return rc1Var.f12394a == this.f12394a && rc1Var.f12395b == this.f12395b && rc1Var.f12396c == this.f12396c;
    }

    public final int hashCode() {
        return Objects.hash(rc1.class, Integer.valueOf(this.f12394a), Integer.valueOf(this.f12395b), 16, this.f12396c);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f12396c);
        int length = strValueOf.length();
        int i4 = this.f12395b;
        int length2 = String.valueOf(i4).length();
        int length3 = String.valueOf(16).length();
        int i10 = this.f12394a;
        StringBuilder sb2 = new StringBuilder(l.c.b(a4.a.b(length, 30, length2, 10, length3), 15, String.valueOf(i10).length(), 10));
        sb2.append("AesEax Parameters (variant: ");
        sb2.append(strValueOf);
        sb2.append(", ");
        sb2.append(i4);
        return x8.b.a(sb2, "-byte IV, 16-byte tag, and ", i10, "-byte key)");
    }
}
