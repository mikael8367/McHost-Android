package com.google.android.gms.internal.p000firebaseauthapi;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r4 extends t3 {
    public final q4 Y;
    public final d Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final Integer f16769a0;

    public r4(q4 q4Var, d dVar, Integer num) {
        this.Y = q4Var;
        this.Z = dVar;
        this.f16769a0 = num;
    }

    public static r4 C0(q4 q4Var, Integer num) throws GeneralSecurityException {
        d dVarA;
        e3 e3Var = q4Var.f16747b;
        if (e3Var == e3.f16352a0) {
            if (num == null) {
                throw new GeneralSecurityException("For given Variant TINK the value of idRequirement must be non-null");
            }
            dVarA = d.a(ByteBuffer.allocate(5).put((byte) 1).putInt(num.intValue()).array());
        } else {
            if (e3Var != e3.f16353b0) {
                throw new GeneralSecurityException("Unknown Variant: ".concat(String.valueOf(e3Var)));
            }
            if (num != null) {
                throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
            }
            dVarA = d.a(new byte[0]);
        }
        return new r4(q4Var, dVarA, num);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.t3
    public final d B0() {
        return this.Z;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.g3
    public final Integer Y() {
        return this.f16769a0;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.g3
    public final /* synthetic */ l3 o() {
        return this.Y;
    }
}
