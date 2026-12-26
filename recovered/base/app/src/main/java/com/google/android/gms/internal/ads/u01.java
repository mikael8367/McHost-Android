package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u01 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MessageDigest f13396a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a41 f13397b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f13398c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f13399d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public SecureRandom f13400e;

    public u01(a41 a41Var) {
        this.f13397b = a41Var;
    }

    /* JADX WARN: Not initialized variable reg: 1, insn: 0x0039: INVOKE (r1 I:com.google.android.gms.internal.ads.z31) VIRTUAL call: com.google.android.gms.internal.ads.z31.c():void A[Catch: all -> 0x0037, MD:():void (m), TRY_ENTER] (LINE:58), block:B:25:0x0039 */
    public final void a() {
        boolean z2;
        z31 z31VarC;
        synchronized (this) {
            z2 = this.f13399d;
        }
        if (z2) {
            return;
        }
        SecureRandom secureRandom = new SecureRandom();
        synchronized (this) {
            try {
                z31 z31VarA = this.f13397b.a(202);
                try {
                    z31VarA.a();
                    this.f13400e = secureRandom;
                    this.f13396a = MessageDigest.getInstance("MD5");
                    this.f13399d = true;
                } catch (NoSuchAlgorithmException e10) {
                    z31VarA.b(e10);
                } catch (Throwable th2) {
                    z31VarA.b(th2);
                    throw th2;
                }
                z31VarA.c();
            } catch (Throwable th3) {
                z31VarC.c();
                throw th3;
            }
        }
    }

    public final byte[] b(String str, boolean z2, byte[] bArr) {
        int length = bArr.length;
        int i4 = true != z2 ? 255 : 239;
        iz.l(length <= i4);
        ByteBuffer byteBufferPut = ByteBuffer.allocate(i4 + 1).put((byte) length);
        if (length < i4) {
            int i10 = i4 - length;
            byte[] bArr2 = new byte[i10];
            this.f13400e.nextBytes(bArr2);
            bArr = Arrays.copyOf(bArr, length + i10);
            System.arraycopy(bArr2, 0, bArr, length, i10);
        }
        byte[] bArrArray = byteBufferPut.put(bArr).array();
        if (z2) {
            bArrArray = ByteBuffer.allocate(256).put(c(bArrArray)).put(bArrArray).array();
        }
        byte[] bArr3 = new byte[256];
        w01[] w01VarArr = (w01[]) new lf(1).K2;
        int length2 = w01VarArr.length;
        for (int i11 = 0; i11 < 12; i11++) {
            w01VarArr[i11].a(bArrArray, bArr3);
        }
        if (!tt.n(str)) {
            v01 v01Var = new v01(str.length() > 32 ? str.substring(0, 32).getBytes(StandardCharsets.UTF_8) : str.getBytes(StandardCharsets.UTF_8), 0);
            int i12 = 0;
            int i13 = 0;
            for (int i14 = 0; i14 < 256; i14++) {
                i12 = (i12 + 1) & 255;
                byte[] bArr4 = v01Var.f13732a;
                byte b10 = bArr4[i12];
                i13 = (i13 + b10) & 255;
                bArr4[i12] = bArr4[i13];
                bArr4[i13] = b10;
                bArr3[i14] = (byte) (bArr4[(bArr4[i12] + b10) & 255] ^ bArr3[i14]);
            }
        }
        return bArr3;
    }

    public final byte[] c(byte[] bArr) {
        byte[] bArrDigest;
        synchronized (this.f13398c) {
            this.f13396a.reset();
            this.f13396a.update(bArr);
            bArrDigest = this.f13396a.digest();
        }
        return bArrDigest;
    }

    public final ze d(String str, byte[] bArr) {
        ze zeVarZ = af.z();
        byte[] bArrC = c(bArr);
        oo1 oo1Var = qo1.f12119b;
        oo1 oo1VarT = qo1.t(bArrC, 0, bArrC.length);
        zeVarZ.c();
        ((af) zeVarZ.f6964b).B(oo1VarT);
        ArrayList arrayList = new ArrayList();
        int i4 = 0;
        while (true) {
            int length = bArr.length;
            if (i4 >= ((length - 1) / 255) + 1) {
                break;
            }
            int i10 = i4 * 255;
            int i11 = i10 + 255;
            if (length > i11) {
                length = i11;
            }
            arrayList.add(Arrays.copyOfRange(bArr, i10, length));
            i4++;
        }
        int size = arrayList.size();
        int i12 = 0;
        while (i12 < size) {
            Object obj = arrayList.get(i12);
            i12++;
            oo1 oo1VarT2 = qo1.t(b(str, false, (byte[]) obj), 0, 256);
            zeVarZ.c();
            ((af) zeVarZ.f6964b).A(oo1VarT2);
        }
        return zeVarZ;
    }
}
