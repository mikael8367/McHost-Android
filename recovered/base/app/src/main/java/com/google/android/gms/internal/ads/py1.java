package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class py1 extends cu1 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f11791i;
    public int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f11792k;

    @Override // com.google.android.gms.internal.ads.cu1
    public final void j() {
        super.j();
        this.j = 0;
    }

    public final int o() {
        return this.j;
    }

    public final boolean p() {
        return this.j > 0;
    }

    public final boolean q(cu1 cu1Var) {
        ByteBuffer byteBuffer;
        iz.l(!cu1Var.i(1073741824));
        iz.l(!cu1Var.i(268435456));
        iz.l(!cu1Var.i(4));
        if (p()) {
            if (this.j >= this.f11792k) {
                return false;
            }
            ByteBuffer byteBuffer2 = cu1Var.f7010e;
            if (byteBuffer2 != null && (byteBuffer = this.f7010e) != null) {
                if (byteBuffer2.remaining() + byteBuffer.position() > 3072000) {
                    return false;
                }
            }
        }
        int i4 = this.j;
        this.j = i4 + 1;
        if (i4 == 0) {
            this.f7011f = cu1Var.f7011f;
            if (cu1Var.i(1)) {
                this.f12996b = 1;
            }
        }
        ByteBuffer byteBuffer3 = cu1Var.f7010e;
        if (byteBuffer3 != null) {
            k(byteBuffer3.remaining());
            this.f7010e.put(byteBuffer3);
        }
        this.f11791i = cu1Var.f7011f;
        return true;
    }
}
