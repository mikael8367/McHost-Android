package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class el1 extends rg1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final vb1 f7666a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final dl1 f7667b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ob1 f7668c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final wb1 f7669d;

    public el1(vb1 vb1Var, dl1 dl1Var, ob1 ob1Var, wb1 wb1Var) {
        this.f7666a = vb1Var;
        this.f7667b = dl1Var;
        this.f7668c = ob1Var;
        this.f7669d = wb1Var;
    }

    @Override // com.google.android.gms.internal.ads.ub1
    public final boolean a() {
        return this.f7669d != wb1.U;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof el1)) {
            return false;
        }
        el1 el1Var = (el1) obj;
        return el1Var.f7666a == this.f7666a && el1Var.f7667b == this.f7667b && el1Var.f7668c == this.f7668c && el1Var.f7669d == this.f7669d;
    }

    public final int hashCode() {
        return Objects.hash(el1.class, this.f7666a, this.f7667b, this.f7668c, this.f7669d);
    }

    public final String toString() {
        String str = this.f7669d.f14158b;
        int length = str.length();
        String str2 = this.f7668c.f11289b;
        int length2 = str2.length();
        String str3 = this.f7666a.f13864b;
        int length3 = str3.length();
        String str4 = this.f7667b.f7318a;
        StringBuilder sb2 = new StringBuilder(length + 39 + length2 + 12 + length3 + 9 + str4.length() + 1);
        a4.a.u(sb2, "ECDSA Parameters (variant: ", str, ", hashType: ", str2);
        a4.a.u(sb2, ", encoding: ", str3, ", curve: ", str4);
        sb2.append(")");
        return sb2.toString();
    }
}
