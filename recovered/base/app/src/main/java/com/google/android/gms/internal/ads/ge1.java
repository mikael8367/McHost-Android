package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.Objects;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ge1 implements lb1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f8263a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8264b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ah1 f8265c;

    public ge1(byte[] bArr, pn1 pn1Var, int i4) {
        this.f8265c = hn1.c(yg1.H(zg1.b(bArr.length), new ps0(pn1.a(bArr), 9)));
        this.f8263a = pn1Var.b();
        this.f8264b = i4;
    }

    @Override // com.google.android.gms.internal.ads.lb1
    public final byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr == null) {
            throw new NullPointerException("ciphertext is null");
        }
        int length = bArr.length;
        byte[] bArr3 = this.f8263a;
        int length2 = bArr3.length;
        int i4 = this.f8264b + length2;
        int i10 = i4 + 28;
        if (length < i10) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        if (!fg1.a(bArr3, bArr)) {
            throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, length2, i4);
        byte[] bArr4 = {0, 1, 88, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        byte[] bArr5 = {0, 2, 88, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        int length3 = bArrCopyOfRange.length;
        if (length3 > 12 || length3 < 8) {
            throw new GeneralSecurityException("invalid salt size");
        }
        System.arraycopy(bArrCopyOfRange, 0, bArr4, 4, length3);
        System.arraycopy(bArrCopyOfRange, 0, bArr5, 4, length3);
        byte[] bArr6 = new byte[32];
        ah1 ah1Var = this.f8265c;
        System.arraycopy(ah1Var.a(16, bArr4), 0, bArr6, 0, 16);
        System.arraycopy(ah1Var.a(16, bArr5), 0, bArr6, 16, 16);
        if (!bp1.t(2)) {
            throw new GeneralSecurityException("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
        }
        com.google.android.gms.common.api.internal.f0 f0Var = td1.f13211a;
        on1.b(32);
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr6, "AES");
        int i11 = i4 + 12;
        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, i4, i11);
        if (bArrCopyOfRange2.length != 12) {
            throw new GeneralSecurityException("iv is wrong size");
        }
        if (length < i10) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        Objects.equals(System.getProperty("java.vendor"), "The Android Project");
        GCMParameterSpec gCMParameterSpec = new GCMParameterSpec(128, bArrCopyOfRange2, 0, 12);
        Cipher cipher = (Cipher) td1.f13211a.get();
        cipher.init(2, secretKeySpec, gCMParameterSpec);
        if (bArr2 != null && bArr2.length != 0) {
            cipher.updateAAD(bArr2);
        }
        return cipher.doFinal(bArr, i11, length - i11);
    }
}
