package com.google.android.gms.internal.p000firebaseauthapi;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.Arrays;
import javax.crypto.spec.SecretKeySpec;
import l.c;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class vf implements z2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final mf f16909a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f16910b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f16911c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f16912d;

    public vf(mf mfVar, b bVar, int i4, byte[] bArr) {
        this.f16909a = mfVar;
        this.f16910b = bVar;
        this.f16911c = i4;
        this.f16912d = bArr;
    }

    public static vf c(w3 w3Var) {
        byte[] bArrB = ((d) w3Var.Z.f16515b).b();
        a4 a4Var = w3Var.Y;
        mf mfVar = new mf(bArrB, a4Var.f16196c);
        a aVar = new a("HMAC".concat(String.valueOf(a4Var.f16199f)), new SecretKeySpec(((d) w3Var.f16917a0.f16515b).b(), "HMAC"));
        int i4 = a4Var.f16197d;
        return new vf(mfVar, new b(aVar, i4), i4, w3Var.f16918b0.b());
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.z2
    public final byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        byte[] bArr3 = this.f16912d;
        int length2 = bArr3.length;
        int i4 = this.f16911c;
        if (length < length2 + i4) {
            throw new GeneralSecurityException("Decryption failed (ciphertext too short).");
        }
        if (!y8.b(bArr3, bArr)) {
            throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, bArr3.length, bArr.length - i4);
        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, bArr.length - i4, bArr.length);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        if (!MessageDigest.isEqual(this.f16910b.a(g3.J(bArr2, bArrCopyOfRange, Arrays.copyOf(ByteBuffer.allocate(8).putLong(((long) bArr2.length) * 8).array(), 8))), bArrCopyOfRange2)) {
            throw new GeneralSecurityException("invalid MAC");
        }
        int length3 = bArrCopyOfRange.length;
        mf mfVar = this.f16909a;
        int i10 = mfVar.f16657b;
        if (length3 < i10) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        byte[] bArr4 = new byte[i10];
        System.arraycopy(bArrCopyOfRange, 0, bArr4, 0, i10);
        int length4 = bArrCopyOfRange.length;
        int i11 = mfVar.f16657b;
        byte[] bArr5 = new byte[length4 - i11];
        mfVar.a(bArrCopyOfRange, i11, bArrCopyOfRange.length - i11, bArr5, 0, bArr4, false);
        return bArr5;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.z2
    public final byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        mf mfVar = this.f16909a;
        int i4 = mfVar.f16657b;
        int i10 = Integer.MAX_VALUE - i4;
        if (length > i10) {
            throw new GeneralSecurityException(c.e(i10, "plaintext length can not exceed "));
        }
        byte[] bArr3 = new byte[bArr.length + i4];
        byte[] bArrA = v8.a(i4);
        System.arraycopy(bArrA, 0, bArr3, 0, i4);
        mfVar.a(bArr, 0, bArr.length, bArr3, mfVar.f16657b, bArrA, true);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        return g3.J(this.f16912d, bArr3, this.f16910b.a(g3.J(bArr2, bArr3, Arrays.copyOf(ByteBuffer.allocate(8).putLong(((long) bArr2.length) * 8).array(), 8))));
    }
}
