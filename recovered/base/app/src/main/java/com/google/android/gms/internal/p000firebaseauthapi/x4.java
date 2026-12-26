package com.google.android.gms.internal.p000firebaseauthapi;

import com.google.android.gms.internal.ads.hc;
import java.security.GeneralSecurityException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class x4 extends v3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e3 f16949a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f16950b;

    public x4(int i4, e3 e3Var) {
        this.f16949a = e3Var;
        this.f16950b = i4;
    }

    public static x4 b(int i4, e3 e3Var) throws GeneralSecurityException {
        if (i4 < 8 || i4 > 12) {
            throw new GeneralSecurityException("Salt size must be between 8 and 12 bytes");
        }
        return new x4(i4, e3Var);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.l3
    public final boolean a() {
        return this.f16949a != e3.f16365l0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof x4)) {
            return false;
        }
        x4 x4Var = (x4) obj;
        return x4Var.f16949a == this.f16949a && x4Var.f16950b == this.f16950b;
    }

    public final int hashCode() {
        return Objects.hash(x4.class, this.f16949a, Integer.valueOf(this.f16950b));
    }

    public final String toString() {
        return hc.t(this.f16950b, "X-AES-GCM Parameters (variant: ", String.valueOf(this.f16949a), "salt_size_bytes: ", ")");
    }
}
