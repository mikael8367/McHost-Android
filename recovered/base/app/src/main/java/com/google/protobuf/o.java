package com.google.protobuf;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18543a;

    @Override // com.google.protobuf.q
    public final byte[] a(byte[] bArr, int i4, int i10) {
        switch (this.f18543a) {
            case 0:
                return Arrays.copyOfRange(bArr, i4, i10 + i4);
            default:
                byte[] bArr2 = new byte[i10];
                System.arraycopy(bArr, i4, bArr2, 0, i10);
                return bArr2;
        }
    }
}
