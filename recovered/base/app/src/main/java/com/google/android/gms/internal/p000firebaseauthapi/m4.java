package com.google.android.gms.internal.p000firebaseauthapi;

import java.util.Objects;
import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m4 extends v3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e3 f16648a;

    public m4(e3 e3Var) {
        this.f16648a = e3Var;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.l3
    public final boolean a() {
        return this.f16648a != e3.Z;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof m4) && ((m4) obj).f16648a == this.f16648a;
    }

    public final int hashCode() {
        return Objects.hash(m4.class, this.f16648a);
    }

    public final String toString() {
        return f0.o("ChaCha20Poly1305 Parameters (variant: ", String.valueOf(this.f16648a), ")");
    }
}
