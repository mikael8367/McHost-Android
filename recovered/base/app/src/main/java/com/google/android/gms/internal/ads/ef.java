package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Vector;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class ef {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f7635a = StandardCharsets.UTF_8;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f7636b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static MessageDigest f7637c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Object f7638d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Object f7639e = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final CountDownLatch f7640f = new CountDownLatch(1);

    public static void a() {
        synchronized (f7639e) {
            try {
                if (!f7636b) {
                    f7636b = true;
                    new Thread(new df(0)).start();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static ze b(String str, byte[] bArr) {
        Vector vector;
        int length = bArr.length;
        if (length <= 0) {
            vector = null;
        } else {
            int i4 = length + 254;
            vector = new Vector();
            for (int i10 = 0; i10 < i4 / 255; i10++) {
                int i11 = i10 * 255;
                try {
                    int length2 = bArr.length;
                    if (length2 - i11 > 255) {
                        length2 = i11 + 255;
                    }
                    vector.add(Arrays.copyOfRange(bArr, i11, length2));
                } catch (IndexOutOfBoundsException unused) {
                }
            }
        }
        if (vector == null || vector.isEmpty()) {
            return null;
        }
        ze zeVarZ = af.z();
        int size = vector.size();
        for (int i12 = 0; i12 < size; i12++) {
            oo1 oo1VarT = qo1.t(d(str, false, (byte[]) vector.get(i12)), 0, 256);
            zeVarZ.c();
            ((af) zeVarZ.f6964b).A(oo1VarT);
        }
        byte[] bArrC = c(bArr);
        oo1 oo1Var = qo1.f12119b;
        oo1 oo1VarT2 = qo1.t(bArrC, 0, bArrC.length);
        zeVarZ.c();
        ((af) zeVarZ.f6964b).B(oo1VarT2);
        return zeVarZ;
    }

    public static byte[] c(byte[] bArr) {
        byte[] bArrDigest;
        MessageDigest messageDigest;
        synchronized (f7638d) {
            try {
                a();
                MessageDigest messageDigest2 = null;
                try {
                    if (f7640f.await(2L, TimeUnit.SECONDS) && (messageDigest = f7637c) != null) {
                        messageDigest2 = messageDigest;
                    }
                } catch (InterruptedException unused) {
                }
                if (messageDigest2 == null) {
                    throw new NoSuchAlgorithmException("Cannot compute hash");
                }
                messageDigest2.reset();
                messageDigest2.update(bArr);
                bArrDigest = f7637c.digest();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return bArrDigest;
    }

    public static byte[] d(String str, boolean z2, byte[] bArr) {
        byte[] bArrArray;
        int length = bArr.length;
        int i4 = true != z2 ? 255 : 239;
        if (length > i4) {
            zd zdVarH0 = ne.H0();
            zdVarH0.i(4096L);
            bArr = ((ne) zdVarH0.e()).b();
        }
        int i10 = i4 + 1;
        int length2 = bArr.length;
        byte b10 = (byte) length2;
        if (length2 < i4) {
            byte[] bArr2 = new byte[i4 - length2];
            new SecureRandom().nextBytes(bArr2);
            bArrArray = ByteBuffer.allocate(i10).put(b10).put(bArr).put(bArr2).array();
        } else {
            bArrArray = ByteBuffer.allocate(i10).put(b10).put(bArr).array();
        }
        if (z2) {
            bArrArray = ByteBuffer.allocate(256).put(c(bArrArray)).put(bArrArray).array();
        }
        byte[] bArr3 = new byte[256];
        ff[] ffVarArr = (ff[]) new lf(0).K2;
        int length3 = ffVarArr.length;
        for (int i11 = 0; i11 < 12; i11++) {
            ffVarArr[i11].a(bArrArray, bArr3);
        }
        if (str != null && str.length() > 0) {
            if (str.length() > 32) {
                str = str.substring(0, 32);
            }
            wy0 wy0Var = new wy0(str.getBytes(f7635a));
            int i12 = 0;
            int i13 = 0;
            for (int i14 = 0; i14 < 256; i14++) {
                byte[] bArr4 = (byte[]) wy0Var.f14356b;
                i12 = (i12 + 1) & 255;
                byte b11 = bArr4[i12];
                i13 = (i13 + b11) & 255;
                bArr4[i12] = bArr4[i13];
                bArr4[i13] = b11;
                bArr3[i14] = (byte) (bArr4[(bArr4[i12] + b11) & 255] ^ bArr3[i14]);
            }
        }
        return bArr3;
    }
}
