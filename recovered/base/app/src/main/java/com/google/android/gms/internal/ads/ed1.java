package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ed1 extends gc1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7628a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final vb1 f7629b;

    public ed1(String str, vb1 vb1Var) {
        this.f7628a = str;
        this.f7629b = vb1Var;
    }

    @Override // com.google.android.gms.internal.ads.ub1
    public final boolean a() {
        return this.f7629b != vb1.f13853l;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ed1)) {
            return false;
        }
        ed1 ed1Var = (ed1) obj;
        return ed1Var.f7628a.equals(this.f7628a) && ed1Var.f7629b.equals(this.f7629b);
    }

    public final int hashCode() {
        return Objects.hash(ed1.class, this.f7628a, this.f7629b);
    }

    public final String toString() {
        String str = this.f7629b.f13864b;
        String str2 = this.f7628a;
        StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 45 + str.length() + 1);
        a4.a.u(sb2, "LegacyKmsAead Parameters (keyUri: ", str2, ", variant: ", str);
        sb2.append(")");
        return sb2.toString();
    }
}
