package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class cu1 extends sy0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public jy1 f7008c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final yt1 f7009d = new yt1();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ByteBuffer f7010e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f7011f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ByteBuffer f7012g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f7013h;

    static {
        r5.a("media3.decoder");
    }

    public cu1(int i4) {
        this.f7013h = i4;
    }

    public void j() {
        this.f12996b = 0;
        ByteBuffer byteBuffer = this.f7010e;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        ByteBuffer byteBuffer2 = this.f7012g;
        if (byteBuffer2 != null) {
            byteBuffer2.clear();
        }
    }

    public final void k(int i4) {
        ByteBuffer byteBuffer = this.f7010e;
        if (byteBuffer == null) {
            this.f7010e = n(i4);
            return;
        }
        int iCapacity = byteBuffer.capacity();
        int iPosition = byteBuffer.position();
        int i10 = i4 + iPosition;
        if (iCapacity >= i10) {
            this.f7010e = byteBuffer;
            return;
        }
        ByteBuffer byteBufferN = n(i10);
        byteBufferN.order(byteBuffer.order());
        if (iPosition > 0) {
            byteBuffer.flip();
            byteBufferN.put(byteBuffer);
        }
        this.f7010e = byteBufferN;
    }

    public final boolean l() {
        return i(1073741824);
    }

    public final void m() {
        ByteBuffer byteBuffer = this.f7010e;
        if (byteBuffer != null) {
            byteBuffer.flip();
        }
        ByteBuffer byteBuffer2 = this.f7012g;
        if (byteBuffer2 != null) {
            byteBuffer2.flip();
        }
    }

    public final ByteBuffer n(int i4) {
        int i10 = this.f7013h;
        if (i10 == 1) {
            return ByteBuffer.allocate(i4);
        }
        if (i10 == 2) {
            return ByteBuffer.allocateDirect(i4);
        }
        ByteBuffer byteBuffer = this.f7010e;
        int iCapacity = byteBuffer == null ? 0 : byteBuffer.capacity();
        StringBuilder sb2 = new StringBuilder(String.valueOf(iCapacity).length() + 21 + String.valueOf(i4).length() + 1);
        a4.a.t(sb2, "Buffer too small (", iCapacity, " < ", i4);
        sb2.append(")");
        throw new bu1(sb2.toString());
    }
}
