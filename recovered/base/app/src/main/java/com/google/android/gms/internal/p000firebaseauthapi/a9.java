package com.google.android.gms.internal.p000firebaseauthapi;

import java.util.Objects;
import l.c;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a9 extends q6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f16206a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f16207b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e3 f16208c;

    public a9(int i4, int i10, e3 e3Var) {
        this.f16206a = i4;
        this.f16207b = i10;
        this.f16208c = e3Var;
    }

    public static v6 b() {
        v6 v6Var = new v6(13);
        v6Var.f16903b = null;
        v6Var.f16904c = null;
        v6Var.f16905d = e3.B0;
        return v6Var;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.l3
    public final boolean a() {
        return this.f16208c != e3.B0;
    }

    public final int c() {
        e3 e3Var = e3.B0;
        int i4 = this.f16207b;
        e3 e3Var2 = this.f16208c;
        if (e3Var2 == e3Var) {
            return i4;
        }
        if (e3Var2 == e3.f16378y0) {
            return i4 + 5;
        }
        if (e3Var2 == e3.f16379z0) {
            return i4 + 5;
        }
        if (e3Var2 == e3.A0) {
            return i4 + 5;
        }
        throw new IllegalStateException("Unknown variant");
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a9)) {
            return false;
        }
        a9 a9Var = (a9) obj;
        return a9Var.f16206a == this.f16206a && a9Var.c() == c() && a9Var.f16208c == this.f16208c;
    }

    public final int hashCode() {
        return Objects.hash(a9.class, Integer.valueOf(this.f16206a), Integer.valueOf(this.f16207b), this.f16208c);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f16208c);
        StringBuilder sb2 = new StringBuilder("AES-CMAC Parameters (variant: ");
        sb2.append(strValueOf);
        sb2.append(", ");
        sb2.append(this.f16207b);
        sb2.append("-byte tags, and ");
        return c.f(this.f16206a, "-byte key)", sb2);
    }
}
