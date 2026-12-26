package com.google.android.gms.internal.p000firebaseauthapi;

import com.google.android.gms.common.api.internal.f0;
import com.google.android.gms.internal.ads.hc;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o9 implements n9 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final f0 f16689d = new f0(12);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SecretKeySpec f16690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f16691b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f16692c;

    public o9(byte[] bArr) throws GeneralSecurityException {
        b8.E(bArr.length);
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
        this.f16690a = secretKeySpec;
        if (!hc.c(1)) {
            throw new GeneralSecurityException("Can not use AES-CMAC in FIPS-mode.");
        }
        Cipher cipher = (Cipher) f16689d.get();
        cipher.init(1, secretKeySpec);
        byte[] bArrB0 = g3.b0(cipher.doFinal(new byte[16]));
        this.f16691b = bArrB0;
        this.f16692c = g3.b0(bArrB0);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.n9
    public final byte[] a(int i4, byte[] bArr) throws GeneralSecurityException {
        byte[] bArrM;
        if (i4 > 16) {
            throw new InvalidAlgorithmParameterException("outputLength too large, max is 16 bytes");
        }
        if (!hc.c(1)) {
            throw new GeneralSecurityException("Can not use AES-CMAC in FIPS-mode.");
        }
        Cipher cipher = (Cipher) f16689d.get();
        cipher.init(1, this.f16690a);
        int length = bArr.length;
        int i10 = length == 0 ? 1 : ((length - 1) / 16) + 1;
        if ((i10 << 4) == bArr.length) {
            bArrM = g3.H(bArr, (i10 - 1) << 4, this.f16691b, 16);
        } else {
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, (i10 - 1) << 4, bArr.length);
            if (bArrCopyOfRange.length >= 16) {
                throw new IllegalArgumentException("x must be smaller than a block.");
            }
            byte[] bArrCopyOf = Arrays.copyOf(bArrCopyOfRange, 16);
            bArrCopyOf[bArrCopyOfRange.length] = -128;
            bArrM = g3.M(bArrCopyOf, this.f16692c);
        }
        byte[] bArr2 = new byte[16];
        byte[] bArr3 = new byte[16];
        for (int i11 = 0; i11 < i10 - 1; i11++) {
            int i12 = i11 << 4;
            for (int i13 = 0; i13 < 16; i13++) {
                bArr3[i13] = (byte) (bArr2[i13] ^ bArr[i13 + i12]);
            }
            if (cipher.doFinal(bArr3, 0, 16, bArr2) != 16) {
                throw new IllegalStateException("Cipher didn't write full block");
            }
        }
        for (int i14 = 0; i14 < 16; i14++) {
            bArr3[i14] = (byte) (bArr2[i14] ^ bArrM[i14]);
        }
        if (cipher.doFinal(bArr3, 0, 16, bArr2) == 16) {
            return 16 == i4 ? bArr2 : Arrays.copyOf(bArr2, i4);
        }
        throw new IllegalStateException("Cipher didn't write full block");
    }
}
