package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class nd1 extends gc1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ob1 f10868a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10869b;

    public nd1(ob1 ob1Var, int i4) {
        this.f10868a = ob1Var;
        this.f10869b = i4;
    }

    public static nd1 b(ob1 ob1Var, int i4) throws GeneralSecurityException {
        if (i4 < 8 || i4 > 12) {
            throw new GeneralSecurityException("Salt size must be between 8 and 12 bytes");
        }
        return new nd1(ob1Var, i4);
    }

    @Override // com.google.android.gms.internal.ads.ub1
    public final boolean a() {
        return this.f10868a != ob1.f11280m;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof nd1)) {
            return false;
        }
        nd1 nd1Var = (nd1) obj;
        return nd1Var.f10868a == this.f10868a && nd1Var.f10869b == this.f10869b;
    }

    public final int hashCode() {
        return Objects.hash(nd1.class, this.f10868a, Integer.valueOf(this.f10869b));
    }

    public final String toString() {
        String str = this.f10868a.f11289b;
        int length = str.length();
        int i4 = this.f10869b;
        StringBuilder sb2 = new StringBuilder(length + 48 + String.valueOf(i4).length() + 1);
        sb2.append("X-AES-GCM Parameters (variant: ");
        sb2.append(str);
        sb2.append("salt_size_bytes: ");
        sb2.append(i4);
        sb2.append(")");
        return sb2.toString();
    }
}
