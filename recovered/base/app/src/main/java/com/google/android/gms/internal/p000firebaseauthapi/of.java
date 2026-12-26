package com.google.android.gms.internal.p000firebaseauthapi;

import com.google.android.gms.common.api.internal.f0;
import com.google.android.gms.internal.ads.hc;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import javax.crypto.AEADBadTagException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import l.c;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class of implements z2 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final f0 f16696e = new f0(14);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f16697a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n9 f16698b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SecretKeySpec f16699c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f16700d;

    public of(int i4, byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (!hc.c(1)) {
            throw new GeneralSecurityException("Can not use AES-EAX in FIPS-mode.");
        }
        if (i4 != 12 && i4 != 16) {
            throw new IllegalArgumentException("IV size should be either 12 or 16 bytes");
        }
        this.f16700d = i4;
        b8.E(bArr.length);
        this.f16699c = new SecretKeySpec(bArr, "AES");
        this.f16698b = g3.t(m9.B0(l9.b(bArr.length), new i7(d.a(bArr), 3)));
        this.f16697a = bArr2;
    }

    public static of c(b4 b4Var) throws GeneralSecurityException {
        if (!hc.c(1)) {
            throw new GeneralSecurityException("Can not use AES-EAX in FIPS-mode.");
        }
        d4 d4Var = b4Var.Y;
        if (d4Var.f16307c != 16) {
            throw new GeneralSecurityException(c.e(d4Var.f16307c, "AesEaxJce only supports 16 byte tag size, not "));
        }
        return new of(d4Var.f16306b, ((d) b4Var.Z.f16515b).b(), b4Var.f16223a0.b());
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.z2
    public final byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        byte[] bArr3 = this.f16697a;
        int length2 = length - bArr3.length;
        int i4 = this.f16700d;
        int i10 = (length2 - i4) - 16;
        if (i10 < 0) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        if (!y8.b(bArr3, bArr)) {
            throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
        }
        byte[] bArrD = d(0, bArr, bArr3.length, i4);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        byte[] bArrD2 = d(1, bArr2, 0, bArr2.length);
        byte[] bArrD3 = d(2, bArr, bArr3.length + i4, i10);
        int length3 = bArr.length - 16;
        byte b10 = 0;
        for (int i11 = 0; i11 < 16; i11++) {
            b10 = (byte) (b10 | (((bArr[length3 + i11] ^ bArrD2[i11]) ^ bArrD[i11]) ^ bArrD3[i11]));
        }
        if (b10 != 0) {
            throw new AEADBadTagException("tag mismatch");
        }
        Cipher cipher = (Cipher) f16696e.get();
        cipher.init(1, this.f16699c, new IvParameterSpec(bArrD));
        return cipher.doFinal(bArr, bArr3.length + i4, i10);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.z2
    public final byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        byte[] bArr3 = this.f16697a;
        int length2 = Integer.MAX_VALUE - bArr3.length;
        int i4 = this.f16700d;
        if (length > (length2 - i4) - 16) {
            throw new GeneralSecurityException("plaintext too long");
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr3, bArr3.length + i4 + bArr.length + 16);
        byte[] bArrA = v8.a(i4);
        System.arraycopy(bArrA, 0, bArrCopyOf, bArr3.length, i4);
        byte[] bArrD = d(0, bArrA, 0, bArrA.length);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        byte[] bArrD2 = d(1, bArr2, 0, bArr2.length);
        Cipher cipher = (Cipher) f16696e.get();
        cipher.init(1, this.f16699c, new IvParameterSpec(bArrD));
        cipher.doFinal(bArr, 0, bArr.length, bArrCopyOf, bArr3.length + i4);
        byte[] bArrD3 = d(2, bArrCopyOf, bArr3.length + i4, bArr.length);
        int length3 = bArr3.length + bArr.length + i4;
        for (int i10 = 0; i10 < 16; i10++) {
            bArrCopyOf[length3 + i10] = (byte) ((bArrD2[i10] ^ bArrD[i10]) ^ bArrD3[i10]);
        }
        return bArrCopyOf;
    }

    public final byte[] d(int i4, byte[] bArr, int i10, int i11) {
        byte[] bArr2 = new byte[i11 + 16];
        bArr2[15] = (byte) i4;
        System.arraycopy(bArr, i10, bArr2, 16, i11);
        return this.f16698b.a(16, bArr2);
    }
}
