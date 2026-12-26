package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ae1 extends be1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f6207c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ae1(byte[] bArr, int i4, int i10) {
        super(bArr, i4, 0);
        this.f6207c = i10;
    }

    @Override // com.google.android.gms.internal.ads.be1
    public final int[] d(int[] iArr, int i4) {
        switch (this.f6207c) {
            case 0:
                int length = iArr.length;
                if (length != 3) {
                    throw new IllegalArgumentException(String.format("ChaCha20 uses 96-bit nonces, but got a %d-bit nonce", Integer.valueOf(length * 32)));
                }
                int[] iArr2 = new int[16];
                int[] iArr3 = zd1.f15648a;
                int length2 = iArr3.length;
                System.arraycopy(iArr3, 0, iArr2, 0, length2);
                System.arraycopy(this.f6551a, 0, iArr2, length2, 8);
                iArr2[12] = i4;
                System.arraycopy(iArr, 0, iArr2, 13, 3);
                return iArr2;
            default:
                int length3 = iArr.length;
                if (length3 != 6) {
                    throw new IllegalArgumentException(String.format("XChaCha20 uses 192-bit nonces, but got a %d-bit nonce", Integer.valueOf(length3 * 32)));
                }
                int[] iArr4 = new int[16];
                int[] iArrD = zd1.d(this.f6551a, iArr);
                int[] iArr5 = zd1.f15648a;
                int length4 = iArr5.length;
                System.arraycopy(iArr5, 0, iArr4, 0, length4);
                System.arraycopy(iArrD, 0, iArr4, length4, 8);
                iArr4[12] = i4;
                iArr4[13] = 0;
                iArr4[14] = iArr[4];
                iArr4[15] = iArr[5];
                return iArr4;
        }
    }

    @Override // com.google.android.gms.internal.ads.be1
    public final int e() {
        switch (this.f6207c) {
            case 0:
                return 12;
            default:
                return 24;
        }
    }
}
