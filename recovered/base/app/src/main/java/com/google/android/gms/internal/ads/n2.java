package com.google.android.gms.internal.ads;

import com.google.protobuf.CodedOutputStream;
import java.io.EOFException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n2 implements l3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f10743a = new byte[CodedOutputStream.DEFAULT_BUFFER_SIZE];

    @Override // com.google.android.gms.internal.ads.l3
    public final int c(zt1 zt1Var, int i4, boolean z2) throws EOFException {
        int iF = zt1Var.f(this.f10743a, 0, Math.min(CodedOutputStream.DEFAULT_BUFFER_SIZE, i4));
        if (iF != -1) {
            return iF;
        }
        if (z2) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // com.google.android.gms.internal.ads.l3
    public final void f(bn0 bn0Var, int i4, int i10) {
        bn0Var.G(i4);
    }

    @Override // com.google.android.gms.internal.ads.l3
    public final void b(jy1 jy1Var) {
    }

    @Override // com.google.android.gms.internal.ads.l3
    public final void e(long j, int i4, int i10, int i11, j3 j3Var) {
    }
}
