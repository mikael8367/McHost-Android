package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class bh1 implements ah1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final com.google.android.gms.common.api.internal.f0 f6581d = new com.google.android.gms.common.api.internal.f0(5);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SecretKeySpec f6582a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f6583b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f6584c;

    public bh1(byte[] bArr) throws GeneralSecurityException {
        on1.b(bArr.length);
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
        this.f6582a = secretKeySpec;
        if (!bp1.t(1)) {
            throw new GeneralSecurityException("Can not use AES-CMAC in FIPS-mode.");
        }
        Cipher cipher = (Cipher) f6581d.get();
        cipher.init(1, secretKeySpec);
        byte[] bArrM = hf1.m(cipher.doFinal(new byte[16]));
        this.f6583b = bArrM;
        this.f6584c = hf1.m(bArrM);
    }

    @Override // com.google.android.gms.internal.ads.ah1, com.google.android.gms.internal.p000firebaseauthapi.n9
    public final byte[] a(int i4, byte[] bArr) throws GeneralSecurityException {
        byte[] bArrE;
        if (i4 > 16) {
            throw new InvalidAlgorithmParameterException("outputLength too large, max is 16 bytes");
        }
        if (!bp1.t(1)) {
            throw new GeneralSecurityException("Can not use AES-CMAC in FIPS-mode.");
        }
        Cipher cipher = (Cipher) f6581d.get();
        cipher.init(1, this.f6582a);
        int length = bArr.length;
        int i10 = length != 0 ? 1 + ((length - 1) >> 4) : 1;
        int i11 = i10 - 1;
        int i12 = i11 * 16;
        if (i10 * 16 == length) {
            bArrE = xm1.e(i12, bArr, this.f6583b);
        } else {
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i12, length);
            int length2 = bArrCopyOfRange.length;
            if (length2 >= 16) {
                throw new IllegalArgumentException("x must be smaller than a block.");
            }
            byte[] bArrCopyOf = Arrays.copyOf(bArrCopyOfRange, 16);
            bArrCopyOf[length2] = -128;
            if (bArrCopyOf.length != 16) {
                throw new IllegalArgumentException("The lengths of x and y should match.");
            }
            bArrE = xm1.e(0, bArrCopyOf, this.f6584c);
        }
        byte[] bArr2 = new byte[16];
        byte[] bArr3 = new byte[16];
        for (int i13 = 0; i13 < i11; i13++) {
            int i14 = i13 * 16;
            for (int i15 = 0; i15 < 16; i15++) {
                bArr3[i15] = (byte) (bArr2[i15] ^ bArr[i15 + i14]);
            }
            if (cipher.doFinal(bArr3, 0, 16, bArr2) != 16) {
                throw new IllegalStateException("Cipher didn't write full block");
            }
        }
        for (int i16 = 0; i16 < 16; i16++) {
            bArr3[i16] = (byte) (bArr2[i16] ^ bArrE[i16]);
        }
        if (cipher.doFinal(bArr3, 0, 16, bArr2) == 16) {
            return i4 == 16 ? bArr2 : Arrays.copyOf(bArr2, i4);
        }
        throw new IllegalStateException("Cipher didn't write full block");
    }
}
