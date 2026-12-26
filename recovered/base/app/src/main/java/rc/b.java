package rc;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final OutputStream f31560a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final vc.h f31561b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final pc.f f31562c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f31563d = -1;

    public b(OutputStream outputStream, pc.f fVar, vc.h hVar) {
        this.f31560a = outputStream;
        this.f31562c = fVar;
        this.f31561b = hVar;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        long j = this.f31563d;
        pc.f fVar = this.f31562c;
        if (j != -1) {
            fVar.e(j);
        }
        vc.h hVar = this.f31561b;
        fVar.f29925d.v(hVar.b());
        try {
            this.f31560a.close();
        } catch (IOException e10) {
            l.c.x(hVar, fVar, fVar);
            throw e10;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() throws IOException {
        try {
            this.f31560a.flush();
        } catch (IOException e10) {
            vc.h hVar = this.f31561b;
            pc.f fVar = this.f31562c;
            l.c.x(hVar, fVar, fVar);
            throw e10;
        }
    }

    @Override // java.io.OutputStream
    public final void write(int i4) throws IOException {
        pc.f fVar = this.f31562c;
        try {
            this.f31560a.write(i4);
            long j = this.f31563d + 1;
            this.f31563d = j;
            fVar.e(j);
        } catch (IOException e10) {
            l.c.x(this.f31561b, fVar, fVar);
            throw e10;
        }
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) throws IOException {
        pc.f fVar = this.f31562c;
        try {
            this.f31560a.write(bArr);
            long length = this.f31563d + ((long) bArr.length);
            this.f31563d = length;
            fVar.e(length);
        } catch (IOException e10) {
            l.c.x(this.f31561b, fVar, fVar);
            throw e10;
        }
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i4, int i10) throws IOException {
        pc.f fVar = this.f31562c;
        try {
            this.f31560a.write(bArr, i4, i10);
            long j = this.f31563d + ((long) i10);
            this.f31563d = j;
            fVar.e(j);
        } catch (IOException e10) {
            l.c.x(this.f31561b, fVar, fVar);
            throw e10;
        }
    }
}
