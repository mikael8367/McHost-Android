package oi;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends FilterInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f28810a;

    public d(InputStream inputStream) {
        super(inputStream);
        this.f28810a = 0L;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        int i4 = ((FilterInputStream) this).in.read();
        if (i4 != -1) {
            long j = this.f28810a;
            if (j >= 0) {
                this.f28810a = j + 1;
            }
        }
        return i4;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i4, int i10) throws IOException {
        int i11 = ((FilterInputStream) this).in.read(bArr, i4, i10);
        if (i11 > 0) {
            long j = this.f28810a;
            if (j >= 0) {
                this.f28810a = j + ((long) i11);
            }
        }
        return i11;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
