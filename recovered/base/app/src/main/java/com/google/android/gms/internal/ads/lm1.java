package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.security.PublicKey;
import java.security.Signature;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.X509EncodedKeySpec;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class lm1 implements ac1 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final byte[] f10273f = {48, 42, 48, 5, 6, 3, 43, 101, 112, 3, 33, 0};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10274a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f10275b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f10276c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final PublicKey f10277d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Serializable f10278e;

    public /* synthetic */ lm1(RSAPublicKey rSAPublicKey, gn1 gn1Var, byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (ne1.a()) {
            throw new GeneralSecurityException("Conscrypt is not available, and we cannot use Java Implementation of RSA-PKCS1.5 in FIPS-mode.");
        }
        on1.c(gn1Var);
        on1.e(rSAPublicKey.getModulus().bitLength());
        on1.f(rSAPublicKey.getPublicExponent());
        this.f10277d = rSAPublicKey;
        this.f10278e = gn1Var;
        this.f10275b = bArr;
        this.f10276c = bArr2;
    }

    public static lm1 b(ll1 ll1Var) throws GeneralSecurityException {
        Provider providerJ = r41.j();
        if (providerJ == null) {
            throw new NoSuchProviderException("Ed25519VerifyJce requires the Conscrypt provider.");
        }
        if (bp1.t(1)) {
            return new lm1(ll1Var.O.b(), ll1Var.P.b(), ll1Var.N.f9079a.equals(mc1.O) ? new byte[]{0} : new byte[0], providerJ);
        }
        throw new GeneralSecurityException("Can not use Ed25519 in FIPS-mode.");
    }

    @Override // com.google.android.gms.internal.ads.ac1
    public final void a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        switch (this.f10274a) {
            case 0:
                byte[] bArr3 = this.f10275b;
                int length = bArr3.length;
                if (bArr.length != length + 64) {
                    throw new GeneralSecurityException("Invalid signature length: 64");
                }
                if (!fg1.a(bArr3, bArr)) {
                    throw new GeneralSecurityException("Invalid signature (output prefix mismatch)");
                }
                Signature signature = Signature.getInstance("Ed25519", (Provider) this.f10278e);
                signature.initVerify(this.f10277d);
                signature.update(bArr2);
                signature.update(this.f10276c);
                try {
                    if (signature.verify(bArr, length, 64)) {
                        return;
                    }
                } catch (RuntimeException unused) {
                }
                throw new GeneralSecurityException("Signature check failed.");
            default:
                byte[] bArr4 = this.f10275b;
                int length2 = bArr4.length;
                if (length2 == 0) {
                    c(bArr, bArr2);
                    return;
                } else {
                    if (!fg1.a(bArr4, bArr)) {
                        throw new GeneralSecurityException("Invalid signature (output prefix mismatch)");
                    }
                    c(Arrays.copyOfRange(bArr, length2, bArr.length), bArr2);
                    return;
                }
        }
    }

    public void c(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArrC;
        int i4;
        RSAPublicKey rSAPublicKey = (RSAPublicKey) this.f10277d;
        BigInteger publicExponent = rSAPublicKey.getPublicExponent();
        BigInteger modulus = rSAPublicKey.getModulus();
        int iBitLength = (modulus.bitLength() + 7) / 8;
        if (iBitLength != bArr.length) {
            throw new GeneralSecurityException("invalid signature's length");
        }
        BigInteger bigInteger = new BigInteger(1, bArr);
        if (bigInteger.compareTo(modulus) >= 0) {
            throw new GeneralSecurityException("signature out of range");
        }
        byte[] bArrV = iz.v(bigInteger.modPow(publicExponent, modulus), iBitLength);
        gn1 gn1Var = (gn1) this.f10278e;
        on1.c(gn1Var);
        MessageDigest messageDigest = (MessageDigest) dn1.f7343e.f7346a.zza(nn1.b(gn1Var));
        messageDigest.update(bArr2);
        byte[] bArr3 = this.f10276c;
        if (bArr3.length != 0) {
            messageDigest.update(bArr3);
        }
        byte[] bArrDigest = messageDigest.digest();
        int iOrdinal = gn1Var.ordinal();
        int i10 = 2;
        if (iOrdinal == 2) {
            bArrC = ft1.c("3031300d060960864801650304020105000420");
        } else if (iOrdinal == 3) {
            bArrC = ft1.c("3041300d060960864801650304020205000430");
        } else {
            if (iOrdinal != 4) {
                throw new GeneralSecurityException("Unsupported hash ".concat(gn1Var.toString()));
            }
            bArrC = ft1.c("3051300d060960864801650304020305000440");
        }
        int length = bArrC.length + bArrDigest.length;
        if (iBitLength < length + 11) {
            throw new GeneralSecurityException("intended encoded message length too short");
        }
        byte[] bArr4 = new byte[iBitLength];
        bArr4[0] = 0;
        bArr4[1] = 1;
        int i11 = 0;
        while (true) {
            i4 = i10 + 1;
            if (i11 >= (iBitLength - length) - 3) {
                break;
            }
            bArr4[i10] = -1;
            i11++;
            i10 = i4;
        }
        bArr4[i10] = 0;
        int length2 = bArrC.length;
        System.arraycopy(bArrC, 0, bArr4, i4, length2);
        System.arraycopy(bArrDigest, 0, bArr4, i4 + length2, bArrDigest.length);
        if (!MessageDigest.isEqual(bArrV, bArr4)) {
            throw new GeneralSecurityException("invalid signature");
        }
    }

    public lm1(byte[] bArr, byte[] bArr2, byte[] bArr3, Provider provider) throws GeneralSecurityException {
        if (bp1.t(1)) {
            if (bArr.length == 32) {
                this.f10277d = KeyFactory.getInstance("Ed25519", provider).generatePublic(new X509EncodedKeySpec(xm1.d(f10273f, bArr)));
                this.f10275b = bArr2;
                this.f10276c = bArr3;
                this.f10278e = provider;
                return;
            }
            throw new IllegalArgumentException("Given public key's length is not 32.");
        }
        throw new GeneralSecurityException("Can not use Ed25519 in FIPS-mode.");
    }
}
