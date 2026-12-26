package com.google.android.gms.internal.ads;

import java.io.BufferedInputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class qb extends FilterInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11972a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f11973b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f11974c;

    public qb(BufferedInputStream bufferedInputStream, long j) {
        super(bufferedInputStream);
        this.f11973b = j;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() {
        long jMin;
        switch (this.f11972a) {
            case 1:
                jMin = Math.min(((FilterInputStream) this).in.available(), this.f11973b);
                break;
            case 2:
                jMin = Math.min(((FilterInputStream) this).in.available(), this.f11973b);
                break;
            default:
                return super.available();
        }
        return (int) jMin;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i4) {
        switch (this.f11972a) {
            case 1:
                synchronized (this) {
                    ((FilterInputStream) this).in.mark(i4);
                    this.f11974c = this.f11973b;
                }
                return;
            case 2:
                synchronized (this) {
                    ((FilterInputStream) this).in.mark(i4);
                    this.f11974c = this.f11973b;
                }
                return;
            default:
                super.mark(i4);
                return;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        switch (this.f11972a) {
            case 0:
                int i4 = super.read();
                if (i4 != -1) {
                    this.f11974c++;
                }
                return i4;
            case 1:
                if (this.f11973b == 0) {
                    return -1;
                }
                int i10 = ((FilterInputStream) this).in.read();
                if (i10 != -1) {
                    this.f11973b--;
                }
                return i10;
            default:
                if (this.f11973b == 0) {
                    return -1;
                }
                int i11 = ((FilterInputStream) this).in.read();
                if (i11 != -1) {
                    this.f11973b--;
                }
                return i11;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() throws IOException {
        switch (this.f11972a) {
            case 1:
                synchronized (this) {
                    if (!((FilterInputStream) this).in.markSupported()) {
                        throw new IOException("Mark not supported");
                    }
                    if (this.f11974c == -1) {
                        throw new IOException("Mark not set");
                    }
                    ((FilterInputStream) this).in.reset();
                    this.f11973b = this.f11974c;
                }
                return;
            case 2:
                synchronized (this) {
                    if (!((FilterInputStream) this).in.markSupported()) {
                        throw new IOException("Mark not supported");
                    }
                    if (this.f11974c == -1) {
                        throw new IOException("Mark not set");
                    }
                    ((FilterInputStream) this).in.reset();
                    this.f11973b = this.f11974c;
                }
                return;
            default:
                super.reset();
                return;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j) throws IOException {
        switch (this.f11972a) {
            case 1:
                long jSkip = ((FilterInputStream) this).in.skip(Math.min(j, this.f11973b));
                this.f11973b -= jSkip;
                return jSkip;
            case 2:
                long jSkip2 = ((FilterInputStream) this).in.skip(Math.min(j, this.f11973b));
                this.f11973b -= jSkip2;
                return jSkip2;
            default:
                return super.skip(j);
        }
    }

    public qb(InputStream inputStream, long j) {
        super(inputStream);
        this.f11974c = -1L;
        inputStream.getClass();
        iz.u("limit must be non-negative", j >= 0);
        this.f11973b = j;
    }

    public qb(InputStream inputStream) {
        super(inputStream);
        this.f11974c = -1L;
        this.f11973b = 1048577L;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i4, int i10) {
        switch (this.f11972a) {
            case 0:
                int i11 = super.read(bArr, i4, i10);
                if (i11 != -1) {
                    this.f11974c += (long) i11;
                }
                return i11;
            case 1:
                long j = this.f11973b;
                if (j == 0) {
                    return -1;
                }
                int i12 = ((FilterInputStream) this).in.read(bArr, i4, (int) Math.min(i10, j));
                if (i12 != -1) {
                    this.f11973b -= (long) i12;
                }
                return i12;
            default:
                long j10 = this.f11973b;
                if (j10 == 0) {
                    return -1;
                }
                int i13 = ((FilterInputStream) this).in.read(bArr, i4, (int) Math.min(i10, j10));
                if (i13 != -1) {
                    this.f11973b -= (long) i13;
                }
                return i13;
        }
    }
}
