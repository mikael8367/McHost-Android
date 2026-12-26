package com.google.android.gms.internal.ads;

import java.io.Closeable;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class mz implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ByteBuffer f10724a;

    public mz(ByteBuffer byteBuffer) {
        this.f10724a = byteBuffer.duplicate();
    }

    public final long I() {
        return this.f10724a.position();
    }

    public final int k(ByteBuffer byteBuffer) {
        ByteBuffer byteBuffer2 = this.f10724a;
        if (byteBuffer2.remaining() == 0 && byteBuffer.remaining() > 0) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), byteBuffer2.remaining());
        byte[] bArr = new byte[iMin];
        byteBuffer2.get(bArr);
        byteBuffer.put(bArr);
        return iMin;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
