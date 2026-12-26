package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class uc1 extends gc1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f13566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final wb1 f13567b;

    public uc1(int i4, wb1 wb1Var) {
        this.f13566a = i4;
        this.f13567b = wb1Var;
    }

    @Override // com.google.android.gms.internal.ads.ub1
    public final boolean a() {
        return this.f13567b != wb1.G;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof uc1)) {
            return false;
        }
        uc1 uc1Var = (uc1) obj;
        return uc1Var.f13566a == this.f13566a && uc1Var.f13567b == this.f13567b;
    }

    public final int hashCode() {
        return Objects.hash(uc1.class, Integer.valueOf(this.f13566a), 12, 16, this.f13567b);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f13567b);
        int length = strValueOf.length();
        int length2 = String.valueOf(12).length();
        int length3 = String.valueOf(16).length();
        int i4 = this.f13566a;
        StringBuilder sb2 = new StringBuilder(l.c.b(a4.a.b(length, 30, length2, 10, length3), 15, String.valueOf(i4).length(), 10));
        sb2.append("AesGcm Parameters (variant: ");
        sb2.append(strValueOf);
        sb2.append(", 12-byte IV, 16-byte tag, and ");
        sb2.append(i4);
        sb2.append("-byte key)");
        return sb2.toString();
    }
}
