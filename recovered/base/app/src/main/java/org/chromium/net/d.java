package org.chromium.net;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class d extends UploadDataProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile FileChannel f29517a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f29518b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f29519c = new Object();

    public d(c cVar) {
        this.f29518b = cVar;
    }

    @Override // org.chromium.net.UploadDataProvider, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        FileChannel fileChannel = this.f29517a;
        if (fileChannel != null) {
            fileChannel.close();
        }
    }

    @Override // org.chromium.net.UploadDataProvider
    public final long getLength() {
        return k().size();
    }

    public final FileChannel k() {
        if (this.f29517a == null) {
            synchronized (this.f29519c) {
                try {
                    if (this.f29517a == null) {
                        this.f29517a = this.f29518b.f();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.f29517a;
    }

    @Override // org.chromium.net.UploadDataProvider
    public final void read(UploadDataSink uploadDataSink, ByteBuffer byteBuffer) throws IOException {
        if (!byteBuffer.hasRemaining()) {
            throw new IllegalStateException("Cronet passed a buffer with no bytes remaining");
        }
        FileChannel fileChannelK = k();
        int i4 = 0;
        while (i4 == 0) {
            int i10 = fileChannelK.read(byteBuffer);
            if (i10 == -1) {
                break;
            } else {
                i4 += i10;
            }
        }
        uploadDataSink.onReadSucceeded(false);
    }

    @Override // org.chromium.net.UploadDataProvider
    public final void rewind(UploadDataSink uploadDataSink) throws IOException {
        k().position(0L);
        uploadDataSink.onRewindSucceeded();
    }
}
