package com.google.android.gms.internal.p000firebaseauthapi;

import com.google.android.gms.internal.ads.be1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h5 extends be1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f16472c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h5(byte[] bArr, int i4, int i10) {
        super(bArr, i4, 1);
        this.f16472c = i10;
    }

    @Override // com.google.android.gms.internal.ads.be1
    public final int a() {
        switch (this.f16472c) {
            case 0:
                return 12;
            default:
                return 24;
        }
    }

    @Override // com.google.android.gms.internal.ads.be1
    public final int[] d(int[] iArr, int i4) {
        switch (this.f16472c) {
            case 0:
                if (iArr.length != 3) {
                    throw new IllegalArgumentException(String.format("ChaCha20 uses 96-bit nonces, but got a %d-bit nonce", Integer.valueOf(iArr.length << 5)));
                }
                int[] iArr2 = new int[16];
                int[] iArr3 = g5.f16454a;
                System.arraycopy(iArr3, 0, iArr2, 0, iArr3.length);
                System.arraycopy(this.f6551a, 0, iArr2, iArr3.length, 8);
                iArr2[12] = i4;
                System.arraycopy(iArr, 0, iArr2, 13, iArr.length);
                return iArr2;
            default:
                if (iArr.length != 6) {
                    throw new IllegalArgumentException(String.format("XChaCha20 uses 192-bit nonces, but got a %d-bit nonce", Integer.valueOf(iArr.length << 5)));
                }
                int[] iArr4 = new int[16];
                int[] iArrE = g5.e(this.f6551a, iArr);
                int[] iArr5 = g5.f16454a;
                System.arraycopy(iArr5, 0, iArr4, 0, iArr5.length);
                System.arraycopy(iArrE, 0, iArr4, iArr5.length, 8);
                iArr4[12] = i4;
                iArr4[13] = 0;
                iArr4[14] = iArr[4];
                iArr4[15] = iArr[5];
                return iArr4;
        }
    }
}
