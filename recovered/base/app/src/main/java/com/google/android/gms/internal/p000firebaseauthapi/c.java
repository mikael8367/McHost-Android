package com.google.android.gms.internal.p000firebaseauthapi;

import com.google.android.gms.internal.ads.hc;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Arrays;
import java.util.Iterator;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c implements z2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16269a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f16270b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f16271c;

    public c(j5 j5Var, n8 n8Var) {
        this.f16269a = 2;
        this.f16271c = j5Var;
        this.f16270b = n8Var;
    }

    public static c c(e4 e4Var) throws GeneralSecurityException {
        g4 g4Var = e4Var.Y;
        if (g4Var.f16451b != 12) {
            throw new GeneralSecurityException(l.c.e(g4Var.f16451b, "Expected IV Size 12, got "));
        }
        if (g4Var.f16452c == 16) {
            return new c(((d) e4Var.Z.f16515b).b(), e4Var.f16382a0);
        }
        throw new GeneralSecurityException(l.c.e(g4Var.f16452c, "Expected tag Size 16, got "));
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.z2
    public final byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        switch (this.f16269a) {
            case 0:
                byte[] bArr3 = (byte[]) this.f16270b;
                if (bArr3.length == 0) {
                    return d(bArr, bArr2);
                }
                if (y8.b(bArr3, bArr)) {
                    return d(Arrays.copyOfRange(bArr, bArr3.length, bArr.length), bArr2);
                }
                throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
            case 1:
                z2 z2Var = (z2) this.f16271c;
                byte[] bArr4 = (byte[]) this.f16270b;
                if (bArr4.length == 0) {
                    return z2Var.a(bArr, bArr2);
                }
                if (y8.b(bArr4, bArr)) {
                    return z2Var.a(Arrays.copyOfRange(bArr, 5, bArr.length), bArr2);
                }
                throw new GeneralSecurityException("wrong prefix");
            case 2:
                Iterator it = ((n8) this.f16270b).a(bArr).iterator();
                while (it.hasNext()) {
                    try {
                        return ((j5) it.next()).f16537a.a(bArr, bArr2);
                    } catch (GeneralSecurityException unused) {
                    }
                }
                throw new GeneralSecurityException("decryption failed");
            case 3:
                byte[] bArr5 = (byte[]) this.f16270b;
                if (bArr == null) {
                    throw new NullPointerException("ciphertext is null");
                }
                if (bArr.length < bArr5.length + 28) {
                    throw new GeneralSecurityException("ciphertext too short");
                }
                if (!y8.b(bArr5, bArr)) {
                    throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
                }
                AlgorithmParameterSpec algorithmParameterSpecA = d5.a(bArr, bArr5.length, 12);
                Cipher cipherB = d5.b();
                cipherB.init(2, (SecretKeySpec) this.f16271c, algorithmParameterSpecA);
                if (bArr2 != null && bArr2.length != 0) {
                    cipherB.updateAAD(bArr2);
                }
                return cipherB.doFinal(bArr, bArr5.length + 12, (bArr.length - bArr5.length) - 12);
            default:
                byte[] bArr6 = (byte[]) this.f16270b;
                if (bArr6.length == 0) {
                    return e(bArr, bArr2);
                }
                if (y8.b(bArr6, bArr)) {
                    return e(Arrays.copyOfRange(bArr, bArr6.length, bArr.length), bArr2);
                }
                throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.z2
    public final byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        switch (this.f16269a) {
            case 0:
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArr.length + 40);
                byte[] bArrA = v8.a(24);
                byteBufferAllocate.put(bArrA);
                ((i5) this.f16271c).j(byteBufferAllocate, bArrA, bArr, bArr2);
                byte[] bArrArray = byteBufferAllocate.array();
                byte[] bArr3 = (byte[]) this.f16270b;
                return bArr3.length == 0 ? bArrArray : g3.J(bArr3, bArrArray);
            case 1:
                z2 z2Var = (z2) this.f16271c;
                byte[] bArr4 = (byte[]) this.f16270b;
                return bArr4.length == 0 ? z2Var.b(bArr, bArr2) : g3.J(bArr4, z2Var.b(bArr, bArr2));
            case 2:
                byte[] bArrB = ((j5) this.f16271c).f16537a.b(bArr, bArr2);
                int length = bArr.length;
                return bArrB;
            case 3:
                byte[] bArr5 = (byte[]) this.f16270b;
                if (bArr == null) {
                    throw new NullPointerException("plaintext is null");
                }
                byte[] bArrA2 = v8.a(12);
                AlgorithmParameterSpec algorithmParameterSpecA = d5.a(bArrA2, 0, bArrA2.length);
                Cipher cipherB = d5.b();
                cipherB.init(1, (SecretKeySpec) this.f16271c, algorithmParameterSpecA);
                if (bArr2 != null && bArr2.length != 0) {
                    cipherB.updateAAD(bArr2);
                }
                int outputSize = cipherB.getOutputSize(bArr.length);
                if (outputSize > 2147483635 - bArr5.length) {
                    throw new GeneralSecurityException("plaintext too long");
                }
                byte[] bArrCopyOf = Arrays.copyOf(bArr5, bArr5.length + 12 + outputSize);
                System.arraycopy(bArrA2, 0, bArrCopyOf, bArr5.length, 12);
                if (cipherB.doFinal(bArr, 0, bArr.length, bArrCopyOf, bArr5.length + 12) == outputSize) {
                    return bArrCopyOf;
                }
                throw new GeneralSecurityException("not enough data written");
            default:
                ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(bArr.length + 28);
                byte[] bArrA3 = v8.a(12);
                byteBufferAllocate2.put(bArrA3);
                ((i5) this.f16271c).j(byteBufferAllocate2, bArrA3, bArr, bArr2);
                byte[] bArrArray2 = byteBufferAllocate2.array();
                byte[] bArr6 = (byte[]) this.f16270b;
                return bArr6.length == 0 ? bArrArray2 : g3.J(bArr6, bArrArray2);
        }
    }

    public byte[] d(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length < 40) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, 24);
        return ((i5) this.f16271c).k(ByteBuffer.wrap(bArr, 24, bArr.length - 24), bArrCopyOf, bArr2);
    }

    public byte[] e(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length < 28) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, 12);
        return ((i5) this.f16271c).k(ByteBuffer.wrap(bArr, 12, bArr.length - 12), bArrCopyOf, bArr2);
    }

    public c(int i4, byte[] bArr, byte[] bArr2) {
        this.f16269a = i4;
        switch (i4) {
            case 4:
                this.f16271c = new i5(bArr, 0);
                this.f16270b = bArr2;
                break;
            default:
                this.f16271c = new i5(bArr, 1);
                this.f16270b = bArr2;
                break;
        }
    }

    public c(z2 z2Var, byte[] bArr) {
        this.f16269a = 1;
        this.f16271c = z2Var;
        if (bArr.length != 0 && bArr.length != 5) {
            throw new IllegalArgumentException("identifier has an invalid length");
        }
        this.f16270b = bArr;
    }

    public c(byte[] bArr, d dVar) throws GeneralSecurityException {
        this.f16269a = 3;
        if (hc.b(2)) {
            this.f16271c = d5.c(bArr);
            this.f16270b = dVar.b();
            return;
        }
        throw new GeneralSecurityException("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
    }
}
