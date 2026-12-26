package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.MessageDigest;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class vd1 implements lb1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final byte[] f13871d = ft1.c("7a806c");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final byte[] f13872e = ft1.c("46bb91c3c5");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final byte[] f13873f = ft1.c("36864200e0eaf5284d884a0e77d31646");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final byte[] f13874g = ft1.c("bae8e37fc83441b16034566b");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final byte[] f13875h = ft1.c("af60eb711bd85bc1e4d3e0a462e074eea428a8");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final he1 f13876a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SecretKeySpec f13877b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f13878c;

    public vd1(byte[] bArr, byte[] bArr2) throws InvalidAlgorithmParameterException {
        he1 he1Var = he1.D;
        this.f13878c = bArr2;
        on1.b(bArr.length);
        this.f13877b = new SecretKeySpec(bArr, "AES");
        this.f13876a = he1Var;
    }

    public static boolean b(Cipher cipher) {
        try {
            byte[] bArr = f13874g;
            cipher.init(2, new SecretKeySpec(f13873f, "AES"), new GCMParameterSpec(128, bArr, 0, bArr.length));
            cipher.updateAAD(f13872e);
            byte[] bArr2 = f13875h;
            return MessageDigest.isEqual(cipher.doFinal(bArr2, 0, bArr2.length), f13871d);
        } catch (GeneralSecurityException unused) {
            return false;
        }
    }

    @Override // com.google.android.gms.internal.ads.lb1
    public final byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        byte[] bArr3 = this.f13878c;
        int length2 = bArr3.length;
        if (length < length2 + 28) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        if (!fg1.a(bArr3, bArr)) {
            throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
        }
        this.f13876a.getClass();
        try {
            Cipher cipher = (Cipher) le1.f10115a.get();
            if (cipher == null) {
                throw new GeneralSecurityException("AES GCM SIV cipher is invalid.");
            }
            cipher.init(2, this.f13877b, new GCMParameterSpec(128, bArr, length2, 12));
            if (bArr2 != null && bArr2.length != 0) {
                cipher.updateAAD(bArr2);
            }
            return cipher.doFinal(bArr, length2 + 12, (length - length2) - 12);
        } catch (IllegalStateException e10) {
            throw new GeneralSecurityException("AES GCM SIV cipher is not available or is invalid.", e10);
        }
    }
}
