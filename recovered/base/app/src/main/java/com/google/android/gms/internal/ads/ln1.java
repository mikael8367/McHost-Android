package com.google.android.gms.internal.ads;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.interfaces.RSAPublicKey;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ln1 implements ac1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RSAPublicKey f10285a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final gn1 f10286b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final gn1 f10287c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f10288d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f10289e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[] f10290f;

    public /* synthetic */ ln1(RSAPublicKey rSAPublicKey, gn1 gn1Var, gn1 gn1Var2, int i4, byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (ne1.a()) {
            throw new GeneralSecurityException("Can not use RSA PSS in FIPS-mode, as BoringCrypto module is not available.");
        }
        on1.c(gn1Var);
        if (!gn1Var.equals(gn1Var2)) {
            throw new GeneralSecurityException("sigHash and mgf1Hash must be the same");
        }
        on1.e(rSAPublicKey.getModulus().bitLength());
        on1.f(rSAPublicKey.getPublicExponent());
        this.f10285a = rSAPublicKey;
        this.f10286b = gn1Var;
        this.f10287c = gn1Var2;
        this.f10288d = i4;
        this.f10289e = bArr;
        this.f10290f = bArr2;
    }

    @Override // com.google.android.gms.internal.ads.ac1
    public final void a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.f10289e;
        int length = bArr3.length;
        if (length == 0) {
            b(bArr, bArr2);
        } else {
            if (!fg1.a(bArr3, bArr)) {
                throw new GeneralSecurityException("Invalid signature (output prefix mismatch)");
            }
            b(Arrays.copyOfRange(bArr, length, bArr.length), bArr2);
        }
    }

    public final void b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        RSAPublicKey rSAPublicKey = this.f10285a;
        BigInteger publicExponent = rSAPublicKey.getPublicExponent();
        BigInteger modulus = rSAPublicKey.getModulus();
        int iBitLength = modulus.bitLength() + 7;
        int iBitLength2 = modulus.bitLength() + 6;
        if (iBitLength / 8 != bArr.length) {
            throw new GeneralSecurityException("invalid signature's length");
        }
        BigInteger bigInteger = new BigInteger(1, bArr);
        if (bigInteger.compareTo(modulus) >= 0) {
            throw new GeneralSecurityException("signature out of range");
        }
        byte[] bArrV = iz.v(bigInteger.modPow(publicExponent, modulus), iBitLength2 / 8);
        int iBitLength3 = modulus.bitLength() - 1;
        gn1 gn1Var = this.f10286b;
        on1.c(gn1Var);
        dn1 dn1Var = dn1.f7343e;
        MessageDigest messageDigest = (MessageDigest) dn1Var.f7346a.zza(nn1.b(gn1Var));
        messageDigest.update(bArr2);
        byte[] bArr3 = this.f10290f;
        if (bArr3.length != 0) {
            messageDigest.update(bArr3);
        }
        byte[] bArrDigest = messageDigest.digest();
        int digestLength = messageDigest.getDigestLength();
        int length = bArrV.length;
        int i4 = this.f10288d;
        if (length < digestLength + i4 + 2) {
            throw new GeneralSecurityException("inconsistent");
        }
        if (bArrV[length - 1] != -68) {
            throw new GeneralSecurityException("inconsistent");
        }
        int i10 = length - digestLength;
        int i11 = i10 - 1;
        byte[] bArrCopyOf = Arrays.copyOf(bArrV, i11);
        int length2 = bArrCopyOf.length;
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArrV, length2, length2 + digestLength);
        int i12 = 0;
        while (true) {
            long j = (((long) length) * 8) - ((long) iBitLength3);
            if (i12 < j) {
                if (((bArrCopyOf[i12 / 8] >> (7 - (i12 % 8))) & 1) != 0) {
                    throw new GeneralSecurityException("inconsistent");
                }
                i12++;
            } else {
                MessageDigest messageDigest2 = (MessageDigest) dn1Var.f7346a.zza(nn1.b(this.f10287c));
                int digestLength2 = messageDigest2.getDigestLength();
                byte[] bArr4 = new byte[i11];
                int i13 = 0;
                int i14 = 0;
                while (i13 <= (i10 - 2) / digestLength2) {
                    messageDigest2.reset();
                    messageDigest2.update(bArrCopyOfRange);
                    int i15 = i4;
                    messageDigest2.update(iz.v(BigInteger.valueOf(i13), 4));
                    byte[] bArrDigest2 = messageDigest2.digest();
                    int length3 = bArrDigest2.length;
                    System.arraycopy(bArrDigest2, 0, bArr4, i14, Math.min(length3, i11 - i14));
                    i14 += length3;
                    i13++;
                    i4 = i15;
                    messageDigest2 = messageDigest2;
                }
                int i16 = i4;
                byte[] bArr5 = new byte[i11];
                for (int i17 = 0; i17 < i11; i17++) {
                    bArr5[i17] = (byte) (bArr4[i17] ^ bArrCopyOf[i17]);
                }
                for (int i18 = 0; i18 <= j; i18++) {
                    int i19 = i18 / 8;
                    bArr5[i19] = (byte) ((~(1 << (7 - (i18 % 8)))) & bArr5[i19]);
                }
                int i20 = 0;
                while (true) {
                    int i21 = (i10 - i16) - 2;
                    if (i20 >= i21) {
                        if (bArr5[i21] != 1) {
                            throw new GeneralSecurityException("inconsistent");
                        }
                        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr5, i11 - i16, i11);
                        int i22 = digestLength + 8;
                        byte[] bArr6 = new byte[i22 + i16];
                        System.arraycopy(bArrDigest, 0, bArr6, 8, bArrDigest.length);
                        System.arraycopy(bArrCopyOfRange2, 0, bArr6, i22, bArrCopyOfRange2.length);
                        if (!MessageDigest.isEqual(messageDigest.digest(bArr6), bArrCopyOfRange)) {
                            throw new GeneralSecurityException("inconsistent");
                        }
                        return;
                    }
                    if (bArr5[i20] != 0) {
                        throw new GeneralSecurityException("inconsistent");
                    }
                    i20++;
                }
            }
        }
    }
}
