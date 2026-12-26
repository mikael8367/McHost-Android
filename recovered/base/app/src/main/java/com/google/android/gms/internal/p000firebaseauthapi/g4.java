package com.google.android.gms.internal.p000firebaseauthapi;

import ic.v;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g4 extends v3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f16450a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f16451b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f16452c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e3 f16453d;

    public g4(int i4, int i10, int i11, e3 e3Var) {
        this.f16450a = i4;
        this.f16451b = i10;
        this.f16452c = i11;
        this.f16453d = e3Var;
    }

    public static v b() {
        v vVar = new v(7);
        vVar.f23813b = null;
        vVar.f23814c = null;
        vVar.f23815d = null;
        vVar.f23816e = e3.T;
        return vVar;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.l3
    public final boolean a() {
        return this.f16453d != e3.T;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof g4)) {
            return false;
        }
        g4 g4Var = (g4) obj;
        return g4Var.f16450a == this.f16450a && g4Var.f16451b == this.f16451b && g4Var.f16452c == this.f16452c && g4Var.f16453d == this.f16453d;
    }

    public final int hashCode() {
        return Objects.hash(g4.class, Integer.valueOf(this.f16450a), Integer.valueOf(this.f16451b), Integer.valueOf(this.f16452c), this.f16453d);
    }

    public final String toString() {
        return "AesGcm Parameters (variant: " + String.valueOf(this.f16453d) + ", " + this.f16451b + "-byte IV, " + this.f16452c + "-byte tag, and " + this.f16450a + "-byte key)";
    }
}
