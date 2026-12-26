package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ri extends qi {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public MessageDigest f12425d;

    public final byte[] s(String str) {
        byte[] bArr;
        byte[] bArrArray;
        String[] strArrSplit = str.split(" ");
        int length = strArrSplit.length;
        int i4 = 4;
        if (length == 1) {
            int iH = bp1.h(strArrSplit[0]);
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
            byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
            byteBufferAllocate.putInt(iH);
            bArrArray = byteBufferAllocate.array();
        } else {
            if (length < 5) {
                bArr = new byte[length + length];
                for (int i10 = 0; i10 < strArrSplit.length; i10++) {
                    int iH2 = bp1.h(strArrSplit[i10]);
                    int i11 = (iH2 >> 16) ^ ((char) iH2);
                    byte b10 = (byte) i11;
                    byte b11 = (byte) (i11 >> 8);
                    int i12 = i10 + i10;
                    bArr[i12] = new byte[]{b10, b11}[0];
                    bArr[i12 + 1] = b11;
                }
            } else {
                bArr = new byte[length];
                for (int i13 = 0; i13 < strArrSplit.length; i13++) {
                    int iH3 = bp1.h(strArrSplit[i13]);
                    bArr[i13] = (byte) ((iH3 >> 24) ^ (((iH3 & 255) ^ ((iH3 >> 8) & 255)) ^ ((iH3 >> 16) & 255)));
                }
            }
            bArrArray = bArr;
        }
        this.f12425d = n();
        synchronized (this.f12058c) {
            try {
                MessageDigest messageDigest = this.f12425d;
                if (messageDigest == null) {
                    return new byte[0];
                }
                messageDigest.reset();
                this.f12425d.update(bArrArray);
                byte[] bArrDigest = this.f12425d.digest();
                int length2 = bArrDigest.length;
                if (length2 <= 4) {
                    i4 = length2;
                }
                byte[] bArr2 = new byte[i4];
                System.arraycopy(bArrDigest, 0, bArr2, 0, i4);
                return bArr2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
