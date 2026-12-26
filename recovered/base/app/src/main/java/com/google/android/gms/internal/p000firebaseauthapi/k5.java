package com.google.android.gms.internal.p000firebaseauthapi;

import com.google.android.gms.internal.ads.hc;
import java.security.GeneralSecurityException;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k5 implements z2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f16572a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f16573b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n9 f16574c;

    public k5(byte[] bArr, d dVar, int i4) {
        this.f16574c = g3.t(m9.B0(l9.b(bArr.length), new i7(d.a(bArr), 3)));
        this.f16572a = dVar.b();
        this.f16573b = i4;
    }

    public static k5 c(w4 w4Var) throws GeneralSecurityException {
        x4 x4Var = w4Var.Y;
        int i4 = x4Var.f16950b;
        if (i4 < 8 || i4 > 12) {
            throw new GeneralSecurityException("invalid salt size");
        }
        return new k5(((d) w4Var.Z.f16515b).b(), w4Var.f16920a0, x4Var.f16950b);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.z2
    public final byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr == null) {
            throw new NullPointerException("ciphertext is null");
        }
        int length = bArr.length;
        byte[] bArr3 = this.f16572a;
        int length2 = bArr3.length;
        int i4 = this.f16573b;
        if (length < length2 + i4 + 28) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        if (!y8.b(bArr3, bArr)) {
            throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
        }
        int length3 = bArr3.length + i4;
        byte[] bArrD = d(Arrays.copyOfRange(bArr, bArr3.length, length3));
        if (!hc.b(2)) {
            throw new GeneralSecurityException("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
        }
        SecretKeySpec secretKeySpecC = d5.c(bArrD);
        int i10 = length3 + 12;
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, length3, i10);
        if (bArrCopyOfRange.length != 12) {
            throw new GeneralSecurityException("iv is wrong size");
        }
        if (bArr.length < length3 + 28) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        AlgorithmParameterSpec algorithmParameterSpecA = d5.a(bArrCopyOfRange, 0, bArrCopyOfRange.length);
        Cipher cipherB = d5.b();
        cipherB.init(2, secretKeySpecC, algorithmParameterSpecA);
        if (bArr2 != null && bArr2.length != 0) {
            cipherB.updateAAD(bArr2);
        }
        return cipherB.doFinal(bArr, i10, bArr.length - i10);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.z2
    public final byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr == null) {
            throw new NullPointerException("plaintext is null");
        }
        int i4 = this.f16573b;
        int i10 = i4 + 12;
        byte[] bArrA = v8.a(i10);
        byte[] bArrCopyOf = Arrays.copyOf(bArrA, i4);
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArrA, i4, i10);
        byte[] bArrD = d(bArrCopyOf);
        if (!hc.b(2)) {
            throw new GeneralSecurityException("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
        }
        SecretKeySpec secretKeySpecC = d5.c(bArrD);
        byte[] bArr3 = this.f16572a;
        int length = bArr3.length + i4 + bArrCopyOfRange.length;
        if (bArrCopyOfRange.length != 12) {
            throw new GeneralSecurityException("iv is wrong size");
        }
        AlgorithmParameterSpec algorithmParameterSpecA = d5.a(bArrCopyOfRange, 0, bArrCopyOfRange.length);
        Cipher cipherB = d5.b();
        cipherB.init(1, secretKeySpecC, algorithmParameterSpecA);
        if (bArr2 != null && bArr2.length != 0) {
            cipherB.updateAAD(bArr2);
        }
        int outputSize = cipherB.getOutputSize(bArr.length);
        if (outputSize > Integer.MAX_VALUE - length) {
            throw new GeneralSecurityException("plaintext too long");
        }
        byte[] bArr4 = new byte[length + outputSize];
        if (cipherB.doFinal(bArr, 0, bArr.length, bArr4, length) != outputSize) {
            throw new GeneralSecurityException("not enough data written");
        }
        System.arraycopy(bArr3, 0, bArr4, 0, bArr3.length);
        System.arraycopy(bArrA, 0, bArr4, bArr3.length, bArrA.length);
        return bArr4;
    }

    public final byte[] d(byte[] bArr) throws GeneralSecurityException {
        byte[] bArr2 = {0, 1, 88, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        byte[] bArr3 = {0, 2, 88, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        if (bArr.length > 12 || bArr.length < 8) {
            throw new GeneralSecurityException("invalid salt size");
        }
        System.arraycopy(bArr, 0, bArr2, 4, bArr.length);
        System.arraycopy(bArr, 0, bArr3, 4, bArr.length);
        byte[] bArr4 = new byte[32];
        n9 n9Var = this.f16574c;
        System.arraycopy(n9Var.a(16, bArr2), 0, bArr4, 0, 16);
        System.arraycopy(n9Var.a(16, bArr3), 0, bArr4, 16, 16);
        return bArr4;
    }
}
