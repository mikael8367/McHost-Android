package com.google.android.gms.internal.p000firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m9 extends g3 {
    public final l9 Y;
    public final i7 Z;

    public m9(l9 l9Var, i7 i7Var) {
        this.Y = l9Var;
        this.Z = i7Var;
    }

    public static m9 B0(l9 l9Var, i7 i7Var) throws GeneralSecurityException {
        if (l9Var.f16612a == ((d) i7Var.f16515b).f16300a.length) {
            return new m9(l9Var, i7Var);
        }
        throw new GeneralSecurityException("Key size mismatch");
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.g3
    public final Integer Y() {
        return null;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.g3
    public final l3 o() {
        return this.Y;
    }
}
