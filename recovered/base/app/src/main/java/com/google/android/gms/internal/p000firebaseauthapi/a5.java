package com.google.android.gms.internal.p000firebaseauthapi;

import java.util.Objects;
import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a5 extends v3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e3 f16200a;

    public a5(e3 e3Var) {
        this.f16200a = e3Var;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.l3
    public final boolean a() {
        return this.f16200a != e3.f16368o0;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof a5) && ((a5) obj).f16200a == this.f16200a;
    }

    public final int hashCode() {
        return Objects.hash(a5.class, this.f16200a);
    }

    public final String toString() {
        return f0.o("XChaCha20Poly1305 Parameters (variant: ", String.valueOf(this.f16200a), ")");
    }
}
