package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class bn1 implements lb1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final um1 f6620a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final jn1 f6621b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6622c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f6623d;

    public bn1(um1 um1Var, jn1 jn1Var, int i4, byte[] bArr) {
        this.f6620a = um1Var;
        this.f6621b = jn1Var;
        this.f6622c = i4;
        this.f6623d = bArr;
    }

    public static bn1 b(ic1 ic1Var) {
        byte[] bArrB = ((pn1) ic1Var.O.f11737b).b();
        nc1 nc1Var = ic1Var.N;
        um1 um1Var = new um1(bArrB, nc1Var.f10863c);
        String strValueOf = String.valueOf(nc1Var.f10866f);
        wc wcVar = new wc("HMAC".concat(strValueOf), new SecretKeySpec(((pn1) ic1Var.P.f11737b).b(), "HMAC"));
        int i4 = nc1Var.f10864d;
        return new bn1(um1Var, new jn1(wcVar, i4), i4, ic1Var.Q.b());
    }

    @Override // com.google.android.gms.internal.ads.lb1
    public final byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        byte[] bArr3 = this.f6623d;
        int length2 = bArr3.length;
        int i4 = this.f6622c;
        if (length < i4 + length2) {
            throw new GeneralSecurityException("Decryption failed (ciphertext too short).");
        }
        if (!fg1.a(bArr3, bArr)) {
            throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
        }
        int i10 = length - i4;
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, length2, i10);
        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, i10, length);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        byte[] bArrD = xm1.d(bArr2, bArrCopyOfRange, Arrays.copyOf(ByteBuffer.allocate(8).putLong(((long) bArr2.length) * 8).array(), 8));
        jn1 jn1Var = this.f6621b;
        int i11 = jn1Var.f9450b;
        ah1 ah1Var = jn1Var.f9449a;
        byte[] bArr4 = jn1Var.f9451c;
        byte[] bArr5 = jn1Var.f9452d;
        if (!MessageDigest.isEqual(bArr5.length > 0 ? xm1.d(bArr4, ah1Var.a(i11, xm1.d(bArrD, bArr5))) : xm1.d(bArr4, ah1Var.a(i11, bArrD)), bArrCopyOfRange2)) {
            throw new GeneralSecurityException("invalid MAC");
        }
        int length3 = bArrCopyOfRange.length;
        um1 um1Var = this.f6620a;
        int i12 = um1Var.f13638b;
        if (length3 < i12) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        byte[] bArr6 = new byte[i12];
        System.arraycopy(bArrCopyOfRange, 0, bArr6, 0, i12);
        int i13 = length3 - i12;
        byte[] bArr7 = new byte[i13];
        Cipher cipher = (Cipher) um1.f13636d.get();
        byte[] bArr8 = new byte[um1Var.f13639c];
        System.arraycopy(bArr6, 0, bArr8, 0, i12);
        cipher.init(2, um1Var.f13637a, new IvParameterSpec(bArr8));
        if (cipher.doFinal(bArrCopyOfRange, i12, i13, bArr7, 0) == i13) {
            return bArr7;
        }
        throw new GeneralSecurityException("stored output's length does not match input's length");
    }
}
