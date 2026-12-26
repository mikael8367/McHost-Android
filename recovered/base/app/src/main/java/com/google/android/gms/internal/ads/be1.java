package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class be1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f6551a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6552b;

    public be1(byte[] bArr, int i4, int i10) throws InvalidKeyException {
        switch (i10) {
            case 1:
                if (bArr.length != 32) {
                    throw new InvalidKeyException("The key length in bytes must be 32.");
                }
                this.f6551a = com.google.android.gms.internal.p000firebaseauthapi.g5.d(bArr);
                this.f6552b = i4;
                return;
            default:
                if (bArr.length != 32) {
                    throw new InvalidKeyException("The key length in bytes must be 32.");
                }
                this.f6551a = zd1.c(bArr);
                this.f6552b = i4;
                return;
        }
    }

    public abstract int a();

    public ByteBuffer b(int i4, byte[] bArr) {
        int[] iArrD = d(com.google.android.gms.internal.p000firebaseauthapi.g5.d(bArr), i4);
        int[] iArr = (int[]) iArrD.clone();
        com.google.android.gms.internal.p000firebaseauthapi.g5.b(iArr);
        for (int i10 = 0; i10 < iArrD.length; i10++) {
            iArrD[i10] = iArrD[i10] + iArr[i10];
        }
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(64).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.asIntBuffer().put(iArrD, 0, 16);
        return byteBufferOrder;
    }

    public void c(byte[] bArr, ByteBuffer byteBuffer, ByteBuffer byteBuffer2) throws GeneralSecurityException {
        if (bArr.length != a()) {
            throw new GeneralSecurityException(l.c.e(a(), "The nonce length (in bytes) must be "));
        }
        int iRemaining = byteBuffer2.remaining();
        int i4 = iRemaining / 64;
        int i10 = i4 + 1;
        for (int i11 = 0; i11 < i10; i11++) {
            ByteBuffer byteBufferB = b(this.f6552b + i11, bArr);
            if (i11 == i4) {
                com.google.android.gms.internal.p000firebaseauthapi.g3.y(byteBuffer, byteBuffer2, byteBufferB, iRemaining % 64);
            } else {
                com.google.android.gms.internal.p000firebaseauthapi.g3.y(byteBuffer, byteBuffer2, byteBufferB, 64);
            }
        }
    }

    public abstract int[] d(int[] iArr, int i4);

    public abstract int e();

    public ByteBuffer f(int i4, byte[] bArr) {
        int[] iArrD = d(zd1.c(bArr), i4);
        int[] iArr = (int[]) iArrD.clone();
        zd1.a(iArr);
        for (int i10 = 0; i10 < 16; i10++) {
            iArrD[i10] = iArrD[i10] + iArr[i10];
        }
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(64).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.asIntBuffer().put(iArrD, 0, 16);
        return byteBufferOrder;
    }
}
