package com.google.protobuf;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g0 extends e0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ByteBuffer f18471e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f18472f;

    public g0(ByteBuffer byteBuffer) {
        super(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), byteBuffer.remaining());
        this.f18471e = byteBuffer;
        this.f18472f = byteBuffer.position();
    }

    @Override // com.google.protobuf.e0, com.google.protobuf.CodedOutputStream
    public final void flush() {
        this.f18471e.position(getTotalBytesWritten() + this.f18472f);
    }
}
