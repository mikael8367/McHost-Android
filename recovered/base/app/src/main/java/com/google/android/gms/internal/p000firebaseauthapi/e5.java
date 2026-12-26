package com.google.android.gms.internal.p000firebaseauthapi;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.MessageDigest;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e5 implements z2 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final byte[] f16384d = b8.O("7a806c");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final byte[] f16385e = b8.O("46bb91c3c5");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final byte[] f16386f = b8.O("36864200e0eaf5284d884a0e77d31646");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final byte[] f16387g = b8.O("bae8e37fc83441b16034566b");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final byte[] f16388h = b8.O("af60eb711bd85bc1e4d3e0a462e074eea428a8");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m5 f16389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SecretKeySpec f16390b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f16391c;

    public e5(byte[] bArr, byte[] bArr2, m5 m5Var) throws InvalidAlgorithmParameterException {
        this.f16391c = bArr2;
        b8.E(bArr.length);
        this.f16390b = new SecretKeySpec(bArr, "AES");
        this.f16389a = m5Var;
    }

    public static boolean c(Cipher cipher) {
        try {
            byte[] bArr = f16387g;
            cipher.init(2, new SecretKeySpec(f16386f, "AES"), new GCMParameterSpec(128, bArr, 0, bArr.length));
            cipher.updateAAD(f16385e);
            byte[] bArr2 = f16388h;
            return MessageDigest.isEqual(cipher.doFinal(bArr2, 0, bArr2.length), f16384d);
        } catch (GeneralSecurityException unused) {
            return false;
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.z2
    public final byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        byte[] bArr3 = this.f16391c;
        if (length < bArr3.length + 28) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        if (!y8.b(bArr3, bArr)) {
            throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
        }
        this.f16389a.getClass();
        Cipher cipherH = m5.h();
        cipherH.init(2, this.f16390b, new GCMParameterSpec(128, bArr, bArr3.length, 12));
        if (bArr2 != null && bArr2.length != 0) {
            cipherH.updateAAD(bArr2);
        }
        return cipherH.doFinal(bArr, bArr3.length + 12, (bArr.length - bArr3.length) - 12);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.z2
    public final byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        this.f16389a.getClass();
        Cipher cipherH = m5.h();
        int length = bArr.length;
        byte[] bArr3 = this.f16391c;
        if (length > 2147483619 - bArr3.length) {
            throw new GeneralSecurityException("plaintext too long");
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr3, bArr3.length + 12 + bArr.length + 16);
        byte[] bArrA = v8.a(12);
        System.arraycopy(bArrA, 0, bArrCopyOf, bArr3.length, 12);
        cipherH.init(1, this.f16390b, new GCMParameterSpec(128, bArrA, 0, bArrA.length));
        if (bArr2 != null && bArr2.length != 0) {
            cipherH.updateAAD(bArr2);
        }
        int iDoFinal = cipherH.doFinal(bArr, 0, bArr.length, bArrCopyOf, bArr3.length + 12);
        if (iDoFinal == bArr.length + 16) {
            return bArrCopyOf;
        }
        throw new GeneralSecurityException(f0.n("encryption failed; AES-GCM-SIV tag must be 16 bytes, but got only ", iDoFinal - bArr.length, " bytes"));
    }
}
