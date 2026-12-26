package rc;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InputStream f31554a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final pc.f f31555b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final vc.h f31556c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f31558e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f31557d = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f31559f = -1;

    public a(InputStream inputStream, pc.f fVar, vc.h hVar) {
        this.f31556c = hVar;
        this.f31554a = inputStream;
        this.f31555b = fVar;
        this.f31558e = fVar.f29925d.j();
    }

    @Override // java.io.InputStream
    public final int available() throws IOException {
        try {
            return this.f31554a.available();
        } catch (IOException e10) {
            vc.h hVar = this.f31556c;
            pc.f fVar = this.f31555b;
            l.c.x(hVar, fVar, fVar);
            throw e10;
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        pc.f fVar = this.f31555b;
        vc.h hVar = this.f31556c;
        long jB = hVar.b();
        if (this.f31559f == -1) {
            this.f31559f = jB;
        }
        try {
            this.f31554a.close();
            long j = this.f31557d;
            if (j != -1) {
                fVar.h(j);
            }
            long j10 = this.f31558e;
            if (j10 != -1) {
                fVar.f29925d.x(j10);
            }
            fVar.i(this.f31559f);
            fVar.b();
        } catch (IOException e10) {
            l.c.x(hVar, fVar, fVar);
            throw e10;
        }
    }

    public final void k(long j) {
        long j10 = this.f31557d;
        if (j10 == -1) {
            this.f31557d = j;
        } else {
            this.f31557d = j10 + j;
        }
    }

    @Override // java.io.InputStream
    public final void mark(int i4) {
        this.f31554a.mark(i4);
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        return this.f31554a.markSupported();
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        vc.h hVar = this.f31556c;
        pc.f fVar = this.f31555b;
        try {
            int i4 = this.f31554a.read();
            long jB = hVar.b();
            if (this.f31558e == -1) {
                this.f31558e = jB;
            }
            if (i4 != -1 || this.f31559f != -1) {
                k(1L);
                fVar.h(this.f31557d);
                return i4;
            }
            this.f31559f = jB;
            fVar.i(jB);
            fVar.b();
            return i4;
        } catch (IOException e10) {
            l.c.x(hVar, fVar, fVar);
            throw e10;
        }
    }

    @Override // java.io.InputStream
    public final void reset() throws IOException {
        try {
            this.f31554a.reset();
        } catch (IOException e10) {
            vc.h hVar = this.f31556c;
            pc.f fVar = this.f31555b;
            l.c.x(hVar, fVar, fVar);
            throw e10;
        }
    }

    @Override // java.io.InputStream
    public final long skip(long j) throws IOException {
        vc.h hVar = this.f31556c;
        pc.f fVar = this.f31555b;
        try {
            long jSkip = this.f31554a.skip(j);
            long jB = hVar.b();
            if (this.f31558e == -1) {
                this.f31558e = jB;
            }
            if (jSkip == 0 && j != 0 && this.f31559f == -1) {
                this.f31559f = jB;
                fVar.i(jB);
                return jSkip;
            }
            k(jSkip);
            fVar.h(this.f31557d);
            return jSkip;
        } catch (IOException e10) {
            l.c.x(hVar, fVar, fVar);
            throw e10;
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i4, int i10) throws IOException {
        vc.h hVar = this.f31556c;
        pc.f fVar = this.f31555b;
        try {
            int i11 = this.f31554a.read(bArr, i4, i10);
            long jB = hVar.b();
            if (this.f31558e == -1) {
                this.f31558e = jB;
            }
            if (i11 == -1 && this.f31559f == -1) {
                this.f31559f = jB;
                fVar.i(jB);
                fVar.b();
                return i11;
            }
            k(i11);
            fVar.h(this.f31557d);
            return i11;
        } catch (IOException e10) {
            l.c.x(hVar, fVar, fVar);
            throw e10;
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) throws IOException {
        vc.h hVar = this.f31556c;
        pc.f fVar = this.f31555b;
        try {
            int i4 = this.f31554a.read(bArr);
            long jB = hVar.b();
            if (this.f31558e == -1) {
                this.f31558e = jB;
            }
            if (i4 == -1 && this.f31559f == -1) {
                this.f31559f = jB;
                fVar.i(jB);
                fVar.b();
                return i4;
            }
            k(i4);
            fVar.h(this.f31557d);
            return i4;
        } catch (IOException e10) {
            l.c.x(hVar, fVar, fVar);
            throw e10;
        }
    }
}
