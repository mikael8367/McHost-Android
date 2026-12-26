package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.Objects;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class de1 implements lb1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f7258b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f7259c;

    public de1(int i4, byte[] bArr, byte[] bArr2) {
        this.f7257a = i4;
        switch (i4) {
            case 3:
                this.f7259c = new ce1(bArr, 1);
                this.f7258b = bArr2;
                break;
            default:
                this.f7259c = new ce1(bArr, 0);
                this.f7258b = bArr2;
                break;
        }
    }

    @Override // com.google.android.gms.internal.ads.lb1
    public final byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int i4 = this.f7257a;
        Object obj = this.f7259c;
        byte[] bArr3 = this.f7258b;
        switch (i4) {
            case 0:
                lb1 lb1Var = (lb1) obj;
                if (bArr3.length == 0) {
                    return lb1Var.a(bArr, bArr2);
                }
                if (fg1.a(bArr3, bArr)) {
                    return lb1Var.a(Arrays.copyOfRange(bArr, 5, bArr.length), bArr2);
                }
                throw new GeneralSecurityException("wrong prefix");
            case 1:
                if (bArr == null) {
                    throw new NullPointerException("ciphertext is null");
                }
                int length = bArr.length;
                int length2 = bArr3.length;
                if (length < length2 + 28) {
                    throw new GeneralSecurityException("ciphertext too short");
                }
                if (!fg1.a(bArr3, bArr)) {
                    throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
                }
                com.google.android.gms.common.api.internal.f0 f0Var = td1.f13211a;
                Objects.equals(System.getProperty("java.vendor"), "The Android Project");
                GCMParameterSpec gCMParameterSpec = new GCMParameterSpec(128, bArr, length2, 12);
                Cipher cipher = (Cipher) td1.f13211a.get();
                cipher.init(2, (SecretKeySpec) obj, gCMParameterSpec);
                if (bArr2 != null && bArr2.length != 0) {
                    cipher.updateAAD(bArr2);
                }
                return cipher.doFinal(bArr, length2 + 12, (length - length2) - 12);
            case 2:
                int length3 = bArr3.length;
                if (length3 == 0) {
                    return b(bArr, bArr2);
                }
                if (fg1.a(bArr3, bArr)) {
                    return b(Arrays.copyOfRange(bArr, length3, bArr.length), bArr2);
                }
                throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
            default:
                int length4 = bArr3.length;
                if (length4 == 0) {
                    return c(bArr, bArr2);
                }
                if (fg1.a(bArr3, bArr)) {
                    return c(Arrays.copyOfRange(bArr, length4, bArr.length), bArr2);
                }
                throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
        }
    }

    public byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        if (length < 28) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        return ((ce1) this.f7259c).o(ByteBuffer.wrap(bArr, 12, length - 12), Arrays.copyOf(bArr, 12), bArr2);
    }

    public byte[] c(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        if (length < 40) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        return ((ce1) this.f7259c).o(ByteBuffer.wrap(bArr, 24, length - 24), Arrays.copyOf(bArr, 24), bArr2);
    }

    public de1(lb1 lb1Var, byte[] bArr) {
        this.f7257a = 0;
        this.f7259c = lb1Var;
        int length = bArr.length;
        if (length != 0 && length != 5) {
            throw new IllegalArgumentException("identifier has an invalid length");
        }
        this.f7258b = bArr;
    }

    public de1(byte[] bArr, pn1 pn1Var) throws GeneralSecurityException {
        this.f7257a = 1;
        if (bp1.t(2)) {
            com.google.android.gms.common.api.internal.f0 f0Var = td1.f13211a;
            on1.b(bArr.length);
            this.f7259c = new SecretKeySpec(bArr, "AES");
            this.f7258b = pn1Var.b();
            return;
        }
        throw new GeneralSecurityException("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
    }
}
