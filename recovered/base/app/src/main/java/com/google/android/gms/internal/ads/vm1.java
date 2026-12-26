package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import javax.crypto.AEADBadTagException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class vm1 implements lb1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final com.google.android.gms.common.api.internal.f0 f13938e = new com.google.android.gms.common.api.internal.f0(7);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f13939a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ah1 f13940b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SecretKeySpec f13941c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f13942d;

    public vm1(int i4, byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (!bp1.t(1)) {
            throw new GeneralSecurityException("Can not use AES-EAX in FIPS-mode.");
        }
        if (i4 != 12 && i4 != 16) {
            throw new IllegalArgumentException("IV size should be either 12 or 16 bytes");
        }
        this.f13942d = i4;
        int length = bArr.length;
        on1.b(length);
        this.f13941c = new SecretKeySpec(bArr, "AES");
        this.f13940b = hn1.c(yg1.H(zg1.b(length), new ps0(pn1.a(bArr), 9)));
        this.f13939a = bArr2;
    }

    public static vm1 b(oc1 oc1Var) throws GeneralSecurityException {
        if (!bp1.t(1)) {
            throw new GeneralSecurityException("Can not use AES-EAX in FIPS-mode.");
        }
        oc1Var.getClass();
        return new vm1(oc1Var.N.f12395b, ((pn1) oc1Var.O.f11737b).b(), oc1Var.P.b());
    }

    @Override // com.google.android.gms.internal.ads.lb1
    public final byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        byte[] bArr3 = this.f13939a;
        int length2 = bArr3.length;
        int i4 = this.f13942d;
        int i10 = ((length - length2) - i4) - 16;
        if (i10 < 0) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        if (!fg1.a(bArr3, bArr)) {
            throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
        }
        byte[] bArrC = c(0, bArr, length2, i4);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        byte[] bArrC2 = c(1, bArr2, 0, bArr2.length);
        byte[] bArrC3 = c(2, bArr, length2 + i4, i10);
        int i11 = length - 16;
        byte b10 = 0;
        for (int i12 = 0; i12 < 16; i12++) {
            b10 = (byte) (b10 | (((bArr[i11 + i12] ^ bArrC2[i12]) ^ bArrC[i12]) ^ bArrC3[i12]));
        }
        if (b10 != 0) {
            throw new AEADBadTagException("tag mismatch");
        }
        Cipher cipher = (Cipher) f13938e.get();
        cipher.init(1, this.f13941c, new IvParameterSpec(bArrC));
        return cipher.doFinal(bArr, bArr3.length + i4, i10);
    }

    public final byte[] c(int i4, byte[] bArr, int i10, int i11) {
        byte[] bArr2 = new byte[i11 + 16];
        bArr2[15] = (byte) i4;
        System.arraycopy(bArr, i10, bArr2, 16, i11);
        return this.f13940b.a(16, bArr2);
    }
}
