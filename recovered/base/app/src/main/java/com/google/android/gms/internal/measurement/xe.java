package com.google.android.gms.internal.measurement;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class xe extends FilterInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17799a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xe(InputStream inputStream, int i4) {
        super(inputStream);
        this.f17799a = i4;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() {
        switch (this.f17799a) {
            case 1:
                break;
        }
        return super.available();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        switch (this.f17799a) {
            case 1:
                InputStream inputStream = ((FilterInputStream) this).in;
                byte[] bArr = di.c.f20336a;
                if (inputStream != null) {
                    inputStream.close();
                }
                break;
            default:
                super.close();
                break;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i4) {
        switch (this.f17799a) {
            case 1:
                synchronized (this) {
                    ((FilterInputStream) this).in.mark(i4);
                }
                return;
            default:
                super.mark(i4);
                return;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        switch (this.f17799a) {
            case 1:
                return ((FilterInputStream) this).in.markSupported();
            default:
                return super.markSupported();
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        switch (this.f17799a) {
            case 1:
                int i4 = ((FilterInputStream) this).in.read();
                k(i4 != -1 ? 1 : -1);
                return i4;
            default:
                return super.read();
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() throws IOException {
        switch (this.f17799a) {
            case 1:
                synchronized (this) {
                    try {
                        ((FilterInputStream) this).in.reset();
                    } catch (IOException e10) {
                        throw e10;
                    }
                }
                return;
            default:
                super.reset();
                return;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j) {
        switch (this.f17799a) {
            case 1:
                return ((FilterInputStream) this).in.skip(j);
            default:
                return super.skip(j);
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        switch (this.f17799a) {
            case 0:
                return ((FilterInputStream) this).in.read(bArr);
            default:
                byte[] bArr2 = di.c.f20336a;
                int i4 = ((FilterInputStream) this).in.read(bArr);
                k(i4);
                return i4;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i4, int i10) throws IOException {
        switch (this.f17799a) {
            case 1:
                int i11 = ((FilterInputStream) this).in.read(bArr, i4, i10);
                k(i11);
                return i11;
            default:
                return super.read(bArr, i4, i10);
        }
    }

    public void k(int i4) {
    }
}
