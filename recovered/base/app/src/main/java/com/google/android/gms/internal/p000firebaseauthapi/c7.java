package com.google.android.gms.internal.p000firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c7 implements d3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d3 f16283a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f16284b;

    public c7(d3 d3Var, byte[] bArr) {
        this.f16283a = d3Var;
        this.f16284b = bArr;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.d3
    public final byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.f16284b;
        int length = bArr3.length;
        d3 d3Var = this.f16283a;
        if (length == 0) {
            return d3Var.a(bArr, null);
        }
        if (y8.b(bArr3, bArr)) {
            return d3Var.a(Arrays.copyOfRange(bArr, bArr3.length, bArr.length), null);
        }
        throw new GeneralSecurityException("Invalid ciphertext (output prefix mismatch)");
    }
}
