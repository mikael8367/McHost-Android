package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v01 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f13732a;

    public v01(byte[] bArr, int i4) {
        switch (i4) {
            case 1:
                this.f13732a = bArr;
                break;
            default:
                this.f13732a = new byte[256];
                for (int i10 = 0; i10 < 256; i10++) {
                    this.f13732a[i10] = (byte) i10;
                }
                int i11 = 0;
                for (int i12 = 0; i12 < 256; i12++) {
                    byte[] bArr2 = this.f13732a;
                    byte b10 = bArr2[i12];
                    i11 = (i11 + b10 + bArr[i12 % bArr.length]) & 255;
                    bArr2[i12] = bArr2[i11];
                    bArr2[i11] = b10;
                }
                break;
        }
    }
}
