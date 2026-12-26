package g6;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InputStream f22080a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f22081b = 1073741824;

    public i(InputStream inputStream) {
        this.f22080a = inputStream;
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.f22081b;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f22080a.close();
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        int i4 = this.f22080a.read();
        if (i4 == -1) {
            this.f22081b = 0;
        }
        return i4;
    }

    @Override // java.io.InputStream
    public final long skip(long j) {
        return this.f22080a.skip(j);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) throws IOException {
        int i4 = this.f22080a.read(bArr);
        if (i4 == -1) {
            this.f22081b = 0;
        }
        return i4;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i4, int i10) throws IOException {
        int i11 = this.f22080a.read(bArr, i4, i10);
        if (i11 == -1) {
            this.f22081b = 0;
        }
        return i11;
    }
}
