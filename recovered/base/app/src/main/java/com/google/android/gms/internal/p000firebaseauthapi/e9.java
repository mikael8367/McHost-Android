package com.google.android.gms.internal.p000firebaseauthapi;

import a4.a;
import ic.v;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e9 extends q6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f16398a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f16399b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e3 f16400c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d9 f16401d;

    public e9(int i4, int i10, e3 e3Var, d9 d9Var) {
        this.f16398a = i4;
        this.f16399b = i10;
        this.f16400c = e3Var;
        this.f16401d = d9Var;
    }

    public static v b() {
        v vVar = new v(8);
        vVar.f23813b = null;
        vVar.f23814c = null;
        vVar.f23815d = null;
        vVar.f23816e = e3.F0;
        return vVar;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.l3
    public final boolean a() {
        return this.f16400c != e3.F0;
    }

    public final int c() {
        e3 e3Var = e3.F0;
        int i4 = this.f16399b;
        e3 e3Var2 = this.f16400c;
        if (e3Var2 == e3Var) {
            return i4;
        }
        if (e3Var2 == e3.C0) {
            return i4 + 5;
        }
        if (e3Var2 == e3.D0) {
            return i4 + 5;
        }
        if (e3Var2 == e3.E0) {
            return i4 + 5;
        }
        throw new IllegalStateException("Unknown variant");
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof e9)) {
            return false;
        }
        e9 e9Var = (e9) obj;
        return e9Var.f16398a == this.f16398a && e9Var.c() == c() && e9Var.f16400c == this.f16400c && e9Var.f16401d == this.f16401d;
    }

    public final int hashCode() {
        return Objects.hash(e9.class, Integer.valueOf(this.f16398a), Integer.valueOf(this.f16399b), this.f16400c, this.f16401d);
    }

    public final String toString() {
        StringBuilder sbL = a.l("HMAC Parameters (variant: ", String.valueOf(this.f16400c), ", hashType: ", String.valueOf(this.f16401d), ", ");
        sbL.append(this.f16399b);
        sbL.append("-byte tags, and ");
        sbL.append(this.f16398a);
        sbL.append("-byte key)");
        return sbL.toString();
    }
}
