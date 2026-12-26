package ci;

import com.google.android.gms.internal.measurement.xe;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class b extends xe {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f5503b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f5504c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f5505d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f5506e;

    public b(InputStream inputStream, long j) {
        super(inputStream, 1);
        this.f5503b = 0L;
        this.f5505d = j;
        this.f5506e = true;
        this.f5506e = false;
    }

    public final synchronized long I() {
        return this.f5503b;
    }

    public final boolean Q() {
        long j = this.f5505d;
        return j >= 0 && I() >= j;
    }

    @Override // com.google.android.gms.internal.measurement.xe, java.io.FilterInputStream, java.io.InputStream
    public final int available() {
        if (!Q()) {
            return ((FilterInputStream) this).in.available();
        }
        I();
        return 0;
    }

    @Override // com.google.android.gms.internal.measurement.xe, java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.f5506e) {
            ((FilterInputStream) this).in.close();
        }
    }

    @Override // com.google.android.gms.internal.measurement.xe
    public final synchronized void k(int i4) {
        if (i4 != -1) {
            this.f5503b += (long) i4;
        }
    }

    @Override // com.google.android.gms.internal.measurement.xe, java.io.FilterInputStream, java.io.InputStream
    public final synchronized void mark(int i4) {
        ((FilterInputStream) this).in.mark(i4);
        this.f5504c = this.f5503b;
    }

    @Override // com.google.android.gms.internal.measurement.xe, java.io.FilterInputStream, java.io.InputStream
    public final boolean markSupported() {
        return ((FilterInputStream) this).in.markSupported();
    }

    @Override // com.google.android.gms.internal.measurement.xe, java.io.FilterInputStream, java.io.InputStream
    public final int read() {
        if (!Q()) {
            return super.read();
        }
        I();
        return -1;
    }

    @Override // com.google.android.gms.internal.measurement.xe, java.io.FilterInputStream, java.io.InputStream
    public final synchronized void reset() {
        ((FilterInputStream) this).in.reset();
        this.f5503b = this.f5504c;
    }

    @Override // com.google.android.gms.internal.measurement.xe, java.io.FilterInputStream, java.io.InputStream
    public final synchronized long skip(long j) {
        long jSkip;
        long j10 = this.f5505d;
        if (j10 >= 0) {
            j = Math.min(j, j10 - I());
        }
        jSkip = ((FilterInputStream) this).in.skip(j);
        this.f5503b += jSkip;
        return jSkip;
    }

    public final String toString() {
        return ((FilterInputStream) this).in.toString();
    }

    @Override // com.google.android.gms.internal.measurement.xe, java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // com.google.android.gms.internal.measurement.xe, java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i4, int i10) {
        if (Q()) {
            I();
            return -1;
        }
        long jMin = i10;
        long j = this.f5505d;
        if (j >= 0) {
            jMin = Math.min(jMin, j - I());
        }
        return super.read(bArr, i4, (int) jMin);
    }
}
