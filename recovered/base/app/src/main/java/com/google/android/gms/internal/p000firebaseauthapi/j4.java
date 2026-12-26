package com.google.android.gms.internal.p000firebaseauthapi;

import com.google.android.gms.internal.ads.bc0;
import com.google.android.gms.internal.ads.hc;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j4 extends v3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f16535a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e3 f16536b;

    public j4(int i4, e3 e3Var) {
        this.f16535a = i4;
        this.f16536b = e3Var;
    }

    public static bc0 b() {
        bc0 bc0Var = new bc0(28);
        bc0Var.f6535b = null;
        bc0Var.f6536c = e3.W;
        return bc0Var;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.l3
    public final boolean a() {
        return this.f16536b != e3.W;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof j4)) {
            return false;
        }
        j4 j4Var = (j4) obj;
        return j4Var.f16535a == this.f16535a && j4Var.f16536b == this.f16536b;
    }

    public final int hashCode() {
        return Objects.hash(j4.class, Integer.valueOf(this.f16535a), this.f16536b);
    }

    public final String toString() {
        return hc.t(this.f16535a, "AesGcmSiv Parameters (variant: ", String.valueOf(this.f16536b), ", ", "-byte key)");
    }
}
