package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d11 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f7106a = StandardCharsets.UTF_8;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Cipher f7107b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f7108c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Object f7109d = new Object();

    public static byte[] a(String str, byte[] bArr) {
        byte[] bArrDoFinal;
        int length = bArr.length;
        try {
            byte[] bArrB = s80.B(str, false);
            int length2 = bArrB.length;
            if (length2 <= 16) {
                throw new c11();
            }
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length2);
            byteBufferAllocate.put(bArrB);
            byteBufferAllocate.flip();
            byte[] bArr2 = new byte[16];
            byte[] bArr3 = new byte[length2 - 16];
            byteBufferAllocate.get(bArr2);
            byteBufferAllocate.get(bArr3);
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
            synchronized (f7108c) {
                b().init(2, secretKeySpec, new IvParameterSpec(bArr2));
                bArrDoFinal = b().doFinal(bArr3);
            }
            return bArrDoFinal;
        } catch (IllegalArgumentException | InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException e10) {
            throw new c11(e10);
        }
    }

    public static final Cipher b() {
        Cipher cipher;
        synchronized (f7109d) {
            try {
                if (f7107b == null) {
                    f7107b = Cipher.getInstance("AES/CBC/PKCS5Padding");
                }
                cipher = f7107b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return cipher;
    }
}
