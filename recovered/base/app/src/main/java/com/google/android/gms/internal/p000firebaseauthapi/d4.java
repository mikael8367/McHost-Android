package com.google.android.gms.internal.p000firebaseauthapi;

import af.y2;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d4 extends v3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f16305a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f16306b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f16307c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e3 f16308d;

    public d4(int i4, int i10, int i11, e3 e3Var) {
        this.f16305a = i4;
        this.f16306b = i10;
        this.f16307c = i11;
        this.f16308d = e3Var;
    }

    public static y2 b() {
        y2 y2Var = new y2();
        y2Var.f943a = null;
        y2Var.f944b = null;
        y2Var.f945c = null;
        y2Var.f946d = e3.Q;
        return y2Var;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.l3
    public final boolean a() {
        return this.f16308d != e3.Q;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof d4)) {
            return false;
        }
        d4 d4Var = (d4) obj;
        return d4Var.f16305a == this.f16305a && d4Var.f16306b == this.f16306b && d4Var.f16307c == this.f16307c && d4Var.f16308d == this.f16308d;
    }

    public final int hashCode() {
        return Objects.hash(d4.class, Integer.valueOf(this.f16305a), Integer.valueOf(this.f16306b), Integer.valueOf(this.f16307c), this.f16308d);
    }

    public final String toString() {
        return "AesEax Parameters (variant: " + String.valueOf(this.f16308d) + ", " + this.f16306b + "-byte IV, " + this.f16307c + "-byte tag, and " + this.f16305a + "-byte key)";
    }
}
